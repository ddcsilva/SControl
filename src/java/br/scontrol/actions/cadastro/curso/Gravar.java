package br.scontrol.actions.cadastro.curso;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dto.CursoDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.curso.CursoHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private CursoHelper cursoHelper = new CursoHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        formularioParaCursoDTO(request);
        CursoDTO curso = cursoHelper.getCursoDTO();
        boolean novo = curso.getCodigoCurso() == -1;
        CursoDAO dao = new CursoDAO();
        try {
            if (getErrorsSize() == 0 && dao.verificar(curso) != null)
                getErrors().add("Curso já cadastrado!");
            if (getErrorsSize() > 0) {
                request.setAttribute("action", this);
                return novo ? "HTML/menuCurso/formulario.jsp" : "HTML/menuCurso/formularioAlterar.jsp";
            }
            dao.gravar(curso);
        } catch (SQLException ex) {
            throw new IllegalStateException("Não foi possível gravar o cadastro.", ex);
        }
        setNextPage("Controller.fwk?_action=cadastro.curso.Listar");
        return getNextPage();
    }

    private void formularioParaCursoDTO(HttpServletRequest request) {
        CursoDTO cursoDTO = getCursoHelper().getCursoDTO();

        cursoDTO.setCodigoCurso(Integer.parseInt(request.getParameter("codigoCurso")));
        cursoDTO.setCurso(request.getParameter("curso"));
        if (Utilitario.isEmpty(cursoDTO.getCurso())) {
            getErrors().add("Campo CURSO é obrigatório");
        } else if (cursoDTO.getCurso().length() <= 2) {
            getErrors().add("Campo CURSO deve conter mais de 2 caracteres");
        }

        cursoDTO.setDuracaoCurso(request.getParameter("duracaoCurso"));
        cursoDTO.setModalidadeCurso(request.getParameter("modalidadeCurso"));
        if (Utilitario.isEmpty(cursoDTO.getDuracaoCurso())) {
            getErrors().add("Informe a duração do curso.");
        }
        if (Utilitario.isEmpty(cursoDTO.getModalidadeCurso())) {
            getErrors().add("Campo MODALIDADE é obrigatório");
        }
        cursoDTO.setAtivo(cursoDTO.getCodigoCurso() == -1 || "1".equals(request.getParameter("ativo")));
    }

    public CursoHelper getCursoHelper() {
        return cursoHelper;
    }
}
