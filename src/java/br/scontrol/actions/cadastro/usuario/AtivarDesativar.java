package br.scontrol.actions.cadastro.usuario;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.UsuarioDAO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AtivarDesativar extends Action {
    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        int codigo = Integer.parseInt(request.getParameter("codigoUsuario"));
        int ativo = Integer.parseInt(request.getParameter("novoEstado"));
        if (ativo != 0 && ativo != 1) throw new IllegalArgumentException("Estado inválido.");
        try {
            new UsuarioDAO().atualizar(codigo, ativo);
        } catch (SQLException ex) {
            throw new IllegalStateException("Não foi possível atualizar o cadastro.", ex);
        }
        return "Controller.fwk?_action=cadastro.usuario.Listar";
    }
}
