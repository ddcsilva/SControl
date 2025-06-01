package br.scontrol.view.cadastro.presenca;

import br.scontrol.controller.HTML;
import br.scontrol.controller.Option;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.PresencaDTO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class PresencaHelper {

    private PresencaDTO presencaDTO;

    public Collection getOpcoesUsuario() throws SQLException {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Iterator lista = usuarioDAO.listar("").iterator();
        List opcoes = new ArrayList();
        UsuarioDTO usuarioDTO = null;
        while (lista.hasNext()) {
            usuarioDTO = (UsuarioDTO) lista.next();
            opcoes.add(new Option(usuarioDTO.getCodigoUsuario(), usuarioDTO.getNome()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getPresencaDTO().getUsuarioDTO().getCodigoUsuario()));
    }

    public PresencaDTO getPresencaDTO() {
        if (presencaDTO == null) {
            presencaDTO = new PresencaDTO();
        }
        return presencaDTO;
    }

    public void setPresencaDTO(PresencaDTO presencaDTO) {
        this.presencaDTO = presencaDTO;
    }
}
