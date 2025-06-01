package br.scontrol.actions.cadastro.modulo;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ModuloDAO;
import br.scontrol.view.cadastro.modulo.ModuloHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Selecionar extends Action {

    private ModuloHelper moduloHelper = new ModuloHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuModulo/descricao.jsp");

        int codigoModulo = Integer.parseInt(request.getParameter("codigoModulo"));
        getModuloHelper().getModuloDTO().setCodigoModulo(codigoModulo);

        selecionarModulo();
        request.getSession().setAttribute("moduloDTO", getModuloHelper().getModuloDTO());
        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selecionarModulo() {

        ModuloDAO moduloDAO = new ModuloDAO();
        try {
            getModuloHelper().setModuloDTO(moduloDAO.selecionar(getModuloHelper().getModuloDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public ModuloHelper getModuloHelper() {
        return moduloHelper;
    }
}
