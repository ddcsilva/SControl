package br.scontrol.controller;

import br.scontrol.model.dao.TabelaDAO;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.UsuarioDTO;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

/**
 * Classe responsável por instanciar as Actions da aplicação
 *
 */
public class Controller extends HttpServlet
{
    private String prefixoAction; // prefixo dos pacotes das classes Action

    public Controller()
    {
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException
    {
        boolean externa = request.getDispatcherType() == javax.servlet.DispatcherType.REQUEST;
        if (externa)
            request.setCharacterEncoding("UTF-8");
        try {
            String rota = request.getParameter("_action");
            if (rota == null || !rota.matches("/?HTML/(?:[a-zA-Z]+/)+[a-zA-Z]+[.]jsp|(?:cadastro[.][a-z]+|login|pdf)[.][A-Za-z0-9]+")) {
                response.sendError(400);
                return;
            }
            if (rota.startsWith("/")) rota = rota.substring(1);
            if (externa) rota = destinoMenu(rota);
            response.setHeader("Cache-Control", "no-store");
            if (externa) {
                TabelaDAO.iniciarRequisicao();
                if (!autorizar(request, response, rota)) return;
            }

            // Os encaminhamentos para JSP mantêm a seção da ação que carregou a tela.
            if (externa || !rota.startsWith("HTML/")) request.setAttribute("rotaMenu", rota);
            String destino = rota;
            if (!rota.startsWith("HTML/")) {
                Action action = createAction(rota);
                if (action == null) {
                    response.sendError(404);
                    return;
                }
                destino = action.execute(response, request);
                if (externa) informarResultado(request, rota, action);
            }
            if (!response.isCommitted() && destino != null) {
                request.getRequestDispatcher(destino).forward(request, response);
            }
        } catch (IllegalArgumentException ex) {
            if (!response.isCommitted()) response.sendError(400, "Dados inválidos. Confira o formulário.");
        } catch (SQLException ex) {
            throw new ServletException("Não foi possível verificar o acesso.", ex);
        } finally {
            if (externa) TabelaDAO.encerrarRequisicao();
        }
    }

    // Favoritos das versões antigas também devem passar pelas ações que carregam os dados.
    private String destinoMenu(String rota) {
        switch (rota) {
            case "HTML/menuAdministrador/RelatoriosAdm/aluno.jsp":
                return "HTML/menuAdministrador/relatorios.jsp";
            case "HTML/menuProfessor/diario.jsp":
                return "cadastro.chave.ListarMes";
            case "HTML/menuProfessor/notas.jsp":
            case "HTML/menuProfessor/selecao.jsp":
                return "HTML/menuNota/selecao.jsp";
            case "HTML/menuProfessor/listarModulos.jsp":
            case "HTML/menuProfessor/relatorioMes.jsp":
            case "HTML/menuProfessor/listarRelatorio.jsp":
                return "cadastro.relatorio.ListarModulos";
            case "cadastro.alunonota.ListarModulos":
            case "HTML/menuAluno/listarModulosNota.jsp":
            case "HTML/menuAluno/listar.jsp":
                return "cadastro.alunonota.ConsultarNota";
            case "HTML/menuAluno/listarModulos.jsp":
            case "HTML/menuAluno/listarFaltas.jsp":
                return "cadastro.alunofalta.ListarModulos";
            default:
                return rota;
        }
    }

    private void informarResultado(HttpServletRequest req, String rota, Action action) {
        if (req.getAttribute("mensagem") != null || req.getAttribute("aviso") != null
                || req.getAttribute("erro") != null || rota.startsWith("cadastro.chave.")) return;
        if (action.getErrorsSize() > 0) {
            if (rota.endsWith(".Excluir"))
                req.setAttribute("erro", "Não foi possível excluir o registro. Verifique os vínculos existentes.");
            return;
        }
        if (rota.endsWith(".Gravar") || rota.equals("cadastro.nota.AlterarNota"))
            req.setAttribute("mensagem", "Dados gravados com sucesso.");
        else if (rota.endsWith(".Excluir"))
            req.setAttribute("mensagem", "Registro excluído com sucesso.");
        else if (rota.endsWith(".AtivarDesativar"))
            req.setAttribute("mensagem", "Situação do cadastro atualizada com sucesso.");
    }

    private boolean autorizar(HttpServletRequest request, HttpServletResponse response, String rota)
            throws IOException, SQLException {
        if (rota.equals("HTML/login/login.jsp") || rota.equals("login.Logoff")) return true;
        if (rota.equals("login.ValidarLogin")) {
            if ("POST".equals(request.getMethod())) return true;
            response.sendError(405);
            return false;
        }
        HttpSession sessao = request.getSession(false);
        UsuarioDTO usuario = sessao == null ? null : (UsuarioDTO) sessao.getAttribute("user");
        // Uma conta desativada ou com perfil alterado precisa entrar novamente.
        if (usuario != null) {
            UsuarioDTO atual = new UsuarioDAO().selecionar(usuario);
            if (atual == null || !atual.isAtivo() || atual.getTipoUsuario() != usuario.getTipoUsuario()) {
                sessao.invalidate();
                usuario = null;
            }
        }
        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/");
            return false;
        }

        boolean gravacao = rota.endsWith(".Excluir") || rota.endsWith(".AtivarDesativar")
                || rota.endsWith(".Gravar") || rota.endsWith(".Gravar2") || rota.endsWith(".GravarAlteracao")
                || rota.equals("cadastro.nota.AlterarNota") || rota.equals("cadastro.nota.Inserir")
                || rota.equals("cadastro.presenca.Inserir");
        if (gravacao && !"POST".equals(request.getMethod())) {
            response.sendError(405);
            return false;
        }

        // Os filtros alfabéticos do cadastro aceitam apenas uma inicial.
        String letra = request.getParameter("letra");
        String pagina = request.getParameter("paginaLista");
        if (pagina != null && !pagina.matches("[0-9]{1,8}")) {
            response.sendError(400);
            return false;
        }
        if (letra != null && !letra.matches("[A-Za-z]?")) {
            response.sendError(400);
            return false;
        }

        switch (usuario.getTipoUsuario()) {
            case 1:
                if ((rota.equals("cadastro.usuario.Excluir") || rota.equals("cadastro.usuario.AtivarDesativar"))
                        && Integer.parseInt(request.getParameter("codigoUsuario")) == usuario.getCodigoUsuario())
                    break;
                if (rota.startsWith("pdf.") || rota.startsWith("HTML/menuAdministrador/")
                        || rota.matches("cadastro[.](usuario|curso|disciplina|modulo|turma|alunoturma|professorturma|cursodisciplina)[.].+"))
                    return true;
                break;
            case 2:
                if (rota.startsWith("HTML/menuProfessor/") || rota.equals("HTML/menuNota/selecao.jsp")
                        || AcessoProfessor.permitido(request, rota, usuario.getCodigoUsuario()))
                    return true;
                break;
            case 3:
                if (rota.startsWith("HTML/menuAluno/") || rota.startsWith("cadastro.alunonota.")
                        || rota.startsWith("cadastro.alunofalta.")) return true;
                break;
        }
        response.sendError(403);
        return false;
    }

    /**
     * Instancia Action a partir do nome
     * @param String - nome completo da classe Action . Ex : br.faetec.aplicacao.NomeDaClasse
     * @return Action - instância da Action
     */
    private Action createAction(String classe)
    {
        Action action = null;
        try
        {
            action = (Action)Class.forName((new StringBuilder()).append(prefixoAction).append(classe).toString()).newInstance();
        }
        catch(InstantiationException ex)
        {
            ex.printStackTrace();
        }
        catch(IllegalAccessException ex)
        {
            ex.printStackTrace();
        }
        catch(ClassNotFoundException ex)
        {
            ex.printStackTrace();
        }
        return action;
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException
    {
        processRequest(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException
    {
        processRequest(request, response);
    }

    public String getServletInfo()
    {
        return "Controller.fwk created by Pedro Quina";
    }

    public void init()
        throws ServletException
    {
        super.init();
        prefixoAction = (new StringBuilder()).append(getInitParameter("prefixAction")).append(".actions.").toString();
    }

}
