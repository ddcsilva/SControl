package br.scontrol.actions.cadastro.alunoturma;

import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.alunoturma.AlunoTurmaHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private AlunoTurmaHelper alunoTurmaHelper = new AlunoTurmaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=/HTML/menuAlunoTurma/formulario.jsp");

        int codigoAlunoTurma = -1;
        getAlunoTurmaHelper().getAlunoTurmaDTO().setCodigoAlunoTurma(codigoAlunoTurma);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public AlunoTurmaHelper getAlunoTurmaHelper() {
        return alunoTurmaHelper;
    }
}
