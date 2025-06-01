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

        validaLogin();

        if (usuarioDTO == null) {
            getErrors().add("Usuario ou Senha inválidos");
            setNextPage("Controller.fwk?_action=/HTML/login/login.jsp");
        } else {
            if (usuarioDTO.getTipoUsuario() == 1) {
                setNextPage("Controller.fwk?_action=/HTML/menuAdministrador/administrador.jsp");
            } else if (usuarioDTO.getTipoUsuario() == 2) {
                setNextPage("Controller.fwk?_action=/HTML/menuProfessor/professor.jsp");
            } else if (usuarioDTO.getTipoUsuario() == 3) {
                setNextPage("Controller.fwk?_action=/HTML/menuAluno/aluno.jsp");
            }

            request.getSession().setAttribute("usuarioDTO", this.getUsuarioDTO());
            request.getSession().setAttribute("sessaoUsuarioCodigo", this.getUsuarioDTO().getCodigoUsuario());
        }
        request.getSession().setAttribute("sessaoUsuarioLogado", "");

        request.getSession().setAttribute("action", this);
        request.getSession().setAttribute("user", this.getUsuarioDTO());
        return getNextPage();
    }

    private void validaLogin() {
        try {
            usuarioDTO = usuarioDAO.validarLogin(usuarioDTO.getUsuario(), usuarioDTO.getSenha());
        } catch (SQLException ex) {
            getErrors().add("Problemas de conexão com o Banco de Dados! (" + ex.getMessage() + ")");
            usuarioDTO = null;
        }
    }

    public UsuarioDTO getUsuarioDTO() {
        return usuarioDTO;
    }
}
