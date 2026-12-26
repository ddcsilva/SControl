package br.scontrol.actions.cadastro.nota;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dao.CursoDisciplinaDAO;
import br.scontrol.model.dao.DisciplinaDAO;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dto.CursoDTO;
import br.scontrol.model.dto.DisciplinaDTO;
import br.scontrol.model.dto.TurmaDTO;
import br.scontrol.model.dto.UsuarioDTO;
import br.scontrol.view.cadastro.usuario.UsuarioHelper;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListarAlunos extends Action {
    private List<UsuarioDTO> listaAluno;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        TurmaDTO turma = new TurmaDTO();
        CursoDTO curso = new CursoDTO();
        DisciplinaDTO disciplina = new DisciplinaDTO();
        turma.setCodigoTurma(Integer.parseInt(request.getParameter("turma")));
        curso.setCodigoCurso(Integer.parseInt(request.getParameter("curso")));
        disciplina.setCodigoDisciplina(Integer.parseInt(request.getParameter("disciplina")));
        try {
            turma = new TurmaDAO().selecionar(turma);
            curso = new CursoDAO().selecionar(curso);
            disciplina = new DisciplinaDAO().selecionar(disciplina);
            if (turma == null || curso == null || disciplina == null)
                throw new IllegalArgumentException("Seleção inválida.");
            if (!new CursoDisciplinaDAO().vinculada(curso.getCodigoCurso(), disciplina.getCodigoDisciplina())) {
                request.setAttribute("erro", "Selecione uma disciplina vinculada ao curso escolhido.");
                return "Controller.fwk?_action=cadastro.nota.InserirNotas";
            }
            listaAluno = (List<UsuarioDTO>) new UsuarioHelper().getOpcoesUsuarioAluno(String.valueOf(turma.getCodigoTurma()));
        } catch (SQLException ex) {
            throw new IllegalStateException("Não foi possível consultar a turma.", ex);
        }
        request.setAttribute("turmaSelecionada", turma);
        request.setAttribute("cursoSelecionado", curso);
        request.setAttribute("disciplinaSelecionada", disciplina);
        request.setAttribute("action", this);
        return "HTML/menuNota/listarAlunos.jsp";
    }

    public List<UsuarioDTO> getListaAluno() {
        return listaAluno;
    }
}
