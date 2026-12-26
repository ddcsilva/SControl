package br.scontrol.actions.cadastro.turma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dto.TurmaDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.turma.TurmaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private TurmaHelper turmaHelper = new TurmaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        formularioParaTurmaDTO(request);
        TurmaDTO turma = turmaHelper.getTurmaDTO();
        boolean novo = turma.getCodigoTurma() == -1;
        TurmaDAO dao = new TurmaDAO();
        try {
            if (getErrorsSize() == 0 && dao.verificar(turma) != null)
                getErrors().add("Turma já cadastrada!");
            if (getErrorsSize() > 0) {
                request.setAttribute("action", this);
                return novo ? "HTML/menuTurma/formulario.jsp" : "HTML/menuTurma/formularioAlterar.jsp";
            }
            dao.gravar(turma);
        } catch (SQLException ex) {
            throw new IllegalStateException("Não foi possível gravar o cadastro.", ex);
        }
        setNextPage("Controller.fwk?_action=cadastro.turma.Listar");
        return getNextPage();
    }

    private void formularioParaTurmaDTO(HttpServletRequest request) {
        TurmaDTO turmaDTO = getTurmaHelper().getTurmaDTO();

        turmaDTO.setCodigoTurma(Integer.parseInt(request.getParameter("codigoTurma")));

        turmaDTO.setTurma(request.getParameter("turma"));
        if (Utilitario.isEmpty(turmaDTO.getTurma())) {
            getErrors().add("Campo TURMA é obrigatório");
        }

        turmaDTO.setSiglaTurma(request.getParameter("siglaTurma"));
        if (Utilitario.isEmpty(turmaDTO.getSiglaTurma())) {
            getErrors().add("Campo SIGLA é obrigatório");
        }

        turmaDTO.setAtivo(turmaDTO.getCodigoTurma() == -1 || "1".equals(request.getParameter("ativo")));
    }

    public TurmaHelper getTurmaHelper() {
        return turmaHelper;
    }
}
