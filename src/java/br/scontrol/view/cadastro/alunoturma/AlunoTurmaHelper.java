package br.scontrol.view.cadastro.alunoturma;

import br.scontrol.controller.HTML;
import br.scontrol.controller.Option;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.AlunoTurmaDTO;
import br.scontrol.model.dto.TurmaDTO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class AlunoTurmaHelper {

    private AlunoTurmaDTO alunoTurmaDTO;

    public Collection getOpcoesAluno() throws SQLException {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Iterator lista = usuarioDAO.listarAlunos("").iterator();
        List opcoes = new ArrayList();
        UsuarioDTO usuarioDTO = null;
        while (lista.hasNext()) {
            usuarioDTO = (UsuarioDTO) lista.next();
            opcoes.add(new Option(usuarioDTO.getCodigoUsuario(), usuarioDTO.getNome()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getAlunoTurmaDTO().getUsuarioDTO().getCodigoUsuario()));
    }

    public Collection getOpcoesTurma() throws SQLException {
        TurmaDAO turmaDAO = new TurmaDAO();
        Iterator lista = turmaDAO.listarTurmas("").iterator();
        List opcoes = new ArrayList();
        TurmaDTO turmaDTO = null;
        while (lista.hasNext()) {
            turmaDTO = (TurmaDTO) lista.next();
            opcoes.add(new Option(turmaDTO.getCodigoTurma(), turmaDTO.getTurma()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getAlunoTurmaDTO().getUsuarioDTO().getCodigoUsuario()));
    }

    public AlunoTurmaDTO getAlunoTurmaDTO() {
        if (alunoTurmaDTO == null) {
            alunoTurmaDTO = new AlunoTurmaDTO();
        }
        return alunoTurmaDTO;
    }

    public void setAlunoTurmaDTO(AlunoTurmaDTO alunoTurmaDTO) {
        this.alunoTurmaDTO = alunoTurmaDTO;
    }
}
