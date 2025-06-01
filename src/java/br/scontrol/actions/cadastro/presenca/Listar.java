package br.scontrol.actions.cadastro.presenca;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.PresencaDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Listar extends Action {

    private List listaPresenca = new ArrayList();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuFrequencia/listar.jsp");

        preencherListaPresencas();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaPresencas() {

        PresencaDAO presencaDAO = new PresencaDAO();
        try {
            listaPresenca = presencaDAO.listar();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getListaPresenca() {
        return listaPresenca;
    }
}

