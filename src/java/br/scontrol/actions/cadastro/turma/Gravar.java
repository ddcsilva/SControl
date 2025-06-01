package br.scontrol.actions.cadastro.turma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dto.TurmaDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.turma.TurmaHelper;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private TurmaHelper turmaHelper = new TurmaHelper();
    int verifica = 0;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        TurmaDAO turmaDAO = new TurmaDAO();
        TurmaDTO turmaDTO = new TurmaDTO();

        setNextPage("Controller.fwk?_action=cadastro.turma.Listar");

        formularioParaTurmaDTO(request);

        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("Controller.fwk?_action=HTML/menuTurma/formulario.jsp");
        } else {
            try {
                turmaDTO = turmaDAO.verificar(getTurmaHelper().getTurmaDTO());
                }
             catch (SQLException ex) {
                Logger.getLogger(Gravar.class.getName()).log(Level.SEVERE, null, ex);
            }

            if (verifica != 1) {
            if (turmaDTO != null) {
                this.getErrors().add("Turma já cadastrada!");
                request.setAttribute("action", this);
                this.setNextPage("Controller.fwk?_action=HTML/menuTurma/formulario.jsp");
            } else {
                try {
                    getTurmaHelper().setTurmaDTO(turmaDAO.gravar(getTurmaHelper().getTurmaDTO()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } else {
                try {
                    getTurmaHelper().setTurmaDTO(turmaDAO.gravar(getTurmaHelper().getTurmaDTO()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }
        return getNextPage();
    }

    private void formularioParaTurmaDTO(HttpServletRequest request) {
        TurmaDTO turmaDTO = getTurmaHelper().getTurmaDTO();

        boolean ativo = (request.getParameter("ativo") != null && request.getParameter("ativo").equals("1") ? true : false);

        turmaDTO.setCodigoTurma(Integer.parseInt(request.getParameter("codigoTurma")));

        turmaDTO.setTurma(request.getParameter("turma"));
        if (Utilitario.isEmpty(turmaDTO.getTurma())) {
            getErrors().add("Campo TURMA é obrigatório");
        }
        verifica = (Integer.parseInt(request.getParameter("codigoModificacao")));

        turmaDTO.setSiglaTurma(request.getParameter("siglaTurma"));
        if (Utilitario.isEmpty(turmaDTO.getSiglaTurma())) {
            getErrors().add("Campo SIGLA é obrigatório");
        }

        turmaDTO.setAtivo(ativo);

    }

    public TurmaHelper getTurmaHelper() {
        return turmaHelper;
    }
}
