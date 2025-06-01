package br.scontrol.actions.cadastro.turma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.TurmaDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Listar extends Action {

    private List listaTurmas = new ArrayList();
    public String where = "";

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuTurma/listar.jsp");

        String letra = request.getParameter("letra");

        preencherListaTurmas(letra);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaTurmas(String letra) {

        if (letra == null) {
        } else {
            where = "Where Turma like ('" + letra + "%')";
        }
        TurmaDAO turmaDAO = new TurmaDAO();
        try {
            listaTurmas = turmaDAO.listar(where);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getListaTurmas() {
        return listaTurmas;
    }
}

