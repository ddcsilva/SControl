package br.scontrol.actions.cadastro.chave;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ChaveDAO;
import br.scontrol.model.dto.ChaveDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    ChaveDTO chaveDTO = new ChaveDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.chave.Listar");

        int codigoChave = Integer.parseInt(request.getParameter("codigoChave"));
        chaveDTO.setCodigoChave(codigoChave);

        excluirChave();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void excluirChave() {

        ChaveDAO chaveDAO = new ChaveDAO();
        try {
            chaveDTO = chaveDAO.excluir(chaveDTO);
        } catch (SQLException ex) {
            getErrors().add("Chave estrangeira");
        }
    }
}

