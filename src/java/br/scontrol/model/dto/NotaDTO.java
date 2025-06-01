package br.scontrol.model.dto;

public class NotaDTO {

    private int codigoNota;
    private CursoDTO cursoDTO;
    private UsuarioDTO usuarioDTO;
    private DisciplinaDTO disciplinaDTO;
    private CursoDisciplinaDTO cursoDisciplinaDTO;
    private TurmaDTO turmaDTO;
    private String nota;

    public int getCodigoNota() {
        return codigoNota;
    }

    public void setCodigoNota(int codigoNota) {
        this.codigoNota = codigoNota;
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

    public DisciplinaDTO getDisciplinaDTO() {
        if (disciplinaDTO == null) {
            disciplinaDTO = new DisciplinaDTO();
        }
        return disciplinaDTO;
    }

    public void setDisciplinaDTO(DisciplinaDTO disciplinaDTO) {
        this.disciplinaDTO = disciplinaDTO;
    }

    public String getNota() {
        return nota;
    }

    public void setNota(String nota) {
        this.nota = nota;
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

    public UsuarioDTO getUsuarioDTO() {
        if (usuarioDTO == null) {
            usuarioDTO = new UsuarioDTO();
        }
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
