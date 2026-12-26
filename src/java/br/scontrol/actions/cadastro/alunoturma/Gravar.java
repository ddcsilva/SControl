package br.scontrol.actions.cadastro.alunoturma;

import br.scontrol.actions.cadastro.Vinculo;
import br.scontrol.controller.Action;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dao.AlunoTurmaDAO;
import br.scontrol.model.dto.AlunoTurmaDTO;
import br.scontrol.view.cadastro.alunoturma.AlunoTurmaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private AlunoTurmaHelper alunoTurmaHelper = new AlunoTurmaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        Vinculo.usuario(request, "aluno", 3);
        AlunoTurmaDTO vinculo = alunoTurmaHelper.getAlunoTurmaDTO();
        vinculo.setCodigoAlunoTurma(-1);
        vinculo.getUsuarioDTO().setCodigoUsuario(Integer.parseInt(request.getParameter("aluno")));
        int turma = Integer.parseInt(request.getParameter("turma"));
        vinculo.getTurmaDTO().setCodigoTurma(turma);
        AlunoTurmaDAO dao = new AlunoTurmaDAO();
        try {
            dao.transacao(() -> {
                if (!new TurmaDAO().disponivel(turma))
                    getErrors().add("Selecione uma turma ativa.");
                else if (dao.verificar(vinculo) != null)
                    getErrors().add("Turma já vinculada a este aluno.");
                else
                    dao.inserir(vinculo);
            });
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao vincular o aluno à turma.", ex);
        }
        if (getErrorsSize() > 0) {
            request.setAttribute("action", this);
            return "HTML/menuAlunoTurma/formulario.jsp";
        }
        return "Controller.fwk?_action=cadastro.usuario.ListarAluno";
    }

    public AlunoTurmaHelper getAlunoTurmaHelper() {
        return alunoTurmaHelper;
    }
}
