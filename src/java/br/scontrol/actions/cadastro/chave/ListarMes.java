package br.scontrol.actions.cadastro.chave;

import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.chave.ChaveHelper;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListarMes extends Action {

    private ChaveHelper chaveHelper = new ChaveHelper();
    private List listaMes = new ArrayList();
    public String where = "";

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuDiario/listarMes.jsp");

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }


    public ChaveHelper getChaveHelper() {
        return chaveHelper;
    }

    public List getListaPresenca() {
        return listaMes;
    }
}


