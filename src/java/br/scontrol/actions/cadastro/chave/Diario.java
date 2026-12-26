package br.scontrol.actions.cadastro.chave;

import br.scontrol.model.dao.ChaveDAO;
import br.scontrol.model.dao.ConteudoDAO;
import br.scontrol.model.dao.PresencaDAO;
import br.scontrol.model.dto.ChaveDTO;
import br.scontrol.model.dto.FiltroDiario;
import br.scontrol.model.dto.UsuarioDTO;
import br.scontrol.view.cadastro.chave.ChaveHelper;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

/** Contexto da consulta na própria página. Uma segunda aba pode abrir outra aula. */
public final class Diario {
    private static final int POR_PAGINA = 10;
    private static final String FORMULARIO = "HTML/menuDiario/listarMes.jsp";

    private Diario() {}

    public static UsuarioDTO usuario(HttpServletRequest req) {
        return (UsuarioDTO) req.getSession().getAttribute("user");
    }

    private static int numero(HttpServletRequest req, String campo) {
        String valor = req.getParameter(campo);
        return valor == null || valor.isEmpty() ? 0 : Integer.parseInt(valor);
    }

    private static FiltroDiario filtro(HttpServletRequest req, String prefixo) {
        String dia = prefixo.isEmpty() ? req.getParameter("data") : null;
        return new FiltroDiario(numero(req, prefixo + "turma"), numero(req, prefixo + "modulo"),
                numero(req, prefixo + "disciplina"), dia == null ? req.getParameter(prefixo + "dataInicial") : dia,
                dia == null ? req.getParameter(prefixo + "dataFinal") : dia);
    }

    private static String parametros(FiltroDiario f, String prefixo) {
        return "&" + prefixo + "turma=" + f.getTurma() + "&" + prefixo + "modulo=" + f.getModulo()
                + "&" + prefixo + "disciplina=" + f.getDisciplina() + "&" + prefixo + "dataInicial=" + f.getInicial()
                + "&" + prefixo + "dataFinal=" + f.getTermino();
    }

    private static void retorno(HttpServletRequest req, FiltroDiario f, int pagina) {
        String consulta = parametros(f, "");
        req.setAttribute("filtro", f);
        req.setAttribute("consulta", consulta);
        req.setAttribute("contexto", parametros(f, "f_") + "&pagina=" + pagina);
        req.setAttribute("voltar", "Controller.fwk?_action=cadastro.chave.Listar" + consulta + "&pagina=" + pagina);
    }

    public static void preparar(HttpServletRequest req) {
        if (req.getParameter("f_turma") != null)
            retorno(req, filtro(req, "f_"), Math.max(1, numero(req, "pagina")));
        else
            req.setAttribute("voltar", "Controller.fwk?_action=cadastro.chave.ListarMes");
    }

    private static void opcoes(HttpServletRequest req) {
        ChaveHelper helper = new ChaveHelper();
        helper.setUsuarioDTO(usuario(req));
        req.setAttribute("opcoes", helper);
    }

    public static String consultar(HttpServletRequest req, boolean relatorio, boolean pesquisar) {
        opcoes(req);
        req.setAttribute("relatorio", relatorio);
        if (!pesquisar) return FORMULARIO;
        try {
            FiltroDiario f = filtro(req, "");
            List<ChaveDTO> aulas = new ChaveDAO().listar(f, usuario(req).getCodigoUsuario());
            int paginas = Math.max(1, (aulas.size() + POR_PAGINA - 1) / POR_PAGINA);
            int pagina = Math.max(1, Math.min(paginas, numero(req, "pagina")));
            retorno(req, f, pagina);
            if (relatorio) {
                int pendentes = 0;
                for (ChaveDTO aula : aulas) if (!aula.isFrequencia()) pendentes++;
                req.setAttribute("pendentes", pendentes);
                req.setAttribute("linhas", new PresencaDAO().selecionarRelatorio(f));
            } else {
                int inicio = (pagina - 1) * POR_PAGINA;
                req.setAttribute("pagina", pagina);
                req.setAttribute("paginas", paginas);
                req.setAttribute("aulas", aulas.subList(inicio, Math.min(inicio + POR_PAGINA, aulas.size())));
            }
        } catch (IllegalArgumentException ex) {
            req.setAttribute("erro", ex.getMessage());
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao consultar o diário.", ex);
        }
        return FORMULARIO;
    }

    public static String nova(HttpServletRequest req) {
        preparar(req);
        opcoes(req);
        return "HTML/menuDiario/formulario.jsp";
    }

    public static String registrar(HttpServletRequest req) {
        preparar(req);
        try {
            ChaveDTO nova = new ChaveDTO();
            FiltroDiario selecao = filtro(req, "");
            List<ChaveDTO> anteriores = new ChaveDAO().registrar(selecao, usuario(req).getCodigoUsuario(), nova);
            if (req.getAttribute("filtro") == null) retorno(req, selecao, 1);
            if (anteriores.size() > 1) {
                req.setAttribute("aulas", anteriores);
                req.setAttribute("aviso", "Há mais de uma aula com esses dados. Escolha o diário que deseja abrir.");
                return "HTML/menuDiario/listar.jsp";
            }
            if (anteriores.isEmpty()) {
                req.setAttribute("mensagem", "Aula cadastrada com sucesso.");
                return abrir(req, nova.getCodigoChave(), true);
            }
            req.setAttribute("aviso", "Aula já cadastrada. Abrimos o diário existente. Os lançamentos foram preservados.");
            return abrir(req, anteriores.get(0).getCodigoChave(), true);
        } catch (IllegalArgumentException ex) {
            req.setAttribute("erro", ex.getMessage());
            return nova(req);
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao cadastrar a aula.", ex);
        }
    }

    public static ChaveDTO aula(HttpServletRequest req, int codigo) throws SQLException {
        ChaveDTO aula = new ChaveDAO().selecionar(codigo, usuario(req).getCodigoUsuario());
        req.setAttribute("aula", aula);
        return aula;
    }

    public static String abrir(HttpServletRequest req, int codigo, boolean editar) {
        try {
            aula(req, codigo);
            req.setAttribute("editar", editar);
            req.setAttribute("conteudos", new ConteudoDAO().listar(codigo, usuario(req).getCodigoUsuario()));
            req.setAttribute("frequencias", new PresencaDAO().listarAula(codigo));
            return "HTML/menuDiario/alterar.jsp";
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao abrir o diário.", ex);
        }
    }
}
