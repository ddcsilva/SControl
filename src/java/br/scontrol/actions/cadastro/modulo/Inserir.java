package br.scontrol.actions.cadastro.modulo;

import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.modulo.ModuloHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private ModuloHelper moduloHelper = new ModuloHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuModulo/formulario.jsp");

        int codigoModulo = -1;
        getModuloHelper().getModuloDTO().setCodigoModulo(codigoModulo);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public ModuloHelper getModuloHelper() {
        return moduloHelper;
    }
}

