package br.scontrol.view.cadastro.chave;

import br.scontrol.controller.HTML;
import br.scontrol.controller.Option;
import br.scontrol.model.dao.ChaveDAO;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dao.DisciplinaDAO;
import br.scontrol.model.dao.ModuloDAO;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dto.ChaveDTO;
import br.scontrol.model.dto.CursoDTO;
import br.scontrol.model.dto.DisciplinaDTO;
import br.scontrol.model.dto.ModuloDTO;
import br.scontrol.model.dto.TurmaDTO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class ChaveHelper {

    private ChaveDTO chaveDTO;
    private UsuarioDTO usuarioDTO;

    public void setUsuarioDTO(UsuarioDTO usuarioDTO) {
        this.usuarioDTO = usuarioDTO;
    }

    public Collection getOpcoesTurma() throws SQLException {
        TurmaDAO turmaDAO = new TurmaDAO();
        Iterator lista = turmaDAO.listar("").iterator();
        List opcoes = new ArrayList();
        TurmaDTO turmaDTO = null;
        while (lista.hasNext()) {
            turmaDTO = (TurmaDTO) lista.next();
            opcoes.add(new Option(turmaDTO.getCodigoTurma(), turmaDTO.getTurma()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getChaveDTO().getTurmaDTO().getCodigoTurma()));
    }

    public Collection getOpcoesListarTurma() throws SQLException {
        TurmaDAO turmaDAO = new TurmaDAO();
        Iterator lista = turmaDAO.listarTurmaProfessor(String.valueOf(usuarioDTO.getCodigoUsuario())).iterator();
        List opcoes = new ArrayList();
        TurmaDTO turmaDTO = null;
        while (lista.hasNext()) {
            turmaDTO = (TurmaDTO) lista.next();
            opcoes.add(new Option(turmaDTO.getCodigoTurma(), turmaDTO.getTurma()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getChaveDTO().getTurmaDTO().getCodigoTurma()));
    }

    public Collection getOpcoesModulo() throws SQLException {
        ModuloDAO moduloDAO = new ModuloDAO();
        Iterator lista = moduloDAO.listar("").iterator();
        List opcoes = new ArrayList();
        ModuloDTO moduloDTO = null;
        while (lista.hasNext()) {
            moduloDTO = (ModuloDTO) lista.next();
            opcoes.add(new Option(moduloDTO.getCodigoModulo(), moduloDTO.getModulo()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getChaveDTO().getTurmaDTO().getCodigoTurma()));
    }


     public Collection getOpcoesListarModulo() throws SQLException {
        ModuloDAO moduloDAO = new ModuloDAO();
        Iterator lista = moduloDAO.listarModulos("").iterator();
        List opcoes = new ArrayList();
        ModuloDTO moduloDTO = null;
        while (lista.hasNext()) {
            moduloDTO = (ModuloDTO) lista.next();
            opcoes.add(new Option(moduloDTO.getCodigoModulo(), moduloDTO.getModulo()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getChaveDTO().getTurmaDTO().getCodigoTurma()));
    }


    public Collection getOpcoesDisciplina() throws SQLException {
        DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
        Iterator lista = disciplinaDAO.listar("").iterator();
        List opcoes = new ArrayList();
        DisciplinaDTO disciplinaDTO = null;
        while (lista.hasNext()) {
            disciplinaDTO = (DisciplinaDTO) lista.next();
            opcoes.add(new Option(disciplinaDTO.getCodigoDisciplina(), disciplinaDTO.getDisciplina()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getChaveDTO().getTurmaDTO().getCodigoTurma()));
    }

    public Collection getOpcoesListarDisciplina() throws SQLException {
        DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
        Iterator lista = disciplinaDAO.listarDisciplinas("").iterator();
        List opcoes = new ArrayList();
        DisciplinaDTO disciplinaDTO = null;
        while (lista.hasNext()) {
            disciplinaDTO = (DisciplinaDTO) lista.next();
            opcoes.add(new Option(disciplinaDTO.getCodigoDisciplina(), disciplinaDTO.getDisciplina()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getChaveDTO().getTurmaDTO().getCodigoTurma()));
    }

        public Collection getOpcoesListarCurso() throws SQLException {
        CursoDAO cursoDAO = new CursoDAO();
        Iterator lista = cursoDAO.listarCursos("").iterator();
        List opcoes = new ArrayList();
        CursoDTO cursoDTO = null;
        while (lista.hasNext()) {
            cursoDTO = (CursoDTO) lista.next();
            opcoes.add(new Option(cursoDTO.getCodigoCurso(), cursoDTO.getCurso()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getChaveDTO().getCursoDTO().getCodigoCurso()));
    }

    public Collection getOpcoesTurmasProfessor() throws SQLException {
        TurmaDAO turmaDAO = new TurmaDAO();
        Iterator lista = turmaDAO.listarTurmaProfessor(String.valueOf(usuarioDTO.getCodigoUsuario())).iterator();
        List opcoes = new ArrayList();
        TurmaDTO turmaDTO = null;
        while (lista.hasNext()) {
            turmaDTO = (TurmaDTO) lista.next();
            opcoes.add(new Option(turmaDTO.getCodigoTurma(), turmaDTO.getTurma()));
        }
        return HTML.selectOption(opcoes, String.valueOf(getChaveDTO().getTurmaDTO().getCodigoTurma()));
    }

    public ChaveDTO getChaveDTO() {
        if (chaveDTO == null) {
            chaveDTO = new ChaveDTO();
        }
        return chaveDTO;
    }

    public void setChaveDTO(ChaveDTO chaveDTO) {
        this.chaveDTO = chaveDTO;
    }
}
