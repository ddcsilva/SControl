package br.scontrol.actions.cadastro.disciplina;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.DisciplinaDAO;
import br.scontrol.model.dto.DisciplinaDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    DisciplinaDTO disciplinaDTO = new DisciplinaDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.disciplina.Listar");

       // int codigoDisciplina = Integer.parseInt(request.getParameter("codigoDisciplina"));
        //disciplinaDTO.setCodigoDisciplina(codigoDisciplina);
        disciplinaDTO = (DisciplinaDTO) request.getSession().getAttribute("disciplinaDTO");

        excluirDisciplina();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void excluirDisciplina() {

        DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
        try {
            disciplinaDTO = disciplinaDAO.excluir(disciplinaDTO);
        } catch (SQLException ex) {
            getErrors().add("Chave estrangeira");
        }
    }
}

