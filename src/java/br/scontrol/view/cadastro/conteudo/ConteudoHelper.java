package br.scontrol.view.cadastro.conteudo;

import br.scontrol.controller.HTML;
import br.scontrol.controller.Option;
import br.scontrol.model.dao.ChaveDAO;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.ChaveDTO;
import br.scontrol.model.dto.ConteudoDTO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class ConteudoHelper {

    private ConteudoDTO conteudoDTO;

//        public Collection getOpcoesChave() throws SQLException {
//        ChaveDAO chaveDAO = new ChaveDAO();
//        Iterator lista = chaveDAO.listar("").iterator();
//        List opcoes = new ArrayList();
//        ChaveDTO chaveDTO = null;
//        while (lista.hasNext()) {
//            chaveDTO = (ChaveDTO) lista.next();
//            opcoes.add(new Option(chaveDTO.getCodigoChave(), chaveDTO.getCodigoChave()));
//        }
//
//        return HTML.selectOption(opcoes, String.valueOf(getConteudoDTO().getUsuarioDTO().getCodigoUsuario()));
//    }

    public Collection getOpcoesUsuario() throws SQLException {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Iterator lista = usuarioDAO.listar("").iterator();
        List opcoes = new ArrayList();
        UsuarioDTO usuarioDTO = null;
        while (lista.hasNext()) {
            usuarioDTO = (UsuarioDTO) lista.next();
            opcoes.add(new Option(usuarioDTO.getCodigoUsuario(), usuarioDTO.getNome()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getConteudoDTO().getUsuarioDTO().getCodigoUsuario()));
    }

    public ConteudoDTO getConteudoDTO() {
        if (conteudoDTO == null) {
            conteudoDTO = new ConteudoDTO();
        }
        return conteudoDTO;
    }

    public void setConteudoDTO(ConteudoDTO conteudoDTO) {
        this.conteudoDTO = conteudoDTO;
    }
}
