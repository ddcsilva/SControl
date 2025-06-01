package br.scontrol.actions.cadastro.professorturma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ProfessorTurmaDAO;
import br.scontrol.model.dto.ProfessorTurmaDTO;
import br.scontrol.view.cadastro.professorturma.ProfessorTurmaHelper;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private ProfessorTurmaHelper professorTurmaHelper = new ProfessorTurmaHelper();
    int verifica = 0;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        ProfessorTurmaDAO professorTurmaDAO = new ProfessorTurmaDAO();
        ProfessorTurmaDTO professorTurmaDTO = new ProfessorTurmaDTO();

        setNextPage("Controller.fwk?_action=cadastro.usuario.ListarProfessor");

        formularioParaProfessorTurmaDTO(request);


        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("Controller.fwk?_action=HTML/menuProfessorTurma/formulario.jsp");
        } else {

            try {
                professorTurmaDTO = professorTurmaDAO.verificar(getProfessorTurmaHelper().getProfessorTurmaDTO());
            } catch (SQLException ex) {
                Logger.getLogger(Gravar.class.getName()).log(Level.SEVERE, null, ex);
            }

            if (verifica != 1 && request.getParameter("professor") != null) {
                if (professorTurmaDTO != null) {
                    this.getErrors().add("Turma já cadastrada para este Professor!");
                    request.setAttribute("action", this);
                    this.setNextPage("Controller.fwk?_action=HTML/menuProfessorTurma/formulario.jsp");
                } else {

                    try {
                        getProfessorTurmaHelper().setProfessorTurmaDTO(professorTurmaDAO.gravar(getProfessorTurmaHelper().getProfessorTurmaDTO()));
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }
            } else {
                try {
                    getProfessorTurmaHelper().setProfessorTurmaDTO(professorTurmaDAO.gravar(getProfessorTurmaHelper().getProfessorTurmaDTO()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }

        return getNextPage();
    }


    private void formularioParaProfessorTurmaDTO(HttpServletRequest request) {
        ProfessorTurmaDTO professorTurmaDTO = getProfessorTurmaHelper().getProfessorTurmaDTO();

        professorTurmaDTO.setCodigoProfessorTurma(Integer.parseInt(request.getParameter("codigoProfessorTurma")));

        professorTurmaDTO.getUsuarioDTO().setCodigoUsuario(Integer.parseInt(request.getParameter("professor")));

        professorTurmaDTO.getTurmaDTO().setCodigoTurma(Integer.parseInt(request.getParameter("turma")));
        verifica = (Integer.parseInt(request.getParameter("codigoModificacao")));
        if (professorTurmaDTO.getTurmaDTO().getCodigoTurma() == -1) {
            getErrors().add("Campo Turma é obrigatório");
        }

    }

    public ProfessorTurmaHelper getProfessorTurmaHelper() {
        return professorTurmaHelper;
    }
}
