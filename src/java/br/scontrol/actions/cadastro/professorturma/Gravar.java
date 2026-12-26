package br.scontrol.actions.cadastro.professorturma;

import br.scontrol.actions.cadastro.Vinculo;
import br.scontrol.controller.Action;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dao.ProfessorTurmaDAO;
import br.scontrol.model.dto.ProfessorTurmaDTO;
import br.scontrol.view.cadastro.professorturma.ProfessorTurmaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private ProfessorTurmaHelper professorTurmaHelper = new ProfessorTurmaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        Vinculo.usuario(request, "professor", 2);
        ProfessorTurmaDTO vinculo = professorTurmaHelper.getProfessorTurmaDTO();
        vinculo.setCodigoProfessorTurma(-1);
        vinculo.getUsuarioDTO().setCodigoUsuario(Integer.parseInt(request.getParameter("professor")));
        int turma = Integer.parseInt(request.getParameter("turma"));
        vinculo.getTurmaDTO().setCodigoTurma(turma);
        ProfessorTurmaDAO dao = new ProfessorTurmaDAO();
        try {
            dao.transacao(() -> {
                if (!new TurmaDAO().disponivel(turma))
                    getErrors().add("Selecione uma turma ativa.");
                else if (dao.verificar(vinculo) != null)
                    getErrors().add("Turma já vinculada a este professor.");
                else
                    dao.inserir(vinculo);
            });
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao vincular o professor à turma.", ex);
        }
        if (getErrorsSize() > 0) {
            request.setAttribute("action", this);
            return "HTML/menuProfessorTurma/formulario.jsp";
        }
        return "Controller.fwk?_action=cadastro.usuario.ListarProfessor";
    }

    public ProfessorTurmaHelper getProfessorTurmaHelper() {
        return professorTurmaHelper;
    }
}
