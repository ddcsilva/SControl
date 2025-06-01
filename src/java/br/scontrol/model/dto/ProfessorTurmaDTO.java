package br.scontrol.model.dto;

public class ProfessorTurmaDTO {

    private int codigoProfessorTurma;
    private UsuarioDTO usuarioDTO;
    private TurmaDTO turmaDTO;

    public int getCodigoProfessorTurma() {
        return codigoProfessorTurma;
    }

    public void setCodigoProfessorTurma(int codigoProfessorTurma) {
        this.codigoProfessorTurma = codigoProfessorTurma;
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
}
