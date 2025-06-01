package br.scontrol.actions.cadastro.conteudo;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ConteudoDAO;
import br.scontrol.view.cadastro.conteudo.ConteudoHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Selecionar extends Action {

    private ConteudoHelper conteudoHelper = new ConteudoHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuConteudo/formulario.jsp");

        int codigoConteudo = Integer.parseInt(request.getParameter("codigoConteudo"));
        getConteudoHelper().getConteudoDTO().setCodigoConteudo(codigoConteudo);

        selecionarConteudo();
        request.getSession().setAttribute("conteudoDTO", getConteudoHelper().getConteudoDTO());
        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selecionarConteudo() {

        ConteudoDAO conteudoDAO = new ConteudoDAO();
        try {
            getConteudoHelper().setConteudoDTO(conteudoDAO.selecionar(getConteudoHelper().getConteudoDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public ConteudoHelper getConteudoHelper() {
        return conteudoHelper;
    }
}
