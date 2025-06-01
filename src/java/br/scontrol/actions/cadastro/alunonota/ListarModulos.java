package br.scontrol.actions.cadastro.alunonota;

import br.scontrol.actions.cadastro.alunofalta.*;
import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.chave.ChaveHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class ListarModulos extends Action {
    private ChaveHelper chaveHelper = new ChaveHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuAluno/listarModulosNota.jsp");

        int codigoChave = -1;
        getChaveHelper().getChaveDTO().setCodigoChave(codigoChave);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public ChaveHelper getChaveHelper() {
        return chaveHelper;
    }
}
