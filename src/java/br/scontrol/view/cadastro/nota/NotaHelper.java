package br.scontrol.view.cadastro.nota;

import br.scontrol.controller.HTML;
import br.scontrol.controller.Option;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dao.CursoDisciplinaDAO;
import br.scontrol.model.dao.DisciplinaDAO;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.CursoDTO;
import br.scontrol.model.dto.CursoDisciplinaDTO;
import br.scontrol.model.dto.DisciplinaDTO;
import br.scontrol.model.dto.NotaDTO;
import br.scontrol.model.dto.TurmaDTO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class NotaHelper {

    private NotaDTO notaDTO;
    private UsuarioDTO usuarioDTO;
    private CursoDisciplinaDTO cursoDisciplinaDTO;

    public Collection getOpcoesCurso() throws SQLException {
        CursoDAO cursoDAO = new CursoDAO();
        Iterator lista = cursoDAO.listar("").iterator();
        List opcoes = new ArrayList();
        CursoDTO cursoDTO = null;
        while (lista.hasNext()) {
            cursoDTO = (CursoDTO) lista.next();
            opcoes.add(new Option(cursoDTO.getCodigoCurso(), cursoDTO.getCurso()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getNotaDTO().getCursoDTO().getCodigoCurso()));
    }

    //Lista Cursos no Notas/formularioLancarNotas.jsp
     public Collection getOpcoesListarCurso() throws SQLException {
        CursoDAO cursoDAO = new CursoDAO();
        Iterator lista = cursoDAO.listarCursos("").iterator();
        List opcoes = new ArrayList();
        CursoDTO cursoDTO = null;
        while (lista.hasNext()) {
            cursoDTO = (CursoDTO) lista.next();
            opcoes.add(new Option(cursoDTO.getCodigoCurso(), cursoDTO.getCurso()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getNotaDTO().getCursoDTO().getCodigoCurso()));
    }

    public Collection getOpcoesUsuario() throws SQLException {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Iterator lista = usuarioDAO.listar("").iterator();
        List opcoes = new ArrayList();
        UsuarioDTO usuarioDTO = null;
        while (lista.hasNext()) {
            usuarioDTO = (UsuarioDTO) lista.next();
            opcoes.add(new Option(usuarioDTO.getCodigoUsuario(), usuarioDTO.getNome()));
        }

        return HTML.selectOption(opcoes, String.valueOf(getNotaDTO().getUsuarioDTO().getCodigoUsuario()));
    }

    public Collection getOpcoesDisciplinas() throws SQLException {
        DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
        Iterator lista = disciplinaDAO.listar("").iterator();
        List opcoes = new ArrayList();
        DisciplinaDTO disciplinaDTO = null;
        while (lista.hasNext()) {
            disciplinaDTO = (DisciplinaDTO) lista.next();
            opcoes.add(new Option(disciplinaDTO.getCodigoDisciplina(), disciplinaDTO.getDisciplina()));
        }
        return HTML.selectOption(opcoes, String.valueOf(getNotaDTO().getDisciplinaDTO().getCodigoDisciplina()));
    }

    public Collection getOpcoesListarDisciplinas() throws SQLException {
        DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
        Iterator lista = disciplinaDAO.listarDisciplinas("").iterator();
        List opcoes = new ArrayList();
        DisciplinaDTO disciplinaDTO = null;
        while (lista.hasNext()) {
            disciplinaDTO = (DisciplinaDTO) lista.next();
            opcoes.add(new Option(disciplinaDTO.getCodigoDisciplina(), disciplinaDTO.getDisciplina()));
        }
        return HTML.selectOption(opcoes, String.valueOf(getNotaDTO().getDisciplinaDTO().getCodigoDisciplina()));
    }

    public Collection getOpcoesTurmas() throws SQLException {
        TurmaDAO turmaDAO = new TurmaDAO();
        Iterator lista = turmaDAO.listar("").iterator();
        List opcoes = new ArrayList();
        TurmaDTO turmaDTO = null;
        while (lista.hasNext()) {
            turmaDTO = (TurmaDTO) lista.next();
            opcoes.add(new Option(turmaDTO.getCodigoTurma(), turmaDTO.getTurma()));
        }
        return HTML.selectOption(opcoes, String.valueOf(getNotaDTO().getTurmaDTO().getCodigoTurma()));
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
        return HTML.selectOption(opcoes, String.valueOf(getNotaDTO().getTurmaDTO().getCodigoTurma()));
    }

    public Collection getOpcoesDisciplinasCurso() throws SQLException {
        DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
        Iterator lista = disciplinaDAO.listarDisciplinasCurso("").iterator();
        List opcoes = new ArrayList();
        DisciplinaDTO disciplinaDTO = null;
        while (lista.hasNext()) {
            disciplinaDTO = (DisciplinaDTO) lista.next();
            opcoes.add(new Option(disciplinaDTO.getCodigoDisciplina(), disciplinaDTO.getDisciplina()));
        }
        return HTML.selectOption(opcoes, String.valueOf(getNotaDTO().getDisciplinaDTO()));
    }

    public NotaDTO getNotaDTO() {
        if (notaDTO == null) {
            notaDTO = new NotaDTO();
        }
        return notaDTO;
    }

    public void setNotaDTO(NotaDTO notaDTO) {
        this.notaDTO = notaDTO;
    }

    public UsuarioDTO getUsuarioDTO() {
        return usuarioDTO;
    }

    public void setUsuarioDTO(UsuarioDTO usuarioDTO) {
        this.usuarioDTO = usuarioDTO;
    }

    /**
     * @return the cursoDisciplinaDTO
     */
    public CursoDisciplinaDTO getCursoDisciplinaDTO() {
        return cursoDisciplinaDTO;
    }

    /**
     * @param cursoDisciplinaDTO the cursoDisciplinaDTO to set
     */
    public void setCursoDisciplinaDTO(CursoDisciplinaDTO cursoDisciplinaDTO) {
        this.cursoDisciplinaDTO = cursoDisciplinaDTO;
    }
}
