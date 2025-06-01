package br.scontrol.actions.cadastro.presenca;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.PresencaDAO;
import br.scontrol.model.dto.PresencaDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    PresencaDTO cursoDTO = new PresencaDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.presenca.Listar");

        int codigoPresenca = Integer.parseInt(request.getParameter("codigoPresenca"));
        cursoDTO.setCodigoPresenca(codigoPresenca);

        excluirPresenca();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void excluirPresenca() {

        PresencaDAO presencaDAO = new PresencaDAO();
        try {
            cursoDTO = presencaDAO.excluir(cursoDTO);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}

