package br.scontrol.actions.cadastro.turma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dto.*;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AtivarDesativar extends Action {

    private TurmaDTO turmaDTO = null;
    private TurmaDAO turmaDAO = new TurmaDAO();
    private int strAtivo;
    private boolean strAtivo2;
    private String strMensagem;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.turma.Listar");

        turmaDTO = (TurmaDTO) request.getSession().getAttribute("turmaDTO");

        if (turmaDTO.isAtivo()) {
            strAtivo = 0;
            strAtivo2 = true;
        } else {
            strAtivo = 1;
            strAtivo2 = false;
        }

        try {
            turmaDAO.atualizar(turmaDTO.getCodigoTurma(), strAtivo);
            turmaDTO.setAtivo(strAtivo2);

        } catch (SQLException ex) {
            Logger.getLogger(AtivarDesativar.class.getName()).log(Level.SEVERE, null, ex);
        }

        this.getErrors().add(strMensagem);
        //request.setAttribute("action", this);

        return getNextPage();
    }
}
