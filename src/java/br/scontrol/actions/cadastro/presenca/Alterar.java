package br.scontrol.actions.cadastro.presenca;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.PresencaDAO;
import br.scontrol.view.cadastro.presenca.PresencaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Alterar extends Action {

    private PresencaHelper presencaHelper = new PresencaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuFrequencia/formulario.jsp");

        int codigoPresenca = Integer.parseInt(request.getParameter("codigoPresenca"));
        getPresencaHelper().getPresencaDTO().setCodigoPresenca(codigoPresenca);

        selecionarPresenca();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selecionarPresenca() {

        PresencaDAO presencaDAO = new PresencaDAO();
        try {
            getPresencaHelper().setPresencaDTO(presencaDAO.selecionar(getPresencaHelper().getPresencaDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public PresencaHelper getPresencaHelper() {
        return presencaHelper;
    }
}
