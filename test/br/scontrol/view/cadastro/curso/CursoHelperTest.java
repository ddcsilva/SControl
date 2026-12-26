package br.scontrol.view.cadastro.curso;

import br.scontrol.controller.Option;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;

public class CursoHelperTest {
    private final CursoHelper helper = new CursoHelper();

    private List<String> selecionados(Collection opcoes) {
        List<String> valores = new ArrayList<String>();
        for (Object item : opcoes) {
            Option opcao = (Option) item;
            if (opcao.isSelected()) valores.add(opcao.getValue());
        }
        return valores;
    }

    @Test
    public void novoCursoSemSelecaoImplicita() {
        assertTrue(selecionados(helper.getOpcoesModalidade()).isEmpty());
        assertTrue(selecionados(helper.getOpcoesDuracao()).isEmpty());
        helper.getCursoDTO().setModalidadeCurso("");
        assertEquals(4, helper.getOpcoesModalidade().size());
    }

    @Test
    public void mantemCursoTecnicoSemDuplicarOpcoes() {
        helper.getCursoDTO().setModalidadeCurso("Técnico");
        helper.getCursoDTO().setDuracaoCurso("3 Semestres");
        assertArrayEquals(new String[]{"Técnico"}, selecionados(helper.getOpcoesModalidade()).toArray());
        assertArrayEquals(new String[]{"3 Semestres"}, selecionados(helper.getOpcoesDuracao()).toArray());
    }

    @Test
    public void preservaValoresAntigosApenasNoCursoEditado() {
        helper.getCursoDTO().setModalidadeCurso("Superior");
        helper.getCursoDTO().setDuracaoCurso("4 anos");
        assertArrayEquals(new String[]{"Superior"}, selecionados(helper.getOpcoesModalidade()).toArray());
        assertArrayEquals(new String[]{"4 anos"}, selecionados(helper.getOpcoesDuracao()).toArray());
        assertEquals(8, helper.getOpcoesDuracao().size());
        assertEquals(7, new CursoHelper().getOpcoesDuracao().size());
    }
}
