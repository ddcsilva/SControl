package br.scontrol.actions.login;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ValidarLogin extends Action {

    private UsuarioDTO usuarioDTO = new UsuarioDTO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        usuarioDTO.setUsuario(request.getParameter("usuario"));
        usuarioDTO.setSenha(request.getParameter("senha"));

        if (request.getSession(false) != null) request.getSession(false).invalidate();
        validaLogin();

        if (usuarioDTO == null || usuarioDTO.getTipoUsuario() < 1 || usuarioDTO.getTipoUsuario() > 3) {
            usuarioDTO = null;
            getErrors().add("Usuário ou senha inválidos.");
            setNextPage("Controller.fwk?_action=/HTML/login/login.jsp");
        } else {
            if (usuarioDTO.getTipoUsuario() == 1) {
                setNextPage("Controller.fwk?_action=/HTML/menuAdministrador/administrador.jsp");
            } else if (usuarioDTO.getTipoUsuario() == 2) {
                setNextPage("Controller.fwk?_action=/HTML/menuProfessor/professor.jsp");
            } else if (usuarioDTO.getTipoUsuario() == 3) {
                setNextPage("Controller.fwk?_action=/HTML/menuAluno/aluno.jsp");
            }

            usuarioDTO.setSenha(null);
            request.getSession().setAttribute("sessaoUsuarioLogado", "");
            request.getSession().setAttribute("usuarioDTO", this.getUsuarioDTO());
            request.getSession().setAttribute("sessaoUsuarioCodigo", this.getUsuarioDTO().getCodigoUsuario());
        }

        request.setAttribute("action", this);
        request.getSession().setAttribute("user", this.getUsuarioDTO());
        return getNextPage();
    }

    private void validaLogin() {
        try {
            usuarioDTO = usuarioDAO.validarLogin(usuarioDTO.getUsuario(), usuarioDTO.getSenha());
        } catch (SQLException ex) {
            getErrors().add("Problemas de conexão com o Banco de Dados!");
            usuarioDTO = null;
        }
    }

    public UsuarioDTO getUsuarioDTO() {
        return usuarioDTO;
    }
}
