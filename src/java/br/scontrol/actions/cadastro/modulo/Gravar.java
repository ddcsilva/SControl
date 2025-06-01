package br.scontrol.actions.cadastro.modulo;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ModuloDAO;
import br.scontrol.model.dto.ModuloDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.modulo.ModuloHelper;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private ModuloHelper moduloHelper = new ModuloHelper();
    int verifica = 0;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        ModuloDAO moduloDAO = new ModuloDAO();
        ModuloDTO moduloDTO = new ModuloDTO();

        setNextPage("Controller.fwk?_action=cadastro.modulo.Listar");

        formularioParaModuloDTO(request);

        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("Controller.fwk?_action=HTML/menuModulo/formulario.jsp");
        } else {
            try {
                 moduloDTO = moduloDAO.verificar(getModuloHelper().getModuloDTO());
            } catch (SQLException ex) {
                Logger.getLogger(Gravar.class.getName()).log(Level.SEVERE, null, ex);
            }

            if (verifica != 1) {
            if (moduloDTO != null) {
                this.getErrors().add("Módulo já cadastrado!");
                request.setAttribute("action", this);
                this.setNextPage("Controller.fwk?_action=HTML/menuModulo/formulario.jsp");
            } else {

                try {
                    getModuloHelper().setModuloDTO(moduloDAO.gravar(getModuloHelper().getModuloDTO()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }
        else {
                try {
                    getModuloHelper().setModuloDTO(moduloDAO.gravar(getModuloHelper().getModuloDTO()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }

        return getNextPage();
    }

    private void formularioParaModuloDTO(HttpServletRequest request) {
        ModuloDTO moduloDTO = getModuloHelper().getModuloDTO();

        boolean ativo = (request.getParameter("ativo") != null && request.getParameter("ativo").equals("1") ? true : false);

        moduloDTO.setCodigoModulo(Integer.parseInt(request.getParameter("codigoModulo")));

        moduloDTO.setModulo(request.getParameter("modulo"));
        if (Utilitario.isEmpty(moduloDTO.getModulo())) {
            getErrors().add("Campo MODULO é obrigatório");
        }
        verifica = (Integer.parseInt(request.getParameter("codigoModificacao")));

        moduloDTO.setAtivo(ativo);
    }

    public ModuloHelper getModuloHelper() {
        return moduloHelper;
    }
} 
