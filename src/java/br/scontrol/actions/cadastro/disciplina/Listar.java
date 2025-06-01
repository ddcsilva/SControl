package br.scontrol.actions.cadastro.disciplina;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.DisciplinaDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Listar extends Action {

    private List listaDisciplinas = new ArrayList();
    public String where = "";

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=/HTML/menuDisciplina/listar.jsp");

        String letra = request.getParameter("letra");

        preencherListaDisciplinas(letra);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaDisciplinas(String letra) {

        if (letra == null) {
        } else {
            where = "Where Disciplina like ('" + letra + "%')";
        }
        DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
        try {
            listaDisciplinas = disciplinaDAO.listar(where);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getListaDisciplinas() {
        return listaDisciplinas;
    }
}

