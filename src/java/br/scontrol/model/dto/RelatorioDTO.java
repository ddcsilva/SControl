package br.scontrol.model.dto;

import java.sql.Timestamp;

public class RelatorioDTO {
    private int totalAula;
    private int presenca;
    private int faltas;
    private float mediaFaltas;
    private UsuarioDTO usuario;
    private CursoDTO cursoDTO;
    private String disciplina;
    private String curso;
    private String turma;
     private String modulo;
    private ChaveDTO chave;
    private Timestamp data;

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public int getFaltas() {
        return faltas;
    }

    public void setFaltas(int faltas) {
        this.faltas = faltas;
    }

    public float getMediaFaltas() {
        return mediaFaltas;
    }

    public void setMediaFaltas(float mediaFaltas) {
        this.mediaFaltas = mediaFaltas;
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

    public String getTurma() {
        return turma;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public UsuarioDTO getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioDTO usuario) {
        this.usuario = usuario;
    }

     public ChaveDTO getChave() {
        return chave;
    }

    public void setChave(ChaveDTO chave) {
        this.chave = chave;
    }

     public Timestamp getData() {
        return data;
    }

     public void setData(Timestamp data) {
        this.data = data;
    }

    /**
     * @return the modulo
     */
    public String getModulo() {
        return modulo;
    }

    /**
     * @param modulo the modulo to set
     */
    public void setModulo(String modulo) {
        this.modulo = modulo;
    }

    /**
     * @return the cursoDTO
     */
    public CursoDTO getCursoDTO() {
        return cursoDTO;
    }

    /**
     * @param cursoDTO the cursoDTO to set
     */
    public void setCursoDTO(CursoDTO cursoDTO) {
        this.cursoDTO = cursoDTO;
    }

    /**
     * @return the curso
     */
    public String getCurso() {
        return curso;
    }

    /**
     * @param curso the curso to set
     */
    public void setCurso(String curso) {
        this.curso = curso;
    }

}