package br.scontrol.actions.cadastro.disciplina;

import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.disciplina.DisciplinaHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private DisciplinaHelper disciplinaHelper = new DisciplinaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuDisciplina/formulario.jsp");

        int codigoDisciplina = -1;
        getDisciplinaHelper().getDisciplinaDTO().setCodigoDisciplina(codigoDisciplina);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public DisciplinaHelper getDisciplinaHelper() {
        return disciplinaHelper;
    }
}

