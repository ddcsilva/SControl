package br.scontrol.actions.cadastro.professorturma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ProfessorTurmaDAO;
import br.scontrol.model.dto.ProfessorTurmaDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    ProfessorTurmaDTO professorTurmaDTO = new ProfessorTurmaDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.usuario.ListarProfessor");

        int codigoProfessorTurma = Integer.parseInt(request.getParameter("codigoProfessorTurma"));
        professorTurmaDTO.setCodigoProfessorTurma(codigoProfessorTurma);

        excluirProfessorTurma();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void excluirProfessorTurma() {

        ProfessorTurmaDAO professorTurmaDAO = new ProfessorTurmaDAO();
        try {
            professorTurmaDTO = professorTurmaDAO.excluir(professorTurmaDTO);
        } catch (SQLException ex) {
            getErrors().add("Chave estrangeira");
        }
    }
}

