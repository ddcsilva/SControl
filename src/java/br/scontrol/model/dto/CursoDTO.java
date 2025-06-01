package br.scontrol.model.dto;

public class CursoDTO {

    private int codigoCurso;
    private String curso;
    private String duracaoCurso;
    private String modalidadeCurso;
    private boolean ativo;
    private int codigoModificacao;

    public int getCodigoCurso() {
        return codigoCurso;
    }

    public void setCodigoCurso(int codigoCurso) {
        this.codigoCurso = codigoCurso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getDuracaoCurso() {
        return duracaoCurso;
    }

    public void setDuracaoCurso(String duracaoCurso) {
        this.duracaoCurso = duracaoCurso;
    }

    public String getModalidadeCurso() {
        return modalidadeCurso;
    }

    public void setModalidadeCurso(String modalidadeCurso) {
        this.modalidadeCurso = modalidadeCurso;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public int getCodigoModificacao() {
        return codigoModificacao;
    }

    public void setCodigoModificacao(int codigoModificacao) {
        this.codigoModificacao = codigoModificacao;
    }
}
