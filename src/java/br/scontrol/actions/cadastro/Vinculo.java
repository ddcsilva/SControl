package br.scontrol.actions.cadastro;

import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.CursoDTO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;

/** Recupera os dados do vínculo pelo código enviado naquela aba. */
public final class Vinculo {
    private Vinculo() {}

    public static String usuario(HttpServletRequest req, String campo, int tipo) {
        UsuarioDTO chave = new UsuarioDTO();
        chave.setCodigoUsuario(Integer.parseInt(req.getParameter(campo)));
        try {
            UsuarioDTO usuario = new UsuarioDAO().selecionar(chave);
            if (usuario == null || usuario.getTipoUsuario() != tipo)
                throw new IllegalArgumentException("Usuário inválido para este vínculo.");
            req.setAttribute("codigoUsuario", usuario.getCodigoUsuario());
            req.setAttribute("nome", usuario.getNome());
            return Integer.toString(usuario.getCodigoUsuario());
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao consultar o usuário.", ex);
        }
    }

    public static String listaCursos(HttpServletRequest req) {
        if ("cadastros".equals(req.getParameter("origem")))
            return "Controller.fwk?_action=cadastro.curso.Listar";
        return "Controller.fwk?_action=cadastro.cursodisciplina.ListarCurso";
    }

    public static String curso(HttpServletRequest req, String campo) {
        CursoDTO chave = new CursoDTO();
        chave.setCodigoCurso(Integer.parseInt(req.getParameter(campo)));
        try {
            CursoDTO curso = new CursoDAO().selecionar(chave);
            if (curso == null) throw new IllegalArgumentException("Curso inválido para este vínculo.");
            req.setAttribute("codigoCurso", curso.getCodigoCurso());
            req.setAttribute("curso", curso.getCurso());
            return Integer.toString(curso.getCodigoCurso());
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao consultar o curso.", ex);
        }
    }
}
