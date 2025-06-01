package br.scontrol.actions.cadastro.modulo;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ModuloDAO;
import br.scontrol.model.dto.ModuloDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    ModuloDTO moduloDTO = new ModuloDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.modulo.Listar");

        // int codigoModulo = Integer.parseInt(request.getParameter("codigoModulo"));
        //moduloDTO.setCodigoModulo(codigoModulo);
        moduloDTO = (ModuloDTO) request.getSession().getAttribute("moduloDTO");
        
        excluirModulo();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void excluirModulo() {

        ModuloDAO moduloDAO = new ModuloDAO();
        try {
            moduloDTO = moduloDAO.excluir(moduloDTO);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
