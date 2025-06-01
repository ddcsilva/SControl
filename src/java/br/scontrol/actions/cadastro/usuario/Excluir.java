package br.scontrol.actions.cadastro.usuario;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    UsuarioDTO usuarioDTO = new UsuarioDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.usuario.Listar");

       // int codigoUsuario = Integer.parseInt(request.getParameter("codigoUsuario"));
       // usuarioDTO.setCodigoUsuario(codigoUsuario);
        usuarioDTO = (UsuarioDTO) request.getSession().getAttribute("usuarioDTO");

        excluirUsuario();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void excluirUsuario() {

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        try {
            usuarioDTO = usuarioDAO.excluir(usuarioDTO);
        } catch (SQLException ex) {
            getErrors().add("Chave estrangeira");
        }
    }
}

