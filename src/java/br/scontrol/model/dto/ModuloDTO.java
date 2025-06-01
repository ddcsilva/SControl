package br.scontrol.model.dto;

public class ModuloDTO {

    private int codigoModulo;
    private String modulo;
    private boolean ativo;
    private int codigoModificacao;

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public int getCodigoModulo() {
        return codigoModulo;
    }

    public void setCodigoModulo(int codigoModulo) {
        this.codigoModulo = codigoModulo;
    }

    public String getModulo() {
        return modulo;
    }

    public void setModulo(String modulo) {
        this.modulo = modulo;
    }

    public int getCodigoModificacao() {
        return codigoModificacao;
    }

    public void setCodigoModificacao(int codigoModificacao) {
        this.codigoModificacao = codigoModificacao;
    }
}
