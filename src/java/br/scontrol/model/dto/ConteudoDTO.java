package br.scontrol.model.dto;

public class ConteudoDTO {

    private int codigoConteudo;
    private ChaveDTO chaveDTO;
    private UsuarioDTO usuarioDTO;
    private String conteudo;
    private String observacao;

    public ChaveDTO getChaveDTO() {
        if (chaveDTO == null) {
            chaveDTO = new ChaveDTO();
        }
        return chaveDTO;
    }

    public void setChaveDTO(ChaveDTO chaveDTO) {
        this.chaveDTO = chaveDTO;
    }

    public int getCodigoConteudo() {
        return codigoConteudo;
    }

    public void setCodigoConteudo(int codigoConteudo) {
        this.codigoConteudo = codigoConteudo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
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
