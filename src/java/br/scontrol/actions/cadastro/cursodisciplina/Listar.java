package br.scontrol.actions.cadastro.cursodisciplina;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDisciplinaDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Listar extends Action {

    private List listaCursoDisciplinas = new ArrayList();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=/HTML/menuCursoDisciplina/listar.jsp");

        String codigoCurso = request.getParameter("codigoCurso");
        String nomeCurso = request.getParameter("curso");

        CursoDisciplinaDAO cursoDisciplinaDAO = new CursoDisciplinaDAO();
        try {
            listaCursoDisciplinas = cursoDisciplinaDAO.listar(codigoCurso, "");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        request.getSession().setAttribute("codigoCurso", codigoCurso);
        request.getSession().setAttribute("curso", nomeCurso);
        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public List getListaCursoDisciplinas() {
        return listaCursoDisciplinas;
    }
}