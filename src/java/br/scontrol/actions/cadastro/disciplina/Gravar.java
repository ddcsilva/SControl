package br.scontrol.actions.cadastro.disciplina;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.DisciplinaDAO;
import br.scontrol.model.dto.DisciplinaDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.disciplina.DisciplinaHelper;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private DisciplinaHelper disciplinaHelper = new DisciplinaHelper();
    int verifica = 0;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
        DisciplinaDTO disciplinaDTO = new DisciplinaDTO();

        setNextPage("Controller.fwk?_action=cadastro.disciplina.Listar");

        formularioParaDisciplinaDTO(request);

        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("Controller.fwk?_action=HTML/menuDisciplina/formulario.jsp");
        } else {
            try {
               disciplinaDTO = disciplinaDAO.verificar(getDisciplinaHelper().getDisciplinaDTO());
            } catch (SQLException ex) {
                Logger.getLogger(Gravar.class.getName()).log(Level.SEVERE, null, ex);
            }

            if (verifica != 1) {
            if (disciplinaDTO != null) {
                this.getErrors().add("Disciplina já cadastrada!");
                request.setAttribute("action", this);
                this.setNextPage("Controller.fwk?_action=HTML/menuDisciplina/formulario.jsp");
            } else {

                try {
                    getDisciplinaHelper().setDisciplinaDTO(disciplinaDAO.gravar(getDisciplinaHelper().getDisciplinaDTO()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } else {
                try {
                    getDisciplinaHelper().setDisciplinaDTO(disciplinaDAO.gravar(getDisciplinaHelper().getDisciplinaDTO()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                      }
                 }
            }


        return getNextPage();
    }

    private void formularioParaDisciplinaDTO(HttpServletRequest request) {
        DisciplinaDTO disciplinaDTO = getDisciplinaHelper().getDisciplinaDTO();

        boolean ativo = (request.getParameter("ativo") != null && request.getParameter("ativo").equals("1") ? true : false);

        disciplinaDTO.setCodigoDisciplina(Integer.parseInt(request.getParameter("codigoDisciplina")));

        disciplinaDTO.setDisciplina(request.getParameter("disciplina"));
        if (Utilitario.isEmpty(disciplinaDTO.getDisciplina())) {
            getErrors().add("Campo DISCIPLINA é obrigatório");
        }
        verifica = (Integer.parseInt(request.getParameter("codigoModificacao")));
        disciplinaDTO.setSiglaDisciplina(request.getParameter("siglaDisciplina"));

        disciplinaDTO.setAtivo(ativo);

    }

    public DisciplinaHelper getDisciplinaHelper() {
        return disciplinaHelper;
    }
} 
