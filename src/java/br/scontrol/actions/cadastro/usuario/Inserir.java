package br.scontrol.actions.cadastro.usuario;

import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.usuario.UsuarioHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private UsuarioHelper usuarioHelper = new UsuarioHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuUsuario/formulario.jsp");

        int codigoUsuario = -1;
        getUsuarioHelper().getUsuarioDTO().setTipoUsuario(3);
        getUsuarioHelper().getUsuarioDTO().setCodigoUsuario(codigoUsuario);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public UsuarioHelper getUsuarioHelper() {
        return usuarioHelper;
    }
}

