package br.scontrol.actions.cadastro.presenca;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.PresencaDAO;
import br.scontrol.model.dto.PresencaDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.presenca.PresencaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private PresencaHelper presencaHelper = new PresencaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.presenca.Listar");

        formularioParaPresencaDTO(request);

        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("");
        } else {
            gravarPresenca();
        }

        return getNextPage();
    }

    private void gravarPresenca() {

        PresencaDAO PresencaDAO = new PresencaDAO();
        try {
            getPresencaHelper().setPresencaDTO(PresencaDAO.gravar(getPresencaHelper().getPresencaDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void formularioParaPresencaDTO(HttpServletRequest request) {
        PresencaDTO presencaDTO = getPresencaHelper().getPresencaDTO();

        presencaDTO.setCodigoPresenca(Integer.parseInt(request.getParameter("codigoPresenca")));
        presencaDTO.getChaveDTO().setCodigoChave(Integer.parseInt(request.getParameter("codigoChave")));
        presencaDTO.getUsuarioDTO().setCodigoUsuario(Integer.parseInt(request.getParameter("codigoUsuario")));
        presencaDTO.setTotalAula(Integer.parseInt(request.getParameter("total_aula")));
        presencaDTO.setPresenca(Integer.parseInt(request.getParameter("presenca")));
    }

    public PresencaHelper getPresencaHelper() {
        return presencaHelper;
    }
} 
