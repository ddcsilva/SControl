package br.scontrol.actions.cadastro.nota;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.*;
import br.scontrol.model.dto.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {
    private final List<NotaDTO> listaNotas = new ArrayList<NotaDTO>();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        NotaDAO notas = new NotaDAO();
        try {
            notas.transacao(() -> gravar(request, notas));
        } catch (SQLException ex) {
            throw new IllegalStateException("Não foi possível gravar as notas.", ex);
        }
        if (listaNotas.isEmpty()) request.setAttribute("aviso", "Nenhuma nota informada. As notas anteriores foram mantidas.");
        else request.setAttribute("mensagem", "Notas gravadas com sucesso.");
        request.setAttribute("tamanho", listaNotas.size());
        request.setAttribute("action", this);
        return "HTML/menuNota/listarNotas.jsp";
    }

    private void gravar(HttpServletRequest request, NotaDAO notas) throws SQLException {
        CursoDTO curso = new CursoDTO();
        curso.setCodigoCurso(Integer.parseInt(request.getParameter("curso")));
        curso = new CursoDAO().selecionar(curso);
        DisciplinaDTO disciplina = new DisciplinaDTO();
        disciplina.setCodigoDisciplina(Integer.parseInt(request.getParameter("disciplina")));
        disciplina = new DisciplinaDAO().selecionar(disciplina);
        TurmaDTO turma = new TurmaDTO();
        turma.setCodigoTurma(Integer.parseInt(request.getParameter("turma")));
        turma = new TurmaDAO().selecionar(turma);
        int tamanho = Integer.parseInt(request.getParameter("tamanho"));
        if (curso == null || turma == null || disciplina == null || tamanho <= 0
                || !new CursoDisciplinaDAO().vinculada(curso.getCodigoCurso(), disciplina.getCodigoDisciplina()))
            throw new IllegalArgumentException("Dados da turma inválidos.");

        AlunoTurmaDAO matriculas = new AlunoTurmaDAO();
        Set<Integer> alunos = new HashSet<Integer>();
        for (int i = 0; i < tamanho; i++) {
            int aluno = Integer.parseInt(request.getParameter("codigoAluno" + i));
            String valor = request.getParameter("nota" + i);
            if (!alunos.add(aluno) || valor == null) throw new IllegalArgumentException("Linha inválida.");
            // Deixar a célula em branco preserva a nota já lançada.
            if (valor.trim().isEmpty()) continue;
            validarNota(valor.trim());
            matriculas.confirmarMatricula(aluno, turma.getCodigoTurma());
            NotaDTO nota = notas.selecionar(aluno, disciplina.getCodigoDisciplina(),
                    curso.getCodigoCurso(), turma.getCodigoTurma());
            if (nota == null) {
                nota = new NotaDTO();
                nota.setCodigoNota(-1);
                UsuarioDTO usuario = new UsuarioDTO();
                usuario.setCodigoUsuario(aluno);
                nota.setUsuarioDTO(new UsuarioDAO().selecionar(usuario));
                nota.setCursoDTO(curso);
                nota.setDisciplinaDTO(disciplina);
                nota.setTurmaDTO(turma);
            }
            nota.setNota(valor.trim());
            listaNotas.add(notas.gravar(nota));
        }
    }

    static void validarNota(String valor) {
        if (valor == null || !valor.trim().matches("[0-9]|10"))
            throw new IllegalArgumentException("Informe uma nota inteira de 0 a 10.");
    }

    public List<NotaDTO> getListaNotas() {
        return listaNotas;
    }
}
