package br.scontrol.model.dto;

import java.sql.Date;
import org.junit.Test;
import static org.junit.Assert.*;

public class FiltroDiarioTest {
    @Test
    public void periodoLivreMantemTurmaSemRestringirDisciplina() {
        FiltroDiario filtro = new FiltroDiario(1, 0, 0, null, "  ");
        assertEquals(1, filtro.getTurma());
        assertEquals(0, filtro.getModulo());
        assertEquals(0, filtro.getDisciplina());
        assertNull(filtro.getInicio());
        assertNull(filtro.getFim());
        assertEquals("", filtro.getInicial());
        assertEquals("", filtro.getTermino());
    }

    @Test
    public void rejeitaTurmaAusenteOuNegativa() {
        for (int turma : new int[]{0, -1}) {
            IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                    () -> new FiltroDiario(turma, 0, 0, "", ""));
            assertEquals("Selecione a turma.", erro.getMessage());
        }
    }

    @Test
    public void permiteLimitesIsolados() {
        FiltroDiario desde = new FiltroDiario(3, 2, 7, " 08/03/2010 ", "");
        assertEquals(2, desde.getModulo());
        assertEquals(7, desde.getDisciplina());
        assertEquals(Date.valueOf("2010-03-08"), desde.getInicio());
        assertEquals("08/03/2010", desde.getInicial());
        assertNull(desde.getFim());
        FiltroDiario ate = new FiltroDiario(3, 2, 7, "", "15/03/2010");
        assertNull(ate.getInicio());
        assertEquals(Date.valueOf("2010-03-15"), ate.getFim());
    }

    @Test
    public void aceitaDiaUnicoEmAnoBissexto() {
        FiltroDiario dia = new FiltroDiario(1, 1, 1, "29/02/2000", "29/02/2000");
        assertEquals(Date.valueOf("2000-02-29"), dia.getInicio());
        assertEquals(dia.getInicio(), dia.getFim());
        assertEquals("29/02/2000", dia.getTermino());
    }

    @Test
    public void validaViradaDeAno() {
        FiltroDiario periodo = new FiltroDiario(1, 1, 1, "31/12/2010", "01/01/2011");
        assertTrue(periodo.getInicio().before(periodo.getFim()));
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> new FiltroDiario(1, 1, 1, "01/01/2011", "31/12/2010"));
        assertTrue(erro.getMessage().contains("anterior ou igual"));
    }

    @Test
    public void aceitaExtremosDoCalendarioDoBanco() {
        FiltroDiario periodo = new FiltroDiario(1, 1, 1, "01/01/1000", "31/12/9999");
        assertEquals("01/01/1000", periodo.getInicial());
        assertEquals("31/12/9999", periodo.getTermino());
    }

    @Test
    public void rejeitaDatasInexistentesEFormatosIncompletosNosDoisCampos() {
        for (String data : new String[]{"29/02/1900", "29/02/2010", "31/04/2010", "00/03/2010",
                "01/13/2010", "31/12/0999", "01/01/10000", "8/3/2010", "2010-03-08", "08/03/10"}) {
            assertThrows(IllegalArgumentException.class, () -> new FiltroDiario(1, 1, 1, data, null));
            assertThrows(IllegalArgumentException.class, () -> new FiltroDiario(1, 1, 1, null, data));
        }
    }
}
