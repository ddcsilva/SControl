package br.scontrol.model.dto;

import java.sql.Timestamp;

public class ChaveDTO {

    private int codigoChave;
    private DisciplinaDTO disciplinaDTO;
    private ModuloDTO moduloDTO;
    private TurmaDTO turmaDTO;
    private CursoDTO cursoDTO;
    private Timestamp data;
    private boolean conteudo, frequencia;

    public boolean isConteudo() { return conteudo; }
    public void setConteudo(boolean valor) { conteudo = valor; }
    public boolean isFrequencia() { return frequencia; }
    public void setFrequencia(boolean valor) { frequencia = valor; }

    public int getCodigoChave() {
        return codigoChave;
    }

    public void setCodigoChave(int codigoChave) {
        this.codigoChave = codigoChave;
    }

    public Timestamp getData() {
        return data;
    }

    public void setData(Timestamp data) {
        this.data = data;
    }

    public DisciplinaDTO getDisciplinaDTO() {
        if (disciplinaDTO == null) {
            disciplinaDTO = new DisciplinaDTO();
        }
        return disciplinaDTO;
    }

    public void setDisciplinaDTO(DisciplinaDTO disciplinaDTO) {
        this.disciplinaDTO = disciplinaDTO;
    }

    public ModuloDTO getModuloDTO() {
        if (moduloDTO == null) {
            moduloDTO = new ModuloDTO();
        }
        return moduloDTO;
    }

    public void setModuloDTO(ModuloDTO moduloDTO) {
        this.moduloDTO = moduloDTO;
    }

    public TurmaDTO getTurmaDTO() {
        if (turmaDTO == null) {
            turmaDTO = new TurmaDTO();
        }
        return turmaDTO;
    }

    public void setTurmaDTO(TurmaDTO turmaDTO) {
        this.turmaDTO = turmaDTO;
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
}
