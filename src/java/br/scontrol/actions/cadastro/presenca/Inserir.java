package br.scontrol.actions.cadastro.presenca;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.AlunoTurmaDAO;
import br.scontrol.actions.cadastro.chave.Diario;
import br.scontrol.model.dao.PresencaDAO;
import br.scontrol.model.dto.ChaveDTO;
import br.scontrol.model.dto.PresencaDTO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {
    private static final String[] AULAS = {"primeiraaula", "segundaaula", "terceiraaula", "quartaaula"};

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        PresencaDAO dao = new PresencaDAO();
        Diario.preparar(request);
        int codigo = Integer.parseInt(request.getParameter("codigoChave"));
        try {
            ChaveDTO aula = Diario.aula(request, codigo);
            dao.transacao(() -> gravar(request, dao, aula));
        } catch (SQLException ex) {
            throw new IllegalStateException("Não foi possível gravar a frequência.", ex);
        }
        request.setAttribute("mensagem", "Frequência gravada com sucesso.");
        return Diario.abrir(request, codigo, true);
    }

    private void gravar(HttpServletRequest request, PresencaDAO dao, ChaveDTO aula) throws SQLException {
        int tamanho = Integer.parseInt(request.getParameter("tamanho"));
        if (tamanho <= 0) throw new IllegalArgumentException("Quantidade inválida.");
        AlunoTurmaDAO matriculas = new AlunoTurmaDAO();
        Set<Integer> alunos = new HashSet<Integer>();
        for (int i = 0; i < tamanho; i++) {
            int aluno = Integer.parseInt(request.getParameter("codigoUsuario" + i));
            if (!alunos.add(aluno)) throw new IllegalArgumentException("Aluno repetido.");
            matriculas.confirmarMatricula(aluno, aula.getTurmaDTO().getCodigoTurma());
            int total = 0;
            for (String campo : AULAS) {
                if (request.getParameter(campo + i) != null) total++;
            }
            PresencaDTO registro = new PresencaDTO();
            UsuarioDTO usuario = new UsuarioDTO();
            usuario.setCodigoUsuario(aluno);
            registro.setUsuarioDTO(usuario);
            registro.setChaveDTO(aula);
            PresencaDTO anterior = dao.selecionarLazyAttributes(registro);
            registro.setCodigoPresenca(anterior == null ? -1 : anterior.getCodigoPresenca());
            registro.setPresenca(total);
            registro.setTotalAula(AULAS.length);
            dao.gravar(registro);
        }
    }
}
