package br.scontrol.actions.cadastro.turma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dto.TurmaDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    TurmaDTO turmaDTO = new TurmaDTO();
    
    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {


        setNextPage("Controller.fwk?_action=cadastro.turma.Listar");

        turmaDTO = (TurmaDTO) request.getSession().getAttribute("turmaDTO");

        excluirTurma();

        request.getSession().setAttribute("action", this);

        return getNextPage();

    }

        private void excluirTurma() {

        TurmaDAO turmaDAO = new TurmaDAO();
                    
        try {
            turmaDTO = turmaDAO.excluir(turmaDTO);
        }
        catch (SQLException ex) {
            getErrors().add("Chave estrangeira");
        }
       
        }

    }

   