package br.scontrol.view.cadastro.curso;

import br.scontrol.controller.HTML;
import br.scontrol.controller.Option;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dto.CursoDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class CursoHelper {

    private CursoDTO cursoDTO;
    private int codigoModificacao = 0;

    public Collection getOpcoesModalidade() {

        String[] labels = {"Graduação", "Pós-Graduação", "Extensão"};
        String[] values = {"Graduação", "Pós-Graduação", "Extensão"};

        return HTML.createListOptions(values, labels, String.valueOf(getCursoDTO().getModalidadeCurso()));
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

        return HTML.selectOption(opcoes, String.valueOf(getCursoDTO().getCodigoCurso()));
    }


    public CursoDTO getCursoDTO() {
        if (cursoDTO == null) {
            cursoDTO = new CursoDTO();
        }
        return cursoDTO;
    }

    public void setCursoDTO(CursoDTO cursoDTO) {
        this.cursoDTO = cursoDTO;
    }

     public int getCodigoModificacao() {
        return codigoModificacao;
    }

    public void setCodigoModificacao(int codigoModificacao) {
        this.codigoModificacao = codigoModificacao;
    }
}
