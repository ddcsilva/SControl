package br.scontrol.actions.cadastro.turma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.TurmaDAO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AtivarDesativar extends Action {
    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        int codigo = Integer.parseInt(request.getParameter("codigoTurma"));
        int ativo = Integer.parseInt(request.getParameter("novoEstado"));
        if (ativo != 0 && ativo != 1) throw new IllegalArgumentException("Estado inválido.");
        try {
            new TurmaDAO().atualizar(codigo, ativo);
        } catch (SQLException ex) {
            throw new IllegalStateException("Não foi possível atualizar o cadastro.", ex);
        }
        return "Controller.fwk?_action=cadastro.turma.Listar";
    }
}
