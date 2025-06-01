package br.scontrol.actions.cadastro.alunoturma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.AlunoTurmaDAO;
import br.scontrol.model.dto.AlunoTurmaDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    AlunoTurmaDTO alunoTurmaDTO = new AlunoTurmaDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.usuario.ListarAluno");

        int codigoAlunoTurma = Integer.parseInt(request.getParameter("codigoAlunoTurma"));
        alunoTurmaDTO.setCodigoAlunoTurma(codigoAlunoTurma);

        excluirAlunoTurma();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void excluirAlunoTurma() {

        AlunoTurmaDAO alunoTurmaDAO = new AlunoTurmaDAO();
        try {
            alunoTurmaDTO = alunoTurmaDAO.excluir(alunoTurmaDTO);
        } catch (SQLException ex) {
            getErrors().add("Chave estrangeira");
        }
    }
}
