package br.scontrol.actions.cadastro.curso;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Listar extends Action {

    private List listaCursos = new ArrayList();
    public String where = "";

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=/HTML/menuCurso/listar.jsp");

        String letra = request.getParameter("letra");

        preencherListaCursos(letra);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaCursos(String letra) {

        if (letra == null) {
        } else {
        where = "Where Curso like ('"+letra+"%')";
        }
        CursoDAO cursoDAO = new CursoDAO();
        try {
            listaCursos = cursoDAO.listar(where);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getListaCursos() {
        return listaCursos;
    }
}

