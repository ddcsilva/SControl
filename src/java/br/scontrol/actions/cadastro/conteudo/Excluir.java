package br.scontrol.actions.cadastro.conteudo;

import br.scontrol.controller.Action;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {
    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        return Conteudo.EXCLUIR.executar(request);
    }
}
