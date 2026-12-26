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

        moduloDTO.setCodigoModulo(Integer.parseInt(request.getParameter("codigoModulo")));
        
        excluirModulo();

        request.setAttribute("action", this);

        return getNextPage();
    }

    private void excluirModulo() {

        ModuloDAO moduloDAO = new ModuloDAO();
        try {
            moduloDTO = moduloDAO.excluir(moduloDTO);
        } catch (SQLException ex) {
            getErrors().add("Não foi possível excluir o módulo.");
        }
    }
}
