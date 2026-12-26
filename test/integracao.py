"""Teste local em volume novo. Execute com python3 test/integracao.py."""

import os
import shutil
import subprocess
import tempfile
import time
import uuid
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
from urllib.parse import urljoin

import bs4
import requests

raiz = Path(__file__).resolve().parents[1]
projeto = "scontrolteste" + uuid.uuid4().hex[:12]
url = "http://127.0.0.1:18089/SControl/Controller.fwk"


def compose(*args, **kwargs):
    return subprocess.run(
        ["docker", "compose", "-p", projeto, "-f", str(arquivo), *args],
        check=True,
        **kwargs,
    )


def esperar():
    for _ in range(90):
        try:
            if (
                'name="usuario"'
                in requests.get("http://127.0.0.1:18089/", timeout=2).text
            ):
                return
        except requests.RequestException:
            pass
        time.sleep(1)
    raise RuntimeError("O login não abriu na porta de teste.")


def call(s, a, status=200, **data):
    r = s.post(url, data={"_action": a, **data}, allow_redirects=False, timeout=20)
    assert r.status_code == status, (a, r.status_code, r.text[:580])
    if r.content.startswith(b"%PDF"):
        return r.content
    b = bs4.BeautifulSoup(r.text, "html.parser")
    return b


def login(user):
    s = requests.Session()
    assert "Painel do" in call(s, "login.ValidarLogin", usuario=user, senha=user).text
    return s


def sql(q):
    return compose(
        "exec",
        "-T",
        "db",
        "mysql",
        "--default-character-set=utf8",
        "scontrol",
        "-N",
        "-e",
        q,
        stdout=subprocess.PIPE,
        text=True,
    ).stdout.strip()


def check(q, expected):
    actual = sql(q)
    assert actual == str(expected), (q, actual, expected)


def add(s, action, **data):
    return call(s, "cadastro." + action, **data)


def seguir(s, pagina, seletor):
    link = pagina.select_one(seletor)
    assert link, seletor
    r = s.get(urljoin(url, link["href"]), timeout=15)
    assert r.status_code == 200, (r.url, r.status_code)
    return bs4.BeautifulSoup(r.text, "html.parser")


def enviar(s, form, **campos):
    dados = {
        i["name"]: i.get("value", "") for i in form.select("input[type=hidden][name]")
    }
    r = s.post(urljoin(url, form["action"]), data={**dados, **campos}, timeout=15)
    assert r.status_code == 200, (r.url, r.status_code, r.text[:350])
    return bs4.BeautifulSoup(r.text, "html.parser")


def testar_java(bibliotecas):
    # O JUnit só entra no contêiner descartável, fora do diretório da aplicação.
    pasta = arquivo.parent / "junit"
    pasta.mkdir()
    fontes = sorted((raiz / "test/br").rglob("*Test.java"))
    classes = [
        ".".join(f.relative_to(raiz / "test").with_suffix("").parts) for f in fontes
    ]
    for jar in Path(bibliotecas).glob("*.jar"):
        shutil.copyfile(jar, pasta / jar.name)
    subprocess.run(
        [
            "javac",
            "--release",
            "8",
            "-encoding",
            "UTF-8",
            "-cp",
            str(pasta / "*"),
            "-sourcepath",
            str(raiz / "src/java"),
            "-d",
            str(pasta),
            *map(str, fontes),
        ],
        check=True,
    )
    compose("cp", str(pasta), "web:/tmp/junit")
    web_inf = "/usr/local/tomcat/webapps/SControl/WEB-INF"
    compose(
        "exec",
        "-T",
        "web",
        "java",
        "-cp",
        f"{web_inf}/classes:{web_inf}/lib/*:/tmp/junit/*:/tmp/junit",
        "org.junit.runner.JUnitCore",
        *classes,
    )
    check("select count(*) from usuarios where usuario='teste.junit'", 0)


def telas():
    for perfil, opcoes in [
        ("admin", ["Cadastros", "Vínculos", "Relatórios"]),
        ("professor", ["Diário de Classe", "Notas", "Relatórios"]),
        ("aluno", ["Minhas Notas", "Minhas Faltas", "Suporte"]),
    ]:
        s = requests.Session()
        painel = call(s, "login.ValidarLogin", usuario=perfil, senha=perfil)
        menu = ["Principal", *opcoes, "Sair"]
        css = painel.select_one('link[href^="CSS/style.css?v="]')
        assert (
            css
            and s.get(urljoin(url, css["href"]), timeout=10).content
            == (raiz / "web/CSS/style.css").read_bytes()
        )
        assert painel.select_one('#menu [aria-current="page"]').text == "Principal"
        assert [a.text for a in painel.select("#menu a")] == menu
        for i in range(1, 5):
            pagina = seguir(s, painel, f"#menu li:nth-of-type({i}) a")
            assert [a.text for a in pagina.select("#menu a")] == menu
            assert pagina.select_one('#menu [aria-current="page"]').text == menu[i - 1]
            assert "Danilo e Lore" in pagina.text
            assert pagina.select_one("#menu .usuario").get_text(strip=True)
            botoes = pagina.select("#text_body .opcoes a")
            if perfil == "admin" and i > 1:
                assert len(botoes) == [5, 3, 6][i - 2]
            if perfil == "professor" and menu[i - 1] == "Notas":
                assert len(botoes) == 2
            for botao in botoes:
                assert botao.get_text(strip=True) and not botao.img
                destino = s.get(urljoin(url, botao["href"]), timeout=10)
                assert destino.status_code == 200, destino.url
                if "pdf.Download" in botao["href"]:
                    assert destino.content.startswith(b"%PDF")
                else:
                    assert 'id="menu"' in destino.text, destino.url
    prof = login("professor")
    for acao in ["nota.ListarNotas", "nota.InserirNotas"]:
        escolhas = add(prof, acao, turma=2, curso=1, disciplina=2)
        assert (
            escolhas.select_one("select[name=turma] option[selected]")["value"] == "2"
        )
        assert (
            escolhas.select_one("select[name=disciplina] option[selected]")["value"]
            == "2"
        )
    admin = login("admin")
    assert "Nenhum registro" in add(admin, "usuario.Listar", letra="Z").text
    usuarios = add(admin, "usuario.Listar")
    assert len(usuarios.select(".alfabeto a")) == 27
    assert all(len(tr.select("td")) == 4 for tr in usuarios.select(".lista .registro"))
    for rota in ["usuario.ListarAluno", "usuario.ListarProfessor", "curso.Listar"]:
        link = add(admin, rota).select_one("tr.registro a.vinculo")
        assert link.text == ("Disciplinas" if rota == "curso.Listar" else "Turmas")
    aluno = login("aluno")
    assert "Nenhuma frequência" in add(aluno, "alunofalta.ConsultaFalta", modulo=5).text
    for modulo, campo, id, nome, outro in [
        ("alunoturma", "codigoUsuario", 4, "aluno", 5),
        ("professorturma", "codigoUsuario", 2, "professor", 3),
        ("cursodisciplina", "codigoCurso", 1, "curso", 2),
    ]:
        listar = modulo + ".Listar"
        pagina = add(admin, listar, **{campo: id})
        add(admin, listar, **{campo: outro})
        formulario = enviar(admin, pagina.select_one("#text_body form"))
        assert formulario.select_one(f"input[name={nome}]")["value"] == str(id)
        remover = pagina.select_one("button.remover[onclick*=confirm]")
        assert "Desvincular" in remover.text and not remover.img
    print("Menus, créditos, consultas vazias e vínculos em abas distintas OK")


def conferir_tela(pagina, secao):
    titulo = pagina.select("#text_body h1")
    assert len(titulo) == 1 and titulo[0].get_text(strip=True), secao
    assert [a.text for a in pagina.select('#menu [aria-current="page"]')] == [secao], (
        titulo[0].text
    )
    assert pagina.select_one("#header #left_header") and pagina.select_one(
        "#header #right_header"
    )
    assert (
        "2010" in pagina.select_one("#footer").text
        and "Danilo e Lore" in pagina.select_one("#footer").text
    )
    assert pagina.select_one('link[href^="CSS/style.css?v="]')
    assert not pagina.select(
        "#text_body font, #text_body a img, #text_body img[src*=excluir]"
    )
    assert "document.onmousedown" not in str(pagina)
    for rotulo in pagina.select("label[for]"):
        assert pagina.find(id=rotulo["for"]), (titulo[0].text, rotulo["for"])
    for acao in pagina.select("#text_body a[href]"):
        assert acao.get_text(strip=True) and acao["href"].startswith(
            "Controller.fwk?"
        ), acao
    for gravar in pagina.select('.botoes input[value="Gravar"]'):
        cancelar = gravar.find_previous_sibling()
        assert cancelar.name == "a" and cancelar.get_text(strip=True) == "Cancelar"
    ids = [item["id"] for item in pagina.select("[id]")]
    assert len(ids) == len(set(ids)), titulo[0].text


def padrao_das_telas():
    admin = login("admin")
    prof = login("professor")
    aluno = login("aluno")
    for secao, rota in [
        ("Cadastros", "cadastros"),
        ("Relatórios", "relatorios"),
        ("Vínculos", "vinculos"),
    ]:
        conferir_tela(call(admin, f"HTML/menuAdministrador/{rota}.jsp"), secao)
    for tipo in ["usuario", "curso", "disciplina", "turma", "modulo"]:
        lista = add(admin, tipo + ".Listar")
        conferir_tela(lista, "Cadastros")
        assert len(lista.select(".alfabeto a")) == 27
        assert lista.select_one(".alfabeto [aria-current]").text == "#"
        for seletor in [
            ".botoes a.botao",
            "tr.registro a.botao",
            "tr.registro a.detalhes",
        ]:
            tela = seguir(admin, lista, seletor)
            conferir_tela(tela, "Cadastros")
            retorno = seguir(admin, tela, ".botoes a.retorno")
            assert retorno.h1.text == lista.h1.text
            assert len(retorno.select("tr.registro")) == len(
                lista.select("tr.registro")
            )
        vazia = seguir(admin, lista, '.alfabeto a[href$="letra=Z"]')
        assert vazia.select_one(".alfabeto [aria-current]").text == "Z"
        assert "Nenhum registro" in vazia.select_one(".vazio").text
        assert not vazia.select("tr.registro")
        assert seguir(admin, vazia, ".alfabeto a").select_one("tr.registro")
    for rota, secao in [
        ("HTML/menuAluno/aluno.jsp", "Principal"),
        ("HTML/menuAluno/selecao.jsp", "Principal"),
        ("HTML/menuAluno/suporte.jsp", "Suporte"),
        ("cadastro.alunonota.ConsultarNota", "Minhas Notas"),
        ("cadastro.alunofalta.ListarModulos", "Minhas Faltas"),
        ("cadastro.alunofalta.ConsultaFalta", "Minhas Faltas"),
    ]:
        conferir_tela(call(aluno, rota, modulo=1), secao)
    for rota, secao in [
        ("HTML/menuProfessor/professor.jsp", "Principal"),
        ("HTML/menuProfessor/suporte.jsp", "Principal"),
        ("HTML/menuNota/selecao.jsp", "Notas"),
        ("cadastro.nota.ListarNotas", "Notas"),
        ("cadastro.nota.InserirNotas", "Notas"),
        ("cadastro.nota.Listar", "Notas"),
        ("cadastro.nota.ListarAlunos", "Notas"),
        ("cadastro.nota.Alterar", "Notas"),
        ("cadastro.chave.ListarMes", "Diário de Classe"),
        ("cadastro.chave.Listar", "Diário de Classe"),
        ("cadastro.chave.Visualizar", "Diário de Classe"),
        ("cadastro.chave.Alterar", "Diário de Classe"),
        ("cadastro.chave.Inserir", "Diário de Classe"),
        ("cadastro.conteudo.Inserir", "Diário de Classe"),
        ("cadastro.presenca.ListarAlunos", "Diário de Classe"),
        ("cadastro.relatorio.ListarModulos", "Relatórios"),
        ("cadastro.relatorio.ConsultaRelatorio", "Relatórios"),
    ]:
        pagina = call(
            prof, rota, curso=1, turma=1, disciplina=1, codigoNota=1, codigoChave=1
        )
        conferir_tela(pagina, secao)
        assert bool(pagina.select_one("button.calendario")) == bool(
            pagina.select_one('script[src$="/calendar.js"]')
        )
    print("Padrão das telas, menu ativo, índice alfabético e créditos OK")


def atalhos_antigos():
    admin = login("admin")
    relatorios = call(admin, "HTML/menuAdministrador/RelatoriosAdm/aluno.jsp")
    conferir_tela(relatorios, "Relatórios")
    assert len(relatorios.select('a[href*="pdf.Download"]')) == 6
    prof = login("professor")
    diario = call(prof, "HTML/menuProfessor/diario.jsp")
    conferir_tela(diario, "Diário de Classe")
    assert diario.select_one('input[value="cadastro.chave.Listar"]')
    for pagina in ["notas", "selecao"]:
        painel = call(prof, f"HTML/menuProfessor/{pagina}.jsp")
        conferir_tela(painel, "Notas")
        assert [a.text for a in painel.select(".opcoes a")] == [
            "Lançar notas",
            "Consultar notas",
        ]
    for pagina in ["listarModulos", "relatorioMes", "listarRelatorio"]:
        filtro = call(prof, f"HTML/menuProfessor/{pagina}.jsp")
        conferir_tela(filtro, "Relatórios")
        assert filtro.select_one('input[value="cadastro.relatorio.ConsultaRelatorio"]')
    aluno = login("aluno")
    for rota in [
        "cadastro.alunonota.ListarModulos",
        "HTML/menuAluno/listarModulosNota.jsp",
        "HTML/menuAluno/listar.jsp",
    ]:
        notas = call(aluno, rota)
        conferir_tela(notas, "Minhas Notas")
        assert len(notas.select("tr.registro")) == 5
    for pagina in ["listarModulos", "listarFaltas"]:
        faltas = call(aluno, f"HTML/menuAluno/{pagina}.jsp")
        conferir_tela(faltas, "Minhas Faltas")
        assert len(faltas.select("select[name=modulo] option")) == 5
    print("Atalhos antigos dos três perfis OK")


def detalhes_e_vinculos():
    admin = login("admin")
    propria = add(admin, "usuario.Selecionar", codigoUsuario=1)
    assert "Administrador" in propria.select_one(".ficha").text
    assert not propria.select_one("#text_body form")
    secretaria = add(admin, "usuario.Selecionar", codigoUsuario=6)
    assert "Administrador" in secretaria.select_one(".ficha").text
    for rota, chave, codigo, campo, tabela, coluna in [
        ("alunoturma", "codigoUsuario", 4, "turma", "alunos_turmas", "usuario_fk"),
        (
            "professorturma",
            "codigoUsuario",
            2,
            "turma",
            "professores_turmas",
            "usuario_fk",
        ),
        (
            "cursodisciplina",
            "codigoCurso",
            1,
            "disciplina",
            "cursos_disciplinas",
            "curso_fk",
        ),
    ]:
        pagina = add(admin, rota + ".Listar", **{chave: codigo})
        conferir_tela(pagina, "Vínculos")
        origem = seguir(admin, pagina, "a.retorno")
        conferir_tela(origem, "Vínculos")
        assert not origem.select_one("a.detalhes")
        assert seguir(admin, origem, ".botoes a").h1.text == "Vínculos"
        form = enviar(admin, pagina.select_one("#text_body form"))
        conferir_tela(form, "Vínculos")
        volta = seguir(admin, form, "a.retorno")
        assert volta.select_one(f"input[name={chave}]")["value"] == str(codigo)
        assert volta.h1.text == pagina.h1.text
        q = f"select count(*) from {tabela} where {coluna}={codigo}"
        antes = sql(q)
        for valor in [-1, 1]:
            erro = enviar(admin, form.select_one("form.cadastro"), **{campo: valor})
            assert erro.select_one(".aviso[role=alert]"), (rota, valor)
            assert erro.select_one(f"input[name={chave}]")["value"] == str(codigo)
            if valor == 1:
                assert (
                    erro.select_one(f"select[name={campo}] option[selected]")["value"]
                    == "1"
                )
            check(q, antes)
    cursos = add(admin, "curso.Listar")
    disciplinas = seguir(admin, cursos, "a.vinculo")
    assert seguir(admin, disciplinas, "a.retorno").select_one("a.detalhes")
    print("Perfil, contexto, retorno e duplicidade de vínculos OK")


def vincular_disciplina():
    admin = login("admin")
    q = "from cursos_disciplinas where curso_fk=1 and disciplina_fk=8"
    for rota, secao in [
        ("curso.Listar", "Cadastros"),
        ("cursodisciplina.ListarCurso", "Vínculos"),
    ]:
        cursos = add(admin, rota, letra="A")
        disciplinas = seguir(admin, cursos, "a.vinculo")
        formulario = enviar(admin, disciplinas.select_one("#text_body form"))
        cancelado = seguir(admin, formulario, "a.retorno")
        conferir_tela(seguir(admin, cancelado, "a.retorno"), secao)
        check("select count(*) " + q, 0)
        lista = enviar(admin, formulario.select_one("form.cadastro"), disciplina=8)
        conferir_tela(lista, secao)
        check("select count(*) " + q, 1)
        codigo = sql("select cod_cursos_disciplinas " + q)
        disciplinas = seguir(admin, lista, "a.vinculo")
        botao = disciplinas.select_one(f'button.remover[value="{codigo}"]')
        assert "Segurança da Informação" in botao.find_parent("tr").text
        lista = enviar(
            admin,
            botao.find_parent("form"),
            _action="cadastro.cursodisciplina.Excluir",
            **{botao["name"]: botao["value"]},
        )
        conferir_tela(lista, secao)
        check("select count(*) " + q, 0)
        check("select count(*) from cursos_disciplinas where curso_fk=1", 5)
    print("Vincular e desvincular por Cadastros e Vínculos OK")


def erros_e_acesso():
    s = requests.Session()
    invalido = call(s, "login.ValidarLogin", usuario="aluno", senha="invalida")
    assert (
        "Usuário ou senha inválidos" in invalido.select_one(".aviso[role=alert]").text
    )
    assert invalido.select_one("input[name=senha]")["value"] == ""
    call(s, "cadastro.usuario.Listar", 302)
    for usuario, rota in [
        ("professor", "cadastro.modulo.Inserir"),
        ("aluno", "cadastro.chave.ListarMes"),
        ("admin", "cadastro.nota.ListarNotas"),
    ]:
        call(login(usuario), rota, 403)
    admin = login("admin")
    for acao in ["Excluir", "AtivarDesativar"]:
        add(admin, "usuario." + acao, status=403, codigoUsuario=1, novoEstado=0)
    check("select ativo from usuarios where cod_usuario=1", 1)
    for rota in [
        "usuario.Excluir",
        "curso.Gravar",
        "alunoturma.Excluir",
        "modulo.AtivarDesativar",
    ]:
        r = admin.get(url, params={"_action": "cadastro." + rota}, timeout=10)
        assert r.status_code == 405, rota
    for dados in [{"letra": "AB"}, {"paginaLista": "0.1"}, {"paginaLista": "-1"}]:
        add(admin, "usuario.Listar", status=400, **dados)
    print("Login, erros de formulário e permissões OK")


def consultas_escolares():
    aluno = login("aluno")
    faltas = add(aluno, "alunofalta.ConsultaFalta", modulo=1)
    assert "1º Período" in faltas.select_one(".orientacao").text
    linhas = [
        [td.text.strip() for td in tr.select("td")]
        for tr in faltas.select("tr.registro")
    ]
    assert ["Programação Orientada a Objetos", "8", "7", "1"] in linhas
    assert all(int(a) == int(p) + int(f) for _, a, p, f in linhas)
    vazia = add(aluno, "alunofalta.ConsultaFalta", modulo=5)
    assert not vazia.select_one("table.grade") and vazia.select_one(".vazio")
    retorno = seguir(aluno, vazia, ".botoes a")
    assert retorno.select_one("select[name=modulo] option[selected]")["value"] == "5"
    prof = login("professor")
    filtro = {"curso": 1, "turma": 1, "disciplina": 1}
    lista = add(prof, "nota.Listar", **filtro)
    assert len(lista.select("tr.registro")) == 5
    assert "Ana Paula Souza" in lista.select_one(".escolar").text
    editar = seguir(prof, lista, 'a[href*="codigoNota=2"]')
    assert "Lore Heinz" in editar.select_one(".ficha").text
    assert editar.select_one("input[name=nota]")["value"] == "10"
    cancelado = seguir(prof, editar, "a.retorno")
    assert cancelado.select("tr.registro") == lista.select("tr.registro")
    formulario = add(prof, "nota.ListarAlunos", **filtro)
    assert "Análise de Sistemas - Manhã" in formulario.select_one(".orientacao").text
    assert len(formulario.select("input[id^=nota]")) == 5
    for volta in [
        seguir(prof, formulario, ".botoes a"),
        enviar(prof, lista.select_one("#text_body form")),
    ]:
        for campo, valor in filtro.items():
            assert volta.select_one(f"select[name={campo}] option[selected]")[
                "value"
            ] == str(valor)
    resultado = add(
        prof, "nota.Inserir", **filtro, tamanho=1, codigoAluno0=4, nota0=" "
    )
    assert "Nenhuma nota informada" in resultado.select_one(".aviso").text
    assert not resultado.select_one("table.grade")
    check("select nota from notas where cod_nota=1", 9)
    for invalida in ["", "123"]:
        add(prof, "nota.AlterarNota", codigoNota=1, nota=invalida, status=400)
        check("select nota from notas where cod_nota=1", 9)
    diario = add(prof, "chave.Listar", turma=1)
    assert [a.text for a in diario.select("#aulas tbody tr:first-child a.botao")] == [
        "Visualizar",
        "Editar",
    ]
    consulta = seguir(prof, diario, "#aulas a.botao")
    assert not consulta.select_one(".conteudos form")
    assert consulta.select_one(".botoes a.botao").text == "Editar diário"
    print("Identificação do aluno, notas, faltas e ações do diário OK")


def validar_lancamentos():
    prof = login("professor")
    filtro = {"turma": 1, "curso": 1, "disciplina": 1}
    q = "select group_concat(nota order by cod_nota) from notas where cod_nota in (1,2)"
    check(q, "9,10")
    for valor in ("-1", "11", "a", "  ", "99", "9,"):
        add(prof, "nota.AlterarNota", codigoNota=1, nota=valor, status=400)
    add(
        prof,
        "nota.Inserir",
        **filtro,
        tamanho=2,
        codigoAluno0=4,
        nota0="0",
        codigoAluno1=5,
        nota1="11",
        status=400,
    )
    check(q, "9,10")
    add(prof, "nota.AlterarNota", codigoNota=1, nota="0")
    check(q, "0,10")
    add(prof, "nota.AlterarNota", codigoNota=1, nota="9")
    filtro["disciplina"] = 8
    bloqueio = add(prof, "nota.ListarAlunos", **filtro)
    assert "vinculada ao curso" in bloqueio.select_one("[role=alert]").text
    assert not bloqueio.select_one("input[name=nota0]")
    assert (
        bloqueio.select_one("select[name=disciplina] option[selected]")["value"] == "8"
    )
    add(
        prof, "nota.Inserir", **filtro, tamanho=1, codigoAluno0=4, nota0="8", status=400
    )
    check("select count(*) from notas where curso_fk=1 and disciplina_fk=8", 0)
    check(q, "9,10")
    print("Limites de notas, turma, disciplina e preservação após falha OK")


def validar_cadastros():
    admin = login("admin")
    for entidade, tabela, campos in [
        (
            "Curso",
            "cursos",
            {"modalidadeCurso": "Graduação", "duracaoCurso": "5 Semestres"},
        ),
        ("Turma", "turmas", {"siglaTurma": "ADS-1M"}),
        ("Disciplina", "disciplinas", {"siglaDisciplina": "POO"}),
        ("Modulo", "modulos", {}),
    ]:
        nome = entidade.lower()
        consulta = f"select {nome} from {tabela} where cod_{nome}="
        original = sql(consulta + "1")
        duplicado = sql(consulta + "2")
        form = add(admin, nome + ".Alterar", **{"codigo" + entidade: 1}).select_one(
            "form.cadastro"
        )
        erro = enviar(admin, form, ativo=1, **{nome: duplicado}, **campos)
        assert "já cadastrad" in erro.select_one("[role=alert]").text.lower()
        check(consulta + "1", original)
        check(consulta + "2", duplicado)
    perfil = add(admin, "usuario.Alterar", codigoUsuario=4).select_one("form.cadastro")
    erro = enviar(
        admin, perfil, tipoUsuario=2, ativo=1, nome="Aluno", senha="", confirmaSenha=""
    )
    assert "perfil original" in erro.select_one("[role=alert]").text
    check("select tipo from usuarios where cod_usuario=4", 3)
    sessao = requests.Session()
    erro = call(sessao, "login.ValidarLogin", usuario="aluno", senha="ALUNO")
    assert "inválidos" in erro.select_one("[role=alert]").text
    call(sessao, "cadastro.alunonota.ConsultarNota", 302)
    print("Duplicidade na edição, perfil com vínculos e maiúsculas na senha OK")


def vinculo_simultaneo():
    sessoes = [login("admin"), login("admin")]

    def vincular(sessao):
        return add(sessao, "alunoturma.Gravar", codigoAlunoTurma=-1, aluno=4, turma=2)

    q = "from alunos_turmas where usuario_fk=4 and turma_fk=2"
    check("select count(*) " + q, 0)
    with ThreadPoolExecutor(max_workers=2) as pool:
        resultados = list(pool.map(vincular, sessoes))
    assert sum("Turma já vinculada" in r.text for r in resultados) == 1
    check("select count(*) " + q, 1)
    codigo = sql("select cod_alunos_turmas " + q)
    add(sessoes[0], "alunoturma.Excluir", codigoAlunoTurma=codigo, codigoUsuario=4)
    check("select count(*) " + q, 0)
    print("Dois envios simultâneos geram apenas um vínculo OK")


def testar_diario():
    prof = login("professor")
    outro = login("danilo")
    filtro = {"turma": 1, "modulo": 1, "disciplina": 1}
    periodo = {"dataInicial": "08/03/2010", "dataFinal": "15/03/2010"}

    def listar(**dados):
        return add(prof, "chave.Listar", **{"turma": 1, **dados})

    def codigos(**dados):
        return [int(tr.td.text) for tr in listar(**dados).select("#aulas tbody tr")]

    assert codigos() == [5, 2, 4, 3, 1]
    assert codigos(modulo=1, disciplina="") == [5, 2, 4, 3, 1]
    assert codigos(disciplina=1) == [2, 1]
    assert codigos(modulo=2) == []
    assert codigos(dataInicial="15/03/2010") == [5, 2]
    assert codigos(dataFinal="09/03/2010") == [3, 1]
    assert codigos(**periodo, **filtro) == [2, 1]
    assert codigos(data="08/03/2010") == [1]
    assert "Selecione a turma" in listar(turma="").select_one("[role=alert]").text
    assert "Nenhuma aula" in listar(dataInicial="01/01/2011").text
    for rota in ["chave.Listar", "relatorio.ConsultaRelatorio"]:
        for params in [
            {"dataInicial": "09/02/2010", "dataFinal": "08/02/2010"},
            {"dataFinal": "31/02/2010"},
            {"dataInicial": "03/2010"},
        ]:
            assert add(prof, rota, turma=1, **params).select_one("[role=alert]")
        add(outro, rota, status=403, turma=3)
    assert not add(outro, "chave.ListarMes").select_one(
        "select[name=turma] option[value='3']"
    )
    assert (
        "Data inválida"
        in add(prof, "chave.Gravar", codigoChave=-1, **filtro, data="31/02/2010").text
    )
    print("Filtros, limites, datas inválidas e turmas permitidas OK")

    rel = add(prof, "relatorio.ConsultaRelatorio", **filtro, **periodo)
    assert len(rel.select("#relatorio tbody tr")) == 5
    assert [td.text for td in rel.select("#relatorio tbody tr:first-child td")][
        -4:
    ] == ["8", "7", "1", "87,5%"]
    assert all(dia in rel.text for dia in periodo.values())
    assert (
        len(
            add(prof, "relatorio.ConsultaRelatorio", turma=1).select(
                "#relatorio tbody tr"
            )
        )
        == 20
    )
    vazio = add(prof, "relatorio.ConsultaRelatorio", **filtro, dataFinal="01/01/2010")
    assert (
        vazio.select_one("#relatorio th")
        and "Nenhuma frequência" in vazio.text
        and "Análise de Sistemas" in vazio.h2.text
    )
    assert (
        len(
            add(
                prof, "relatorio.ConsultaRelatorio", **filtro, dataInicial="15/03/2010"
            ).select("#relatorio tbody tr")
        )
        == 5
    )

    def criar(s, acao="Gravar2", **dados):
        return add(
            s,
            "chave." + acao,
            codigoChave=-1,
            **{**filtro, "data": "19/03/2010", **dados},
        )

    antes = sql("select group_concat(conteudo) from conteudos where chave_fk=1")
    dup = criar(prof, data="08/03/2010")
    assert "já cadastrada" in dup.text and antes in dup.text
    check("select count(*) from presencas where chave_fk=1", 5)
    check("select count(*) from chaves where turma_fk<=4", 8)
    add(
        outro,
        "chave.Gravar",
        status=403,
        codigoChave=-1,
        turma=3,
        disciplina=1,
        modulo=1,
        data="19/03/2010",
    )
    with ThreadPoolExecutor(max_workers=2) as pool:
        tarefas = [pool.submit(criar, prof), pool.submit(criar, outro, "Gravar")]
        resultados = [t.result().text for t in tarefas]
    assert sum("já cadastrada" in t for t in resultados) == 1
    check("select count(*) from chaves where data='2010-03-19'", 1)
    chave = int(sql("select cod_chave from chaves where data='2010-03-19'"))
    for parametros in [{"disciplina": 2}, {"modulo": 2}, {"turma": 2}]:
        assert "Aula cadastrada" in criar(prof, **parametros).text
    check("select count(*) from chaves where data='2010-03-19'", 4)
    sql(
        "insert into presencas(chave_fk,usuario_fk,total_aula,presenca) select cod_chave,4,4,1 from chaves where data='2010-03-19' and modulo_fk=2 and turma_fk=1"
    )
    pendente = add(prof, "relatorio.ConsultaRelatorio", **filtro)
    assert "pendente" in pendente.text and "87,5%" in pendente.text
    assert (
        "Frequência pendente" in add(prof, "chave.Visualizar", codigoChave=chave).text
    )
    sql(
        f"insert into presencas (chave_fk,usuario_fk,total_aula,presenca) values ({chave},4,4,3)"
    )
    unico = add(prof, "relatorio.ConsultaRelatorio", **filtro, data="19/03/2010")
    assert len(unico.select("#relatorio tbody tr")) == 1 and "75%" in unico.text
    assert "Programação Orientada a Objetos" in unico.h2.text
    dois_modulos = add(prof, "relatorio.ConsultaRelatorio", turma=1, disciplina=1)
    assert len(dois_modulos.select("#relatorio tbody tr")) == 6
    assert "25%" in dois_modulos.text
    sql(
        "insert into chaves(disciplina_fk,modulo_fk,turma_fk,data) values (1,1,1,'2010-03-19')"
    )
    opcoes = criar(prof)
    assert "mais de uma" in opcoes.text and len(opcoes.select("#aulas tbody tr")) == 2
    check("select count(*) from chaves where data='2010-03-19'", 5)
    print("Relatórios, pendências, envio simultâneo e duplicatas antigas OK")

    for acao in [
        "chave.Alterar",
        "chave.Visualizar",
        "presenca.ListarAlunos",
        "conteudo.Inserir",
        "conteudo.Listar",
    ]:
        add(outro, acao, codigoChave=7, status=403)
    for acao in ["conteudo.Alterar", "conteudo.GravarAlteracao", "conteudo.Excluir"]:
        add(outro, acao, codigoChave=1, codigoConteudo=1, status=403)
        add(prof, acao, codigoChave=2, codigoConteudo=1, status=403)
    assert antes not in add(outro, "chave.Visualizar", codigoChave=1).text
    assert antes not in add(prof, "chave.Visualizar", codigoChave=3).text
    for dia in range(1, 12):
        criar(prof, data=f"{dia:02d}/04/2010")
    primeira = listar(**filtro, dataInicial="08/03/2010")
    assert len(primeira.select("#aulas tbody tr")) == 10
    segunda = seguir(prof, primeira, ".paginas a")
    assert "Página 2" in segunda.text
    form_nova = seguir(prof, segunda, "a[href*='chave.Inserir']")
    assert form_nova.select_one("[name=disciplina] [selected]")["value"] == "1"
    retorno = seguir(prof, form_nova, ".botoes a")
    assert retorno.select_one("#aulas").text == segunda.select_one("#aulas").text
    aba1 = seguir(prof, segunda, "#aulas tbody tr a[href*='Alterar']")
    form = seguir(prof, aba1, "a[href*='conteudo.Inserir']").select_one(
        "#text_body form"
    )
    codigo = form.select_one("[name=codigoChave]")["value"]
    aba2 = seguir(prof, listar(turma=3), "#aulas a[href*='Visualizar']")
    nova = enviar(
        prof, form, conteudo="Revisão de lógica & funções", observacao="Aula prática"
    )
    assert "Revisão de lógica & funções" in nova.text
    assert "Revisão de lógica" not in add(prof, "chave.Visualizar", codigoChave=7).text
    form = seguir(prof, nova, "a[href*='conteudo.Alterar']").select_one(
        "#text_body form"
    )
    editada = enviar(prof, form, conteudo="Revisão de funções", observacao="Teste")
    assert "Revisão de funções" in editada.text
    check(
        f"select count(*) from conteudos where chave_fk={codigo} and usuario_fk=2 and observacao='Teste'",
        1,
    )
    excluida = enviar(prof, editada.select_one("form[onsubmit]"))
    assert "excluído" in excluida.text and "Revisão de funções" not in excluida.text
    volta1 = seguir(prof, excluida, ".botoes a")
    volta2 = seguir(prof, aba2, ".botoes a")
    assert (
        "Página 2" in volta1.text
        and volta1.select_one("#aulas").text == segunda.select_one("#aulas").text
    )
    assert volta1.select_one("[name=dataInicial]")["value"] == "08/03/2010"
    assert volta2.select_one("[name=turma] [selected]")["value"] == "3"
    assert volta2.select_one("#aulas tbody td").text == "7"
    print("Autoria, edição, exclusão, paginação e retorno de duas abas OK")


def caderneta():
    admin = login("admin")
    prof = login("professor")
    aluno = login("aluno")
    call(aluno, "login.Logoff")
    call(aluno, "cadastro.alunonota.ConsultarNota", 302, modulo=1)
    aluno = login("aluno")
    call(aluno, "cadastro.usuario.Listar", 403)
    call(prof, "cadastro.usuario.Listar", 403)
    call(aluno, "pdf.DownloadAluno", 403)
    call(aluno, "login.ValidarLogin", usuario="aluno", senha="invalida")
    call(aluno, "cadastro.alunofalta.ConsultaFalta", 302, modulo=1)
    print("Sessões e perfis OK")
    add(
        admin,
        "turma.Gravar",
        codigoTurma=-1,
        codigoModificacao=0,
        turma="Teste de turma",
        siglaTurma="SCQA",
        ativo=1,
    )
    turma = int(sql("select cod_turma from turmas where sigla_turma='SCQA'"))
    add(
        admin,
        "professorturma.Gravar",
        codigoProfessorTurma=-1,
        codigoModificacao=0,
        professor=2,
        turma=turma,
    )
    filtro = {"turma": turma, "curso": 1, "disciplina": 1}
    vazia = add(prof, "nota.ListarAlunos", **filtro)
    assert "Nenhum aluno vinculado" in vazia.select_one(".vazio").text
    assert not vazia.select_one("input[type=submit], table.grade")
    assert (
        "Nenhuma nota" in add(prof, "nota.Listar", **filtro).select_one(".vazio").text
    )
    for aluno in [4, 5]:
        add(
            admin,
            "alunoturma.Gravar",
            codigoAlunoTurma=-1,
            codigoModificacao=0,
            aluno=aluno,
            turma=turma,
        )
    check(f"select count(*) from professores_turmas where turma_fk={turma}", 1)
    check(f"select count(*) from alunos_turmas where turma_fk={turma}", 2)
    for acao, campos in [
        ("alunoturma.Listar", {"codigoUsuario": 4}),
        ("professorturma.Listar", {"codigoUsuario": 2}),
        ("cursodisciplina.Listar", {"codigoCurso": 1}),
    ]:
        assert add(admin, acao, **campos).select_one("button[name]")
    add(
        admin, "cursodisciplina.Gravar", codigoCursoDisciplina=-1, curso=1, disciplina=1
    )
    check(
        "select count(*) from cursos_disciplinas where curso_fk=1 and disciplina_fk=1",
        1,
    )
    assert (
        len(
            call(admin, "HTML/menuAdministrador/relatorios.jsp").select(
                'a[href*="pdf.Download"]'
            )
        )
        == 6
    )
    print("Turma e vínculos OK")
    b = add(prof, "nota.ListarAlunos", **filtro)
    assert b.select_one("[name=tamanho]")["value"] == "2"

    def notas(n1, n2, id2=5, status=200):
        return add(
            prof,
            "nota.Inserir",
            status=status,
            **filtro,
            tamanho=2,
            codigoAluno0=4,
            nota0=n1,
            codigoAluno1=id2,
            nota1=n2,
        )

    notas(8, 6)
    q = f"select group_concat(nota order by usuario_fk) from notas where turma_fk={turma}"
    check(q, "8,6")
    notas(9, 7, id2=12, status=400)
    check(q, "8,6")
    notas("", 7)
    check(q, "8,7")
    cid = sql(f"select cod_nota from notas where turma_fk={turma} and usuario_fk=4")
    listagem = add(prof, "nota.Listar", **filtro)
    editar = seguir(prof, listagem, f'a[href*="codigoNota={cid}"]')
    formulario = editar.select_one("#text_body form")
    assert formulario.select_one("input[name=turma]")["value"] == str(turma)
    resultado = enviar(prof, formulario, nota=10)
    assert "gravados com sucesso" in resultado.text
    assert resultado.select_one("input[name=turma]")["value"] == str(turma)
    assert len(resultado.select("tr.registro")) == 2
    check(q, "10,7")
    check(
        "select nota from notas where turma_fk=1 and usuario_fk=4 and curso_fk=1 and disciplina_fk=1",
        9,
    )
    print("Notas por turma, edição e rollback OK")
    diario = {"turma": turma, "disciplina": 1, "modulo": 1, "data": "18/05/2010"}
    for acao in ["chave.Listar", "relatorio.ConsultaRelatorio"]:
        assert (
            "Data inválida" in add(prof, acao, **{**diario, "data": "31/02/2010"}).text
        )
    b = add(prof, "chave.Gravar2", codigoChave=-1, **diario)
    chave = int(sql(f"select cod_chave from chaves where turma_fk={turma}"))
    assert "Teste de turma" in b.text
    add(prof, "chave.Alterar", codigoChave=chave)
    b = add(prof, "conteudo.Inserir", codigoChave=chave)
    assert b.select_one("[name=codigoChave]")["value"] == str(chave)
    add(
        prof,
        "conteudo.Gravar",
        codigoConteudo=-1,
        codigoChave=chave,
        usuario_fk=2,
        conteudo="Aula de teste",
        observacao="Teste",
    )
    check(f"select conteudo from conteudos where chave_fk={chave}", "Aula de teste")
    print("Diário e conteúdo OK")

    def presencas():
        return add(prof, "presenca.ListarAlunos", codigoChave=chave, codigoTurma=turma)

    b = presencas()
    assert len(b.select("input[checked]")) == 8

    def marcar(id2, status):
        return add(
            prof,
            "presenca.Inserir",
            status=status,
            codigoChave=chave,
            tamanho=2,
            codigoUsuario0=4,
            codigoUsuario1=id2,
            primeiraaula0="on",
            segundaaula0="on",
            primeiraaula1="on",
        )

    marcar(12, 400)
    check(f"select count(*) from presencas where chave_fk={chave}", 0)
    b = marcar(5, 200)
    assert len(presencas().select("input[checked]")) == 3
    b = add(prof, "relatorio.ConsultaRelatorio", **diario)
    assert "Aluno" in b.text and "50" in b.text
    print("Frequência e relatório OK")
    aluno = login("aluno")
    b = add(aluno, "alunonota.ConsultarNota")
    assert any(
        "Teste de turma" in tr.text and tr.get_text(strip=True).endswith("10")
        for tr in b.select("tr")
    )
    b = add(aluno, "alunofalta.ConsultaFalta", modulo=1)
    assert any(
        "Programação Orientada a Objetos" in linha.text
        and linha.get_text(strip=True).endswith("3")
        for linha in b.select("tr")
    )
    print("Consultas do aluno OK")
    for tipo in ["Aluno", "Professor", "Turma", "Curso", "Disciplina", "Modulo"]:
        call(admin, "pdf.Relatorio" + tipo)
        pdf = call(admin, "pdf.Download" + tipo)
        txt = subprocess.check_output(["pdftotext", "-", "-"], input=pdf).decode()
        assert "Total de" in txt and (tipo != "Turma" or "Teste de turma" in txt)
    print("Seis relatórios PDF OK")

    compose("restart", "db")
    compose("restart", "web")
    esperar()
    check(q, "10,7")
    check(f"select count(*) from presencas where chave_fk={chave}", 2)
    assert "Teste de turma" in add(login("aluno"), "alunonota.ConsultarNota").text
    print("Persistência após reinício OK")


def cadastros():
    admin = login("admin")
    propria = add(admin, "usuario.Alterar", codigoUsuario=1)
    assert propria.select_one("#ativo[checked][disabled]")
    enviar(
        admin,
        propria.select_one("form.cadastro"),
        nome="Administrador",
        tipoUsuario=1,
        senha="",
        confirmaSenha="",
    )
    check("select ativo from usuarios where cod_usuario=1", 1)
    tecnico = add(admin, "curso.Alterar", codigoCurso=4)
    assert tecnico.select_one("[name=modalidadeCurso][checked]")["value"] == "Técnico"
    assert (
        tecnico.select_one("[name=duracaoCurso] option[selected]")["value"]
        == "3 Semestres"
    )
    for nome, tabela, atributos in [
        ("Turma", "turmas", {"turma": "Turma QA2", "siglaTurma": "QA2"}),
        (
            "Disciplina",
            "disciplinas",
            {"disciplina": "Disciplina QA2", "siglaDisciplina": "QA2"},
        ),
        ("Modulo", "modulos", {"modulo": "Modulo QA2"}),
        (
            "Curso",
            "cursos",
            {
                "curso": "Curso QA2",
                "modalidadeCurso": "Superior",
                "duracaoCurso": "4 anos",
            },
        ),
        (
            "Usuario",
            "usuarios",
            {
                "usuario": "loginqa",
                "senha": "loginqa",
                "confirmaSenha": "loginqa",
                "tipoUsuario": 3,
                "matricula": "900005",
                "nome": "Nome QA",
            },
        ),
    ]:
        item = nome.lower()
        key = "codigo" + nome
        cod = "cod_" + item
        atributo = "nome" if item == "usuario" else item
        id_form = cod if item == "usuario" else key

        def op(a, item=item, **d):
            return add(admin, item + "." + a, **d)

        linha = op("Listar").select_one("tr.registro")
        assert [a.text for a in linha.select("td:first-child a.botao")] == [
            "Editar",
            "Detalhes",
        ]
        assert not linha.select_one("img")
        novo = op("Inserir").select_one("form.cadastro")
        assert not novo.select_one("[name=ativo]")
        assert novo.select_one(f"[name={id_form}]")["value"] == "-1"
        if item == "usuario":
            assert novo.select_one("#barraSenha") and novo.select_one("#nivelSenha")
        enviar(admin, novo, **atributos)
        id = int(
            sql(f"select {cod} from {tabela} where {atributo}='{atributos[atributo]}'")
        )
        query = f"from {tabela} where {cod}={id}"
        check("select ativo " + query, 1)
        b = op("Alterar", **{key: id})
        assert b.select_one("#ativo[checked]:not([disabled])")
        if item == "curso":
            assert (
                b.select_one("[name=modalidadeCurso][checked]")["value"]
                == atributos["modalidadeCurso"]
            )
            assert (
                b.select_one("[name=duracaoCurso] option[selected]")["value"]
                == atributos["duracaoCurso"]
            )
        if item == "usuario":
            assert b.select_one("#barraSenha")
            assert b.select_one("input[name=senha]")["value"] == ""
            atributos.update(senha="", confirmaSenha="")
        invalido = enviar(
            admin, b.select_one("form.cadastro"), **{**atributos, atributo: ""}
        )
        assert invalido.select_one("[role=alert]") and invalido.select_one(
            "#ativo:not([checked])"
        )
        check("select ativo " + query, 1)
        atributos[atributo] += " edição"
        enviar(admin, invalido.select_one("form.cadastro"), **atributos)
        check("select ativo " + query, 0)
        b = op("Alterar", **{key: id})
        assert b.select_one("#ativo:not([checked])")
        enviar(admin, b.select_one("form.cadastro"), ativo=1, **atributos)
        check("select ativo " + query, 1)
        check("select " + atributo + " " + query, atributos[atributo])
        if item == "usuario":
            aluno = login("loginqa")
            notas = add(aluno, "alunonota.ConsultarNota")
            assert "Nenhuma nota lançada" in notas.select_one(".vazio").text
            assert not notas.select_one("table.grade")
            por_nome = op("ListarAluno", letra="N")
            assert [td.text for td in por_nome.select("tr.registro td:last-child")] == [
                atributos["nome"]
            ]
            assert atributos["nome"] not in op("ListarAluno", letra="L").text
        b = op("Selecionar", **{key: id})
        assert b.select_one(".ficha .lancada").text == "Ativo"
        desativar = b.select_one('[name=novoEstado][value="0"]').find_parent("form")
        assert desativar.select_one(f"[name={key}]")["value"] == str(id)
        op("Selecionar", **{key: 2})
        enviar(admin, desativar)
        if item == "usuario":
            call(aluno, "cadastro.alunonota.ConsultarNota", 302)
        check("select ativo " + query, 0)
        b = op("Selecionar", **{key: id})
        assert b.select_one(".ficha .pendente").text == "Inativo"
        enviar(admin, b.select_one('[name=novoEstado][value="1"]').find_parent("form"))
        check("select ativo " + query, 1)
        excluir = b.select_one("button.remover").find_parent("form")
        assert "confirm(" in excluir["onsubmit"]
        assert "excluído com sucesso" in enviar(admin, excluir).text
        check("select count(*) " + query, 0)
        check(f"select count(*) from {tabela} where {cod}=2", 1)
        print(nome, "OK")


if __name__ == "__main__":
    if not __debug__:
        raise RuntimeError("Execute sem -O para verificar as asserções.")
    with tempfile.TemporaryDirectory() as pasta:
        # Copiar também os scripts SQL para manter o volume e os rótulos SELinux originais.
        arquivo = Path(pasta) / "compose.yaml"
        shutil.copytree(raiz / "docker/mysql", arquivo.parent / "docker/mysql")
        config = (raiz / "compose.yaml").read_text()
        if "127.0.0.1:8080:8080" not in config or "context: ." not in config:
            raise RuntimeError("Confira o compose.yaml antes de executar o teste.")
        config = config.replace("127.0.0.1:8080:8080", "127.0.0.1:18089:8080").replace(
            '      - "127.0.0.1:3306:3306"', ""
        )
        config = config.replace("context: .", f"context: {raiz}").replace(
            "restart: unless-stopped", 'restart: "no"'
        )
        arquivo.write_text(config)
        try:
            compose("up", "-d", "--build")
            esperar()
            if os.getenv("SCONTROL_JUNIT"):
                testar_java(os.environ["SCONTROL_JUNIT"])
            telas()
            padrao_das_telas()
            atalhos_antigos()
            detalhes_e_vinculos()
            vincular_disciplina()
            erros_e_acesso()
            consultas_escolares()
            validar_lancamentos()
            validar_cadastros()
            vinculo_simultaneo()
            cadastros()
            caderneta()
            testar_diario()
        finally:
            compose("down", "--volumes", "--rmi", "local")
