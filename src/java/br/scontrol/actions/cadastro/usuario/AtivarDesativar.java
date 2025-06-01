package br.scontrol.actions.cadastro.usuario;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.*;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AtivarDesativar extends Action {

    private UsuarioDTO usuarioDTO = null;
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private int strAtivo;
    private boolean strAtivo2;
    private String strMensagem;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.usuario.Listar");

        usuarioDTO = (UsuarioDTO) request.getSession().getAttribute("usuarioDTO");

        if (usuarioDTO.isAtivo()) {
            strAtivo = 0;
            strAtivo2 = true;
        } else {
            strAtivo = 1;
            strAtivo2 = false;
        }

        try {
            usuarioDAO.atualizar(usuarioDTO.getCodigoUsuario(), strAtivo);
            usuarioDTO.setAtivo(strAtivo2);

        } catch (SQLException ex) {
            Logger.getLogger(AtivarDesativar.class.getName()).log(Level.SEVERE, null, ex);
        }

        this.getErrors().add(strMensagem);
        //request.setAttribute("action", this);

        return getNextPage();
    }
}
