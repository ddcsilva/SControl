# S-Control

![Java 8](https://img.shields.io/badge/Java%208-57606A?style=flat)
![JSP + Servlets](https://img.shields.io/badge/JSP%20%2B%20Servlets-57606A?style=flat)
![Tomcat 8.5](https://img.shields.io/badge/Tomcat%208.5-57606A?style=flat)
![MySQL 5.7](https://img.shields.io/badge/MySQL%205.7-57606A?style=flat)
![Docker Compose](https://img.shields.io/badge/Docker%20Compose-57606A?style=flat)
[![MIT](https://img.shields.io/badge/MIT-57606A?style=flat)](LICENSE)

O S-Control é uma caderneta escolar em Java. O professor faz a chamada, registra o conteúdo e lança notas. O aluno vê suas notas e faltas por disciplina. O administrador organiza os cursos e vincula alunos e professores às turmas.

[Como começar](#como-começar) · [Uma aula de 2010](#uma-aula-de-2010) · [Galeria](#galeria) · [Tecnologias](#tecnologias) · [Testes](#testes) · [English](README.md)

![Diário de Classe com cinco aulas de março de 2010 e o estado da chamada e do conteúdo de cada aula](docs/telas/diario.jpg)

<a id="rocket-como-executar"></a>

## Como começar

> **Uso local com dados fictícios.** As senhas ficam em texto simples e o administrador do MySQL não tem senha. Não exponha os serviços à internet nem use dados reais de alunos.
>
> O Compose usa [init.sql](docker/mysql/init.sql) e [seed.sql](docker/mysql/seed.sql) na primeira inicialização de um banco vazio. Os scripts recriam tabelas e substituem dados. Faça um backup antes de trabalhar com uma base existente e nunca execute esses scripts sobre ela.

Use Docker com o plugin Compose. A primeira montagem precisa de internet para obter as imagens e as bibliotecas Java. Deixe livres as portas locais 8080 e 3306.

Na pasta do projeto, execute o comando abaixo.

```sh
docker compose up -d --build
```

Aguarde a inicialização do MySQL e do Tomcat e abra [localhost:8080](http://localhost:8080/). Para acompanhar a inicialização, use `docker compose logs -f`.

| Perfil | Usuário | Senha inicial | O que experimentar |
| --- | --- | --- | --- |
| Administrador | `admin` | `admin` | Cadastros, vínculos e relatórios em PDF |
| Professor | `professor` | `professor` | Diário, chamada, notas e frequência por período |
| Aluno | `aluno` | `aluno` | Consulta das próprias notas e faltas |

<details>
<summary>Executar com Podman</summary>

Na máquina usada na restauração, o Docker Compose aponta para o Podman pelo contexto `podman-Podman`. Confira o nome do seu contexto com `docker context ls`.

```sh
DOCKER_CONTEXT=podman-Podman DOCKER_BUILDKIT=0 docker compose up -d --build
```

</details>

### Parar e retomar

Use `docker compose stop` para parar e `docker compose start` para voltar. O MySQL guarda os lançamentos em um volume separado dos fontes. Faça uma cópia do banco se quiser guardar alterações próprias. O comando `docker compose down --volumes` apaga esse volume.

### Cópia para preservação

O pacote offline é guardado à parte, fora do Git. Ele traz as imagens prontas da aplicação e do MySQL para Linux/amd64, a configuração do Compose, os dados de demonstração e instruções de uso. Com um ambiente de contêineres compatível já instalado, é possível iniciar a demonstração sem baixar dependências. O pacote usa a porta 18080 e um volume próprio.

<a id="calendar-uma-aula-de-2010"></a>

## Uma aula de 2010

1. Entre como **professor**, abra **Diário de Classe** e escolha **Análise de Sistemas - Manhã**.
2. Deixe as datas em branco e clique em **Consultar**. O diário mostra as aulas mais recentes primeiro. Na base de demonstração, abra **Visualizar** na aula de **08/03/2010** para conferir o conteúdo de Programação Orientada a Objetos e a chamada.
3. Em **Relatórios**, selecione a mesma turma, o **1º Período** e **Programação Orientada a Objetos**. Consulte de **08/03/2010** a **15/03/2010**.
4. Saia e entre como **aluno**. Em **Minhas Faltas**, consulte o **1º Período**. Em **Programação Orientada a Objetos**, o aluno compareceu às quatro aulas do dia 8 e a três das quatro do dia 15. São sete presenças, uma falta e **87,5% de frequência**.

As datas vêm da demonstração. Se você já tinha um banco, a consulta sem datas permite localizar as aulas que estão nele.

<a id="camera-galeria"></a>

## Galeria

Abra cada item para ver a tela com os dados de demonstração.

<details>
<summary>Cursos</summary>

![Lista de cursos com índice alfabético](docs/telas/cursos.jpg)

</details>

<details>
<summary>Disciplinas do curso</summary>

![Disciplinas vinculadas ao curso de Análise de Sistemas](docs/telas/vinculos.jpg)

</details>

<details>
<summary>Minhas Notas</summary>

![Notas por curso, turma e disciplina](docs/telas/notas.jpg)

</details>

<details>
<summary>Minhas Faltas</summary>

![Aulas, presenças e faltas por disciplina no primeiro período](docs/telas/faltas.jpg)

</details>

<details>
<summary>Relatórios em PDF</summary>

![Menu dos seis relatórios de alunos, professores, cursos, disciplinas, módulos e turmas](docs/telas/relatorios.jpg)

</details>

<a id="gear-tecnologias"></a>

## Tecnologias

A restauração preserva a organização do código Java, as páginas JSP, o calendário e os créditos de 2010. Os botões seguem o estilo do formulário original. As versões abaixo identificam o ambiente em que o projeto voltou a funcionar. As versões exatas do servidor e do JDK usados no desenvolvimento em 2010 não ficaram registradas.

| Parte | Tecnologia |
| --- | --- |
| Interface | JSP, JSTL 1.1.2, HTML, CSS, JavaScript e DHTML Calendar 0.9.3 |
| Aplicação | Java 8, Servlets, ações, DAOs e DTOs |
| Servidor | Apache Tomcat 8.5.100 |
| Banco de dados | MySQL 5.7.44, JDBC e Connector/J 5.1.6 |
| Relatórios | iText 1.02b |
| Execução local | [Dockerfile](Dockerfile) e [Compose](compose.yaml) |

Os [fontes Java](src/java/br/scontrol) organizam as ações, as consultas e os dados de cada tela. A [interface](web/HTML) usa os [trechos JSP compartilhados](web/WEB-INF) e a [folha de estilos](web/CSS/style.css).

<a id="regras-da-caderneta"></a>

## Decisões técnicas

**Como evitar uma segunda chamada para a mesma aula.** Ao receber uma turma, módulo, disciplina e data já cadastrados, o [diário](src/java/br/scontrol/actions/cadastro/chave/Diario.java) abre a aula existente. Assim, o professor pode completar o conteúdo sem perder a frequência lançada. Se uma base antiga tiver duplicatas, escolha a aula pelo código. Cada professor mantém seu conteúdo e a turma compartilha a chamada.

- **Frequência.** Cada chamada registra o total de presenças nas quatro aulas do dia. O banco original não identifica os horários das faltas. Chamadas pendentes ficam fora do cálculo.
- **Notas.** O professor lança notas inteiras de 0 a 10 por curso, turma e disciplina. Um campo em branco no lançamento coletivo preserva a nota anterior. O banco original não associa notas a módulos.
- **Cadastros.** Os novos registros começam ativos. Na edição, o administrador pode alterar a situação. Para manter a senha atual de um usuário, deixe os dois campos de senha vazios.

**Conexão com o MySQL.** A classe [Database.java](src/java/br/scontrol/model/dao/Database.java) acessa o MySQL em `localhost:3306`. Para manter o endereço JDBC original, o [Compose](compose.yaml) usa `network_mode: "service:db"` para que o Tomcat e o MySQL compartilhem as mesmas interfaces de rede. O serviço `db` publica as duas portas em `127.0.0.1`.

<a id="white_check_mark-testes"></a>

## Testes

O [teste de integração](test/integracao.py) cria uma instalação descartável na porta 18089. Ele verifica os três perfis, as permissões, os cadastros, os vínculos, o diário, as notas, a chamada, os seis PDFs e a persistência após reinício. Também simula envios simultâneos e consultas em abas diferentes.

Use Python 3 com `requests` e `beautifulsoup4`, Docker Compose e o comando `pdftotext` do Poppler.

```sh
python3 test/integracao.py
```

Para incluir os [testes Java](test/br/scontrol), use um JDK que aceite `javac --release 8` e indique a pasta com `junit-4.13.2.jar` e `hamcrest-core-1.3.jar`. Os testes de banco alteram dados e devem rodar apenas na instalação descartável.

```sh
SCONTROL_JUNIT=/caminho/dos/jars python3 test/integracao.py
```

Para conferir os níveis da barra de senha, use Node.js 20 ou superior. O aplicativo em si funciona sem Node.js.

```sh
node --test test/validaSenha.test.js
```

<a id="busts_in_silhouette-autores"></a>

## Origem e créditos

Em 2010, a Lore e eu desenvolvemos o S-Control como TCC da graduação em **Análise e Desenvolvimento de Sistemas na FAETEC**. Não cheguei a apresentar o S-Control.

A faculdade onde fizemos o projeto já não existe mais. Guardei o S-Control para poder abrir a caderneta de novo, com o mesmo cabeçalho azul e os nossos nomes lá no rodapé.

Em 2014, voltei à **ETEP Faculdades** para concluir o último módulo do curso. Foi lá que apresentei o [PFC - Personal Financial Control](https://github.com/ddcsilva/personal-financial-control) como meu TCC.

[Danilo Silva](https://github.com/ddcsilva) e Lore · FAETEC · 2010

<a id="balance_scale-licença"></a>

## Licença

O código original do S-Control está disponível sob a [licença MIT](LICENSE). Os componentes de terceiros mantêm suas próprias licenças. O [DHTML Calendar 0.9.3](web/include/jscalendar-0.9.3/README), de Mihai Bazon, usa a GNU LGPL.
