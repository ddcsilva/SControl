package br.scontrol.actions.login;

import br.scontrol.controller.Action;
import br.scontrol.model.dto.UsuarioDTO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Logoff extends Action {

    private UsuarioDTO usuarioDTO = new UsuarioDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=HTML/login/login.jsp");

        if (request.getSession(false) != null) request.getSession(false).invalidate();
        return getNextPage();
    }

    public UsuarioDTO getUsuarioDTO() {
        return usuarioDTO;
    }
}
