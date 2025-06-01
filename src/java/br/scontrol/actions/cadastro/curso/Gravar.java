package br.scontrol.actions.cadastro.curso;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dto.CursoDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.curso.CursoHelper;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private CursoHelper cursoHelper = new CursoHelper();
    int verifica = 0;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        CursoDAO cursoDAO = new CursoDAO();
        CursoDTO cursoDTO = new CursoDTO();

        setNextPage("Controller.fwk?_action=cadastro.curso.Listar");

      //  cursoDTO = formularioParaCursoDTO(request);

        formularioParaCursoDTO(request);

        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("Controller.fwk?_action=HTML/menuCurso/formulario.jsp");
        } else {
            try {
                   cursoDTO = cursoDAO.verificar(getCursoHelper().getCursoDTO());
            } catch (SQLException ex) {
                Logger.getLogger(Gravar.class.getName()).log(Level.SEVERE, null, ex);
            }

                if (verifica != 1) {
                if (cursoDTO != null) {
                this.getErrors().add("Curso já cadastrado!");
                request.setAttribute("action", this);
                this.setNextPage("Controller.fwk?_action=HTML/menuCurso/formulario.jsp");
            } else {

                try {
                    getCursoHelper().setCursoDTO(cursoDAO.gravar(getCursoHelper().getCursoDTO()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } else {
                try {
                    getCursoHelper().setCursoDTO(cursoDAO.gravar(getCursoHelper().getCursoDTO()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }

        return getNextPage();
    }


        private void formularioParaCursoDTO(HttpServletRequest request) {
        CursoDTO cursoDTO = getCursoHelper().getCursoDTO();

        boolean ativo = (request.getParameter("ativo") != null && request.getParameter("ativo").equals("1") ? true : false);

        cursoDTO.setCodigoCurso(Integer.parseInt(request.getParameter("codigoCurso")));
        cursoDTO.setCurso(request.getParameter("curso"));
        if (Utilitario.isEmpty(cursoDTO.getCurso())) {
            getErrors().add("Campo CURSO é obrigatório");
        } else if (cursoDTO.getCurso().length() <= 2) {
            getErrors().add("Campo CURSO deve conter mais de 2 caracteres");
        }
        verifica = (Integer.parseInt(request.getParameter("codigoModificacao")));
        
        cursoDTO.setDuracaoCurso(request.getParameter("duracaoCurso"));
        cursoDTO.setModalidadeCurso(request.getParameter("modalidadeCurso"));
        if (cursoDTO.getModalidadeCurso() == null) {
            getErrors().add("Campo MODALIDADE é obrigatório");
        }
        cursoDTO.setAtivo(ativo);

      //  return cursoDTO;
    }

    public CursoHelper getCursoHelper() {
        return cursoHelper;
    }
}
