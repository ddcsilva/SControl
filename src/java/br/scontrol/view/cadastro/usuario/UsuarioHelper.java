package br.scontrol.view.cadastro.usuario;

import br.scontrol.controller.HTML;
import br.scontrol.controller.Option;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class UsuarioHelper {

    private UsuarioDTO usuarioDTO;
    private int codigoModificacao = 0;

    public Collection getOpcoesUsuario() throws SQLException {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Iterator lista = usuarioDAO.listar("").iterator();
        List opcoes = new ArrayList();
        usuarioDTO = null;
        while (lista.hasNext()) {
            usuarioDTO = (UsuarioDTO) lista.next();
            opcoes.add(new Option(usuarioDTO.getTipoUsuario(), usuarioDTO.getNome()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getUsuarioDTO().getTipoUsuario()));
    }
    
    public Collection getOpcoesUsuarioAluno(String turma) throws SQLException {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Iterator lista = usuarioDAO.listarAlunosTurma(turma).iterator();
        List opcoes = new ArrayList();
        usuarioDTO = null;
        while (lista.hasNext()) {
            usuarioDTO = (UsuarioDTO) lista.next();
            opcoes.add(usuarioDTO);
        }
        return  opcoes;
    }
    
    public UsuarioDTO getUsuarioDTO() {
        if (usuarioDTO == null) {
            usuarioDTO = new UsuarioDTO();
        }
        return usuarioDTO;
    }

    public void setUsuarioDTO(UsuarioDTO usuarioDTO) {
        this.usuarioDTO = usuarioDTO;
    }

    public int getCodigoModificacao() {
        return codigoModificacao;
    }

    public void setCodigoModificacao(int codigoModificacao) {
        this.codigoModificacao = codigoModificacao;
    }
    
}
