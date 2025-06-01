package br.scontrol.view.cadastro.turma;

import br.scontrol.model.dto.TurmaDTO;

public class TurmaHelper {

    private TurmaDTO turmaDTO;
    private int codigoModificacao = 0;

    public TurmaDTO getTurmaDTO() {
        if (turmaDTO == null) {
            turmaDTO = new TurmaDTO();
        }
        return turmaDTO;
    }

    public void setTurmaDTO(TurmaDTO turmaDTO) {
        this.turmaDTO = turmaDTO;
    }

    public int getCodigoModificacao() {
        return codigoModificacao;
    }

    public void setCodigoModificacao(int codigoModificacao) {
        this.codigoModificacao = codigoModificacao;
    }
}
