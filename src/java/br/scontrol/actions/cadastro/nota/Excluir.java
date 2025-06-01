package br.scontrol.actions.cadastro.nota;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.NotaDAO;
import br.scontrol.model.dto.NotaDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    NotaDTO notaDTO = new NotaDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.nota.Listar");

        notaDTO = (NotaDTO) request.getSession().getAttribute("notaDTO");

        excluirNota();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void excluirNota() {

        NotaDAO notaDAO = new NotaDAO();
        try {
            notaDTO = notaDAO.excluir(notaDTO);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}

