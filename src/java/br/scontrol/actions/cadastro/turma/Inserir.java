package br.scontrol.actions.cadastro.turma;

import br.scontrol.actions.cadastro.disciplina.*;
import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.turma.TurmaHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private TurmaHelper turmaHelper = new TurmaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuTurma/formulario.jsp");

        int codigoTurma = -1;
        getTurmaHelper().getTurmaDTO().setCodigoTurma(codigoTurma);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public TurmaHelper getTurmaHelper() {
        return turmaHelper;
    }
}

