package br.scontrol.view.cadastro.cursodisciplina;

import br.scontrol.controller.HTML;
import br.scontrol.controller.Option;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dao.DisciplinaDAO;
import br.scontrol.model.dto.TurmaDTO;
import br.scontrol.model.dto.CursoDTO;
import br.scontrol.model.dto.CursoDisciplinaDTO;
import br.scontrol.model.dto.DisciplinaDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class CursoDisciplinaHelper {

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

        return HTML.selectOption(opcoes, String.valueOf(getCursoDisciplinaDTO().getCursoDTO().getCodigoCurso()));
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

        return HTML.selectOption(opcoes, String.valueOf(getCursoDisciplinaDTO().getCursoDTO().getCodigoCurso()));
    }

    public CursoDisciplinaDTO getCursoDisciplinaDTO() {
        if (cursoDisciplinaDTO == null) {
            cursoDisciplinaDTO = new CursoDisciplinaDTO();
        }
        return cursoDisciplinaDTO;
    }

    public void setCursoDisciplinaDTO(CursoDisciplinaDTO cursoDisciplinaDTO) {
        this.cursoDisciplinaDTO = cursoDisciplinaDTO;
    }
}
