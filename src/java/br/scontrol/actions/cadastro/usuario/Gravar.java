package br.scontrol.actions.cadastro.usuario;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.UsuarioDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.usuario.UsuarioHelper;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private UsuarioHelper usuarioHelper = new UsuarioHelper();
    int verifica = 0;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        UsuarioDTO usuarioDTO = new UsuarioDTO();

        setNextPage("Controller.fwk?_action=cadastro.usuario.Listar");

        formularioParaUsuarioDTO(request);

        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("Controller.fwk?_action=HTML/menuUsuario/formulario.jsp");
        } else {
            try {
                usuarioDTO = usuarioDAO.verificar(getUsuarioHelper().getUsuarioDTO());
            } catch (SQLException ex) {
                Logger.getLogger(Gravar.class.getName()).log(Level.SEVERE, null, ex);
            }

            if (verifica != 1) {
                if (usuarioDTO != null) {
                    this.getErrors().add("Usuário ou Matrícula já cadastrado!");
                    request.setAttribute("action", this);
                    this.setNextPage("Controller.fwk?_action=HTML/menuUsuario/formulario.jsp");
                } else {

                    try {
                        getUsuarioHelper().setUsuarioDTO(usuarioDAO.gravar(getUsuarioHelper().getUsuarioDTO()));
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }
            } else {
                try {
                    getUsuarioHelper().setUsuarioDTO(usuarioDAO.gravar(getUsuarioHelper().getUsuarioDTO()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }

        return getNextPage();
    }

    private void formularioParaUsuarioDTO(HttpServletRequest request) {
        UsuarioDTO usuarioDTO = getUsuarioHelper().getUsuarioDTO();

        String confirmaSenha = request.getParameter("confirmaSenha");
        boolean ativo = (request.getParameter("ativo") != null && request.getParameter("ativo").equals("1") ? true : false);

        usuarioDTO.setCodigoUsuario(Integer.parseInt(request.getParameter("cod_usuario")));

        usuarioDTO.setUsuario(request.getParameter("usuario"));
        if (Utilitario.isEmpty(usuarioDTO.getUsuario())) {
            getErrors().add("Campo USUARIO é obrigatório");
        } else if (usuarioDTO.getUsuario().length() <= 3) {
            getErrors().add("Campo USUARIO deve conter mais de 3 caracteres");
        }

        verifica = (Integer.parseInt(request.getParameter("codigoModificacao")));

        usuarioDTO.setSenha(request.getParameter("senha"));
        if (Utilitario.isEmpty(usuarioDTO.getSenha())) {
            getErrors().add("Campo SENHA é obrigatório");
        } else if (usuarioDTO.getSenha().length() <= 3) {
            getErrors().add("Campo SENHA deve conter mais de 3 caracteres");
        }
        if (confirmaSenha.compareTo(usuarioDTO.getSenha()) != 0) {
            getErrors().add("O Campo CONFIRMA SENHA está diferente de SENHA");
        }
        usuarioDTO.setNome(request.getParameter("nome"));
        if (Utilitario.isEmpty(usuarioDTO.getNome())) {
            getErrors().add("Campo NOME é obrigatório");
        } else if (usuarioDTO.getNome().length() <= 2) {
            getErrors().add("Campo NOME deve conter mais de 2 caracteres");
        }
        usuarioDTO.setMatricula(request.getParameter("matricula"));
        if (Utilitario.isEmpty(usuarioDTO.getMatricula())) {
            getErrors().add("Campo MATRICULA é obrigatório");
        }

        usuarioDTO.setTipoUsuario(Integer.parseInt(request.getParameter("tipoUsuario")));

        usuarioDTO.setAtivo(ativo);
    }

    public UsuarioHelper getUsuarioHelper() {
        return usuarioHelper;
    }
}
