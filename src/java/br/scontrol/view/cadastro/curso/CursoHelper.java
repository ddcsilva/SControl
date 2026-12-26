package br.scontrol.view.cadastro.curso;

import br.scontrol.controller.HTML;
import br.scontrol.controller.Option;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dto.CursoDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class CursoHelper {

    private CursoDTO cursoDTO;
    private int codigoModificacao = 0;

    public Collection getOpcoesModalidade() {
        String[] modalidades = {"Graduação", "Pós-Graduação", "Extensão", "Técnico"};
        return opcoes(modalidades, getCursoDTO().getModalidadeCurso());
    }

    public Collection getOpcoesDuracao() {
        String[] duracoes = {"2 Semestres", "3 Semestres", "4 Semestres", "5 Semestres",
                "6 Semestres", "8 Semestres", "10 Semestres"};
        return opcoes(duracoes, getCursoDTO().getDuracaoCurso());
    }

    // A edição da situação deve preservar também os valores de cursos antigos.
    private Collection opcoes(String[] valores, String atual) {
        if (atual != null && !atual.isEmpty() && !Arrays.asList(valores).contains(atual)) {
            valores = Arrays.copyOf(valores, valores.length + 1);
            valores[valores.length - 1] = atual;
        }
        return HTML.createListOptions(valores, valores, atual);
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
