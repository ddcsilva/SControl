package br.scontrol.actions.cadastro.modulo;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ModuloDAO;
import br.scontrol.model.dto.ModuloDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.modulo.ModuloHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private ModuloHelper moduloHelper = new ModuloHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        formularioParaModuloDTO(request);
        ModuloDTO modulo = moduloHelper.getModuloDTO();
        boolean novo = modulo.getCodigoModulo() == -1;
        ModuloDAO dao = new ModuloDAO();
        try {
            if (getErrorsSize() == 0 && dao.verificar(modulo) != null)
                getErrors().add("Módulo já cadastrado!");
            if (getErrorsSize() > 0) {
                request.setAttribute("action", this);
                return novo ? "HTML/menuModulo/formulario.jsp" : "HTML/menuModulo/formularioAlterar.jsp";
            }
            dao.gravar(modulo);
        } catch (SQLException ex) {
            throw new IllegalStateException("Não foi possível gravar o cadastro.", ex);
        }
        setNextPage("Controller.fwk?_action=cadastro.modulo.Listar");
        return getNextPage();
    }

    private void formularioParaModuloDTO(HttpServletRequest request) {
        ModuloDTO moduloDTO = getModuloHelper().getModuloDTO();

        moduloDTO.setCodigoModulo(Integer.parseInt(request.getParameter("codigoModulo")));

        moduloDTO.setModulo(request.getParameter("modulo"));
        if (Utilitario.isEmpty(moduloDTO.getModulo())) {
            getErrors().add("Campo MODULO é obrigatório");
        }

        moduloDTO.setAtivo(moduloDTO.getCodigoModulo() == -1 || "1".equals(request.getParameter("ativo")));
    }

    public ModuloHelper getModuloHelper() {
        return moduloHelper;
    }
}
