package br.scontrol.actions.cadastro.conteudo;

import br.scontrol.controller.Action;
import br.scontrol.view.cadastro.conteudo.ConteudoHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private ConteudoHelper conteudoHelper = new ConteudoHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuConteudo/formulario.jsp");

        int codigoConteudo = -1;
        getConteudoHelper().getConteudoDTO().setCodigoConteudo(codigoConteudo);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public ConteudoHelper getConteudoHelper() {
        return conteudoHelper;
    }
}

