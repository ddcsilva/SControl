package br.scontrol.view.cadastro.modulo;

import br.scontrol.model.dto.ModuloDTO;

public class ModuloHelper {

    private ModuloDTO moduloDTO;
    private int codigoModificacao = 0;

    public ModuloDTO getModuloDTO() {
        if (moduloDTO == null) {
            moduloDTO = new ModuloDTO();
        }
        return moduloDTO;
    }

    public void setModuloDTO(ModuloDTO moduloDTO) {
        this.moduloDTO = moduloDTO;
    }

    public int getCodigoModificacao() {
        return codigoModificacao;
    }

    public void setCodigoModificacao(int codigoModificacao) {
        this.codigoModificacao = codigoModificacao;
    }
}
