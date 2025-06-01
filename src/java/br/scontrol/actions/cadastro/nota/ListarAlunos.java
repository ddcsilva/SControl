package br.scontrol.actions.cadastro.nota;

import br.scontrol.controller.Action;
import br.scontrol.model.dto.UsuarioDTO;
import br.scontrol.view.cadastro.usuario.UsuarioHelper;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListarAlunos extends Action {
      private UsuarioHelper usuarioHelper = new UsuarioHelper();
      private UsuarioDTO usuario = new UsuarioDTO();
      private List<UsuarioDTO> listaAluno = new ArrayList<UsuarioDTO>();

      @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        String turma = request.getParameter("turma");
        String curso = request.getParameter("curso");
        String disciplina = request.getParameter("disciplina");
        usuario = (UsuarioDTO) request.getSession().getAttribute("usuarioDTO");
        try{
            listaAluno = (List<UsuarioDTO>) usuarioHelper.getOpcoesUsuarioAluno(turma);
        } catch(SQLException e){
            e.printStackTrace();
        }
        setNextPage("HTML/menuNota/listarAlunos.jsp");

        int codigoNota = -1;

        request.getSession().setAttribute("turma", turma);
        request.getSession().setAttribute("curso", curso);
        request.getSession().setAttribute("disciplina", disciplina);
        request.getSession().setAttribute("action", this);
        request.getSession().setAttribute("tamanho", this.listaAluno.size());
        return getNextPage();
    }

    public List<UsuarioDTO> getListaAluno() {
        return listaAluno;
    }
}


