package br.scontrol.actions.cadastro.cursodisciplina;

import br.scontrol.actions.cadastro.Vinculo;
import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.cursodisciplina.CursoDisciplinaHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private CursoDisciplinaHelper cursoDisciplinaHelper = new CursoDisciplinaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        Vinculo.curso(request, "codigoCurso");

        setNextPage("Controller.fwk?_action=/HTML/menuCursoDisciplina/formulario.jsp");

        int codigoCursoDisciplina = -1;
        getCursoDisciplinaHelper().getCursoDisciplinaDTO().setCodigoCursoDisciplina(codigoCursoDisciplina);

        request.setAttribute("action", this);

        return getNextPage();
    }

    public CursoDisciplinaHelper getCursoDisciplinaHelper() {
        return cursoDisciplinaHelper;
    }
}

