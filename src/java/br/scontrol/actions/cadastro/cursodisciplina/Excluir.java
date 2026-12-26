package br.scontrol.actions.cadastro.cursodisciplina;

import br.scontrol.actions.cadastro.Vinculo;
import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDisciplinaDAO;
import br.scontrol.model.dto.CursoDisciplinaDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    CursoDisciplinaDTO cursoDisciplinaDTO = new CursoDisciplinaDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage(Vinculo.listaCursos(request));

        int codigoCursoDisciplina = Integer.parseInt(request.getParameter("codigoCursoDisciplina"));
        cursoDisciplinaDTO.setCodigoCursoDisciplina(codigoCursoDisciplina);

        excluirCursoDisciplina();

        request.setAttribute("action", this);

        return getNextPage();
    }

    private void excluirCursoDisciplina() {

        CursoDisciplinaDAO cursoDisciplinaDAO = new CursoDisciplinaDAO();
        try {
            cursoDisciplinaDTO = cursoDisciplinaDAO.excluir(cursoDisciplinaDTO);
        } catch (SQLException ex) {
            getErrors().add("Chave estrangeira");
        }
    }
}

