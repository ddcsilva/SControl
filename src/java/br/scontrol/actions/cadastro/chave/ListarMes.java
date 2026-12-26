package br.scontrol.actions.cadastro.chave;

import br.scontrol.controller.Action;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListarMes extends Action {
    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        return Diario.consultar(request, false, false);
    }
}
