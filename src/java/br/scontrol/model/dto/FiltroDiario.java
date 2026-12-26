package br.scontrol.model.dto;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/** O diário e o relatório usam o mesmo período, com limites inclusivos. */
public final class FiltroDiario {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);
    private final int turma, modulo, disciplina;
    private final Date inicio, fim;

    public FiltroDiario(int turma, int modulo, int disciplina, String inicial, String termino) {
        if (turma <= 0) throw new IllegalArgumentException("Selecione a turma.");
        this.turma = turma;
        this.modulo = modulo;
        this.disciplina = disciplina;
        inicio = data(inicial);
        fim = data(termino);
        if (inicio != null && fim != null && inicio.after(fim))
            throw new IllegalArgumentException("A data inicial deve ser anterior ou igual à data final.");
    }

    private static Date data(String texto) {
        if (texto == null || texto.trim().isEmpty()) return null;
        try {
            LocalDate dia = LocalDate.parse(texto.trim(), FORMATO);
            if (dia.getYear() >= 1000 && dia.getYear() <= 9999) return Date.valueOf(dia);
        } catch (DateTimeParseException ex) {
            // A mesma mensagem vale para formato incorreto e dia inexistente.
        }
        throw new IllegalArgumentException("Data inválida. Use o formato dd/mm/aaaa.");
    }

    public int getTurma() { return turma; }
    public int getModulo() { return modulo; }
    public int getDisciplina() { return disciplina; }
    public Date getInicio() { return inicio; }
    public Date getFim() { return fim; }
    public String getInicial() { return inicio == null ? "" : FORMATO.format(inicio.toLocalDate()); }
    public String getTermino() { return fim == null ? "" : FORMATO.format(fim.toLocalDate()); }
}
