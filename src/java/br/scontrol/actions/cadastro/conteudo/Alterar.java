package br.scontrol.actions.cadastro.conteudo;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ConteudoDAO;
import br.scontrol.view.cadastro.conteudo.ConteudoHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Alterar extends Action {

    private ConteudoHelper conteudoHelper = new ConteudoHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuConteudo/formularioAlterar.jsp");

        int codigoConteudo = Integer.parseInt(request.getParameter("codigoConteudo"));
        getConteudoHelper().getConteudoDTO().setCodigoConteudo(codigoConteudo);

        selcionarConteudo();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selcionarConteudo() {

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
