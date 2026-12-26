package br.scontrol.actions.cadastro.disciplina;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.DisciplinaDAO;
import br.scontrol.model.dto.DisciplinaDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.disciplina.DisciplinaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private DisciplinaHelper disciplinaHelper = new DisciplinaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        formularioParaDisciplinaDTO(request);
        DisciplinaDTO disciplina = disciplinaHelper.getDisciplinaDTO();
        boolean novo = disciplina.getCodigoDisciplina() == -1;
        DisciplinaDAO dao = new DisciplinaDAO();
        try {
            if (getErrorsSize() == 0 && dao.verificar(disciplina) != null)
                getErrors().add("Disciplina já cadastrada!");
            if (getErrorsSize() > 0) {
                request.setAttribute("action", this);
                return novo ? "HTML/menuDisciplina/formulario.jsp" : "HTML/menuDisciplina/formularioAlterar.jsp";
            }
            dao.gravar(disciplina);
        } catch (SQLException ex) {
            throw new IllegalStateException("Não foi possível gravar o cadastro.", ex);
        }
        setNextPage("Controller.fwk?_action=cadastro.disciplina.Listar");
        return getNextPage();
    }

    private void formularioParaDisciplinaDTO(HttpServletRequest request) {
        DisciplinaDTO disciplinaDTO = getDisciplinaHelper().getDisciplinaDTO();

        disciplinaDTO.setCodigoDisciplina(Integer.parseInt(request.getParameter("codigoDisciplina")));

        disciplinaDTO.setDisciplina(request.getParameter("disciplina"));
        if (Utilitario.isEmpty(disciplinaDTO.getDisciplina())) {
            getErrors().add("Campo DISCIPLINA é obrigatório");
        }
        disciplinaDTO.setSiglaDisciplina(request.getParameter("siglaDisciplina"));

        disciplinaDTO.setAtivo(disciplinaDTO.getCodigoDisciplina() == -1 || "1".equals(request.getParameter("ativo")));
    }

    public DisciplinaHelper getDisciplinaHelper() {
        return disciplinaHelper;
    }
}
