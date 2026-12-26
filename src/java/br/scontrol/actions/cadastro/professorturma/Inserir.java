package br.scontrol.actions.cadastro.professorturma;

import br.scontrol.actions.cadastro.Vinculo;
import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.professorturma.ProfessorTurmaHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private ProfessorTurmaHelper professorTurmaHelper = new ProfessorTurmaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        Vinculo.usuario(request, "codigoUsuario", 2);

        setNextPage("HTML/menuProfessorTurma/formulario.jsp");

        int codigoProfessorTurma = -1;
        getProfessorTurmaHelper().getProfessorTurmaDTO().setCodigoProfessorTurma(codigoProfessorTurma);

        request.setAttribute("action", this);

        return getNextPage();
    }

    public ProfessorTurmaHelper getProfessorTurmaHelper() {
        return professorTurmaHelper;
    }
}

