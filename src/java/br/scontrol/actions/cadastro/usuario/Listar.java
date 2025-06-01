package br.scontrol.actions.cadastro.usuario;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.UsuarioDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Listar extends Action {

    private List listaUsuarios = new ArrayList();
    public String where = "";

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuUsuario/listar.jsp");

        String letra = request.getParameter("letra");

        preencherListaUsuarios(letra);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaUsuarios(String letra) {

        if (letra == null) {
        } else {
            where = "and Usuario like ('" + letra + "%')";
        }
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        try {
            listaUsuarios = usuarioDAO.listar(where);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getListaUsuarios() {
        return listaUsuarios;
    }
}

