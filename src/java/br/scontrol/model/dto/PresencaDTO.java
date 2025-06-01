package br.scontrol.model.dto;

public class PresencaDTO {

    private int codigoPresenca;
    private ChaveDTO chaveDTO;
    private UsuarioDTO usuarioDTO;
    private int totalAula;
    private int presenca;

    public ChaveDTO getChaveDTO() {
        if (chaveDTO == null) {
            chaveDTO = new ChaveDTO();
        }
        return chaveDTO;
    }

    public void setChaveDTO(ChaveDTO chaveDTO) {
        this.chaveDTO = chaveDTO;
    }

    public int getCodigoPresenca() {
        return codigoPresenca;
    }

    public void setCodigoPresenca(int codigoPresenca) {
        this.codigoPresenca = codigoPresenca;
    }

    public int getPresenca() {
        return presenca;
    }

    public void setPresenca(int presenca) {
        this.presenca = presenca;
    }

    public int getTotalAula() {
        return totalAula;
    }

    public void setTotalAula(int totalAula) {
        this.totalAula = totalAula;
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
