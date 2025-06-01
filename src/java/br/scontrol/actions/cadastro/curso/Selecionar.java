package br.scontrol.actions.cadastro.curso;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.view.cadastro.curso.CursoHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Selecionar extends Action {

    private CursoHelper cursoHelper = new CursoHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuCurso/descricao.jsp");

        int codigoCurso = Integer.parseInt(request.getParameter("codigoCurso"));
        getCursoHelper().getCursoDTO().setCodigoCurso(codigoCurso);

        selecionarCurso();
        request.getSession().setAttribute("cursoDTO", getCursoHelper().getCursoDTO());
        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selecionarCurso() {

        CursoDAO cursoDAO = new CursoDAO();
        try {
            getCursoHelper().setCursoDTO(cursoDAO.selecionar(getCursoHelper().getCursoDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public CursoHelper getCursoHelper() {
        return cursoHelper;
    }
}
