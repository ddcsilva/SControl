package br.scontrol.model.dto;

public class CursoDisciplinaDTO {

    private int codigoCursoDisciplina;
    private CursoDTO cursoDTO;
    private DisciplinaDTO disciplinaDTO;

    public int getCodigoCursoDisciplina() {
        return codigoCursoDisciplina;
    }

    public void setCodigoCursoDisciplina(int codigoCursoDisciplina) {
        this.codigoCursoDisciplina = codigoCursoDisciplina;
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
