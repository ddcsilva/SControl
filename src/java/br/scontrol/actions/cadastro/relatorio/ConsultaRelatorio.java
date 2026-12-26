package br.scontrol.actions.cadastro.relatorio;

import br.scontrol.controller.Action;
import br.scontrol.actions.cadastro.chave.Diario;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ConsultaRelatorio extends Action {
    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        return Diario.consultar(request, true, true);
    }
}
