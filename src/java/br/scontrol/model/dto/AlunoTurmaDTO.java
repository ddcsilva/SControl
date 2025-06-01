package br.scontrol.model.dto;

public class AlunoTurmaDTO {

    private int codigoAlunoTurma;
    private UsuarioDTO usuarioDTO;
    private TurmaDTO turmaDTO;

    public int getCodigoAlunoTurma() {
        return codigoAlunoTurma;
    }

    public void setCodigoAlunoTurma(int codigoAlunoTurma) {
        this.codigoAlunoTurma = codigoAlunoTurma;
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