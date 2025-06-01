package br.scontrol.actions.cadastro.chave;

import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.chave.ChaveHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private ChaveHelper chaveHelper = new ChaveHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuDiario/formulario.jsp");

        int codigoChave = -1;
        getChaveHelper().getChaveDTO().setCodigoChave(codigoChave);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public ChaveHelper getChaveHelper() {
        return chaveHelper;
    }
}

