package br.scontrol.actions.cadastro.curso;

import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.curso.CursoHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private CursoHelper cursoHelper = new CursoHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuCurso/formulario.jsp");

        int codigoCurso = -1;
        getCursoHelper().getCursoDTO().setCodigoCurso(codigoCurso);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public CursoHelper getCursoHelper() {
        return cursoHelper;
    }
}

