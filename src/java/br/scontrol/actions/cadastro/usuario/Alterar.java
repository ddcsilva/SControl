package br.scontrol.actions.cadastro.usuario;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.view.cadastro.usuario.UsuarioHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Alterar extends Action {

    private UsuarioHelper usuarioHelper = new UsuarioHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuUsuario/formularioAlterar.jsp");

        int codigoUsuario = Integer.parseInt(request.getParameter("codigoUsuario"));
        getUsuarioHelper().getUsuarioDTO().setCodigoUsuario(codigoUsuario);

        selecionarUsuario();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selecionarUsuario() {

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        try {
            getUsuarioHelper().setUsuarioDTO(usuarioDAO.selecionar(getUsuarioHelper().getUsuarioDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public UsuarioHelper getUsuarioHelper() {
        return usuarioHelper;
    }
}
