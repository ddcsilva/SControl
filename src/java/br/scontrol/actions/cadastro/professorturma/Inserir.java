package br.scontrol.actions.cadastro.professorturma;

import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.professorturma.ProfessorTurmaHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private ProfessorTurmaHelper professorTurmaHelper = new ProfessorTurmaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuProfessorTurma/formulario.jsp");

        int codigoProfessorTurma = -1;
        getProfessorTurmaHelper().getProfessorTurmaDTO().setCodigoProfessorTurma(codigoProfessorTurma);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public ProfessorTurmaHelper getProfessorTurmaHelper() {
        return professorTurmaHelper;
    }
}

