package br.scontrol.actions.cadastro.modulo;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ModuloDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Listar extends Action {

    private List listaModulo = new ArrayList();
    public String where = "";

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuModulo/listar.jsp");

        String letra = request.getParameter("letra");

        preencherListaModulos(letra);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaModulos(String letra) {

        if (letra == null) {
        } else {
            where = "Where Modulo like ('" + letra + "%')";
        }
        ModuloDAO moduloDAO = new ModuloDAO();
        try {
            listaModulo = moduloDAO.listar(where);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getListaModulo() {
        return listaModulo;
    }
}

