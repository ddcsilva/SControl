package br.scontrol.view.cadastro.professorturma;

import br.scontrol.controller.HTML;
import br.scontrol.controller.Option;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.ProfessorTurmaDTO;
import br.scontrol.model.dto.TurmaDTO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class ProfessorTurmaHelper {

    private ProfessorTurmaDTO professorTurmaDTO;

    public Collection getOpcoesProfessor() throws SQLException {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Iterator lista = usuarioDAO.listarProfessores("").iterator();
        List opcoes = new ArrayList();
        UsuarioDTO usuarioDTO = null;
        while (lista.hasNext()) {
            usuarioDTO = (UsuarioDTO) lista.next();
            opcoes.add(new Option(usuarioDTO.getCodigoUsuario(), usuarioDTO.getNome()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getProfessorTurmaDTO().getUsuarioDTO().getCodigoUsuario()));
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

        return HTML.selectOption(opcoes, String.valueOf(getProfessorTurmaDTO().getUsuarioDTO().getCodigoUsuario()));
    }

    public ProfessorTurmaDTO getProfessorTurmaDTO() {
        if (professorTurmaDTO == null) {
            professorTurmaDTO = new ProfessorTurmaDTO();
        }
        return professorTurmaDTO;
    }

    public void setProfessorTurmaDTO(ProfessorTurmaDTO professorTurmaDTO) {
        this.professorTurmaDTO = professorTurmaDTO;
    }
}
