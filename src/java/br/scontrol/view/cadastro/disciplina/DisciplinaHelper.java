package br.scontrol.view.cadastro.disciplina;

import br.scontrol.model.dto.DisciplinaDTO;

public class DisciplinaHelper {

    private DisciplinaDTO disciplinaDTO;
    private int codigoModificacao = 0;

    public DisciplinaDTO getDisciplinaDTO() {
        if (disciplinaDTO == null) {
            disciplinaDTO = new DisciplinaDTO();
        }
        return disciplinaDTO;
    }

    public void setDisciplinaDTO(DisciplinaDTO disciplinaDTO) {
        this.disciplinaDTO = disciplinaDTO;
    }

    public int getCodigoModificacao() {
        return codigoModificacao;
    }

    public void setCodigoModificacao(int codigoModificacao) {
        this.codigoModificacao = codigoModificacao;
    }
}
