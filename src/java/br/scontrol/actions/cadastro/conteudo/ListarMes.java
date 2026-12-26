package br.scontrol.actions.cadastro.conteudo;

import br.scontrol.controller.Action;
import br.scontrol.actions.cadastro.chave.Diario;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListarMes extends Action {
    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        Diario.preparar(request);
        return Diario.abrir(request, Integer.parseInt(request.getParameter("codigoChave")), true);
    }
}
