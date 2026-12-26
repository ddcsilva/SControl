package br.scontrol.actions.cadastro.alunoturma;

import br.scontrol.actions.cadastro.Vinculo;
import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.alunoturma.AlunoTurmaHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private AlunoTurmaHelper alunoTurmaHelper = new AlunoTurmaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        Vinculo.usuario(request, "codigoUsuario", 3);

        setNextPage("Controller.fwk?_action=/HTML/menuAlunoTurma/formulario.jsp");

        int codigoAlunoTurma = -1;
        getAlunoTurmaHelper().getAlunoTurmaDTO().setCodigoAlunoTurma(codigoAlunoTurma);

        request.setAttribute("action", this);

        return getNextPage();
    }

    public AlunoTurmaHelper getAlunoTurmaHelper() {
        return alunoTurmaHelper;
    }
}
