package br.scontrol.actions.cadastro.chave;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ChaveDAO;
import br.scontrol.view.cadastro.chave.ChaveHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Alterar extends Action {

    private ChaveHelper chaveHelper = new ChaveHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuDiario/alterar.jsp");

        int codigoChave = Integer.parseInt(request.getParameter("codigoChave"));
        getChaveHelper().getChaveDTO().setCodigoChave(codigoChave);

        selecionarChave();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selecionarChave() {

        ChaveDAO chaveDAO = new ChaveDAO();
        try {
            getChaveHelper().setChaveDTO(chaveDAO.selecionarLazyAttributes(getChaveHelper().getChaveDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public ChaveHelper getChaveHelper() {
        return chaveHelper;
    }
}
