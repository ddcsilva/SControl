package br.scontrol.actions.cadastro.cursodisciplina;

import br.scontrol.actions.cadastro.usuario.*;
import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dao.CursoDisciplinaDAO;
import br.scontrol.model.dao.UsuarioDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListarCurso extends Action {

    private List listaCursos = new ArrayList();
    public String where = "";

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuCurso/listar.jsp");

        String letra = request.getParameter("letra");

        preencherListaCursos(letra);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaCursos(String letra) {

        if (letra == null) {
        } else {
            where = "and Curso like ('" + letra + "%')";
        }
        CursoDAO cursoDAO = new CursoDAO();
        try {
            listaCursos = cursoDAO.listarCursos(where);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getListaCursos() {
        return listaCursos;
    }
}

