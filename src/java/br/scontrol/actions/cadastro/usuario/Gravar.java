package br.scontrol.actions.cadastro.usuario;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.UsuarioDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.usuario.UsuarioHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private UsuarioHelper usuarioHelper = new UsuarioHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        formularioParaUsuarioDTO(request);
        UsuarioDTO usuario = usuarioHelper.getUsuarioDTO();
        UsuarioDAO dao = new UsuarioDAO();
        try {
            if (usuario.getCodigoUsuario() != -1) {
                UsuarioDTO anterior = dao.selecionar(usuario);
                if (anterior == null || (anterior.getTipoUsuario() == 1) != (usuario.getTipoUsuario() == 1))
                    throw new IllegalArgumentException("Cadastro ou perfil inválido.");
                if (anterior.getTipoUsuario() != usuario.getTipoUsuario() && dao.possuiVinculos(usuario.getCodigoUsuario())) {
                    getErrors().add("Este usuário possui vínculos ou lançamentos. Mantenha o perfil original.");
                    usuario.setTipoUsuario(anterior.getTipoUsuario());
                }
            }
            if (getErrorsSize() == 0 && dao.verificar(usuario) != null)
                getErrors().add("Usuário ou Matrícula já cadastrado!");
            if (getErrorsSize() > 0) {
                request.setAttribute("action", this);
                return usuario.getCodigoUsuario() == -1
                        ? "HTML/menuUsuario/formulario.jsp" : "HTML/menuUsuario/formularioAlterar.jsp";
            }
            dao.gravar(usuario);
        } catch (SQLException ex) {
            throw new IllegalStateException("Não foi possível gravar o usuário.", ex);
        }
        setNextPage("Controller.fwk?_action=cadastro.usuario.Listar");
        return getNextPage();
    }

    private void formularioParaUsuarioDTO(HttpServletRequest request) {
        UsuarioDTO usuarioDTO = getUsuarioHelper().getUsuarioDTO();

        String confirmaSenha = request.getParameter("confirmaSenha");

        usuarioDTO.setCodigoUsuario(Integer.parseInt(request.getParameter("cod_usuario")));

        usuarioDTO.setUsuario(request.getParameter("usuario"));
        if (Utilitario.isEmpty(usuarioDTO.getUsuario())) {
            getErrors().add("Campo USUARIO é obrigatório");
        } else if (usuarioDTO.getUsuario().length() <= 3) {
            getErrors().add("Campo USUARIO deve conter mais de 3 caracteres");
        }


        usuarioDTO.setSenha(request.getParameter("senha"));
        if (Utilitario.isEmpty(usuarioDTO.getSenha())) {
            if (usuarioDTO.getCodigoUsuario() == -1) getErrors().add("Campo SENHA é obrigatório");
            else usuarioDTO.setSenha("");
        } else if (usuarioDTO.getSenha().length() <= 3) {
            getErrors().add("Campo SENHA deve conter mais de 3 caracteres");
        }
        if (confirmaSenha == null || !confirmaSenha.equals(usuarioDTO.getSenha())) {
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
            getErrors().add("Informe a matrícula.");
        } else if (usuarioDTO.getCodigoUsuario() == -1 && !usuarioDTO.getMatricula().matches("[0-9]{1,10}")) {
            getErrors().add("Informe a matrícula com até 10 números.");
        }

        int tipo = Integer.parseInt(request.getParameter("tipoUsuario"));
        if (tipo < 1 || tipo > 3 || (tipo == 1 && usuarioDTO.getCodigoUsuario() == -1))
            throw new IllegalArgumentException("Perfil inválido.");
        usuarioDTO.setTipoUsuario(tipo);

        UsuarioDTO administrador = (UsuarioDTO) request.getSession().getAttribute("user");
        usuarioDTO.setAtivo(usuarioDTO.getCodigoUsuario() == -1
                || usuarioDTO.getCodigoUsuario() == administrador.getCodigoUsuario()
                || "1".equals(request.getParameter("ativo")));
    }

    public UsuarioHelper getUsuarioHelper() {
        return usuarioHelper;
    }
}
