package br.scontrol.actions.cadastro.nota;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.NotaDAO;
import br.scontrol.view.cadastro.nota.NotaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Alterar extends Action {

    private NotaHelper notaHelper = new NotaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuNota/formularioAlterar.jsp");

        int codigoNota = Integer.parseInt(request.getParameter("codigoNota"));
        getNotaHelper().getNotaDTO().setCodigoNota(codigoNota);

        selecionarNota();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selecionarNota() {

        NotaDAO notaDAO = new NotaDAO();
        try {
            getNotaHelper().setNotaDTO(notaDAO.selecionar(getNotaHelper().getNotaDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public NotaHelper getNotaHelper() {
        return notaHelper;
    }
}
