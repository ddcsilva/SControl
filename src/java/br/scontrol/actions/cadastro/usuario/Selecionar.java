package br.scontrol.actions.cadastro.usuario;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.view.cadastro.usuario.UsuarioHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Selecionar extends Action {

    private UsuarioHelper usuarioHelper = new UsuarioHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuUsuario/descricao.jsp");

        int codigoUsuario = Integer.parseInt(request.getParameter("codigoUsuario"));
        getUsuarioHelper().getUsuarioDTO().setCodigoUsuario(codigoUsuario);

        selecionarUsuario();

        request.getSession().setAttribute("action", this);
        request.getSession().setAttribute("usuarioDTO", getUsuarioHelper().getUsuarioDTO());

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
