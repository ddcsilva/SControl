package br.scontrol.actions.cadastro.chave;

import br.scontrol.controller.Action;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Visualizar extends Action {
    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        Diario.preparar(request);
        return Diario.abrir(request, Integer.parseInt(request.getParameter("codigoChave")), false);
    }
}
