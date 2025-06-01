package br.scontrol.actions.cadastro.nota;

import br.scontrol.controller.Action;
import br.scontrol.model.dto.UsuarioDTO;
import br.scontrol.view.cadastro.nota.NotaHelper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListarNotas extends Action {

    private NotaHelper notaHelper = new NotaHelper();
    private UsuarioDTO usuarioDTO = new UsuarioDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        usuarioDTO = (UsuarioDTO) request.getSession().getAttribute("usuarioDTO");

        setNextPage("HTML/menuNota/formularioConsultarNotas.jsp");

        int codigoNota = -1;
        getNotaHelper().setUsuarioDTO(usuarioDTO);
        getNotaHelper().getNotaDTO().setCodigoNota(codigoNota);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public NotaHelper getNotaHelper() {
        return notaHelper;
    }
}


