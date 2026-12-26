package br.scontrol.controller;

import br.scontrol.model.dao.TabelaDAO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;

/** Verifica os vínculos no banco inclusive quando o formulário só envia o código do registro. */
final class AcessoProfessor {
    private static final String TURMAS = "SELECT turma_fk FROM Professores_Turmas WHERE usuario_fk = ?";

    static boolean permitido(HttpServletRequest req, String rota, int professor) throws SQLException {
        switch (rota) {
            case "cadastro.chave.Inserir":
            case "cadastro.chave.ListarMes":
            case "cadastro.nota.InserirNotas":
            case "cadastro.nota.ListarNotas":
            case "cadastro.relatorio.ListarModulos":
                return true;
            case "cadastro.chave.Gravar":
            case "cadastro.chave.Gravar2":
                if (!"-1".equals(req.getParameter("codigoChave"))) return false;
                // O formulário de nova aula só pode inserir em uma turma do professor.
            case "cadastro.chave.Listar":
            case "cadastro.relatorio.ConsultaRelatorio":
                String turma = req.getParameter("turma");
                return turma == null || turma.isEmpty() || "0".equals(turma)
                        || existe(TURMAS + " AND turma_fk = ?", professor, turma);
            case "cadastro.nota.ListarAlunos":
            case "cadastro.nota.Inserir":
            case "cadastro.nota.Listar":
                return existe(TURMAS + " AND turma_fk = ?", professor, req.getParameter("turma"));
            case "cadastro.nota.Alterar":
            case "cadastro.nota.AlterarNota":
                return existe("SELECT 1 FROM Notas WHERE turma_fk IN (" + TURMAS + ") AND cod_nota = ?",
                        professor, req.getParameter("codigoNota"));
            case "cadastro.conteudo.Alterar":
            case "cadastro.conteudo.GravarAlteracao":
            case "cadastro.conteudo.Excluir":
                String codigo = req.getParameter("codigoChave");
                if (!aula(professor, codigo)) return false;
                String sql = "SELECT 1 FROM Conteudos WHERE usuario_fk=? AND cod_conteudo=? AND chave_fk=?";
                try (PreparedStatement ps = new TabelaDAO().getDatabase().getInstance().prepareStatement(sql)) {
                    ps.setInt(1, professor);
                    ps.setInt(2, Integer.parseInt(req.getParameter("codigoConteudo")));
                    ps.setInt(3, Integer.parseInt(codigo));
                    try (ResultSet rs = ps.executeQuery()) {
                        return rs.next();
                    }
                }
            case "cadastro.conteudo.Gravar":
                if (!"-1".equals(req.getParameter("codigoConteudo"))) return false;
            case "cadastro.conteudo.Listar":
            case "cadastro.conteudo.ListarMes":
            case "cadastro.conteudo.Inserir":
            case "cadastro.chave.Visualizar":
            case "cadastro.presenca.Inserir":
            case "cadastro.presenca.ListarAlunos":
            case "cadastro.chave.Alterar":
                return aula(professor, req.getParameter("codigoChave"));
            default:
                return false;
        }
    }

    private static boolean aula(int professor, String codigo) throws SQLException {
        return codigo != null && existe("SELECT 1 FROM Chaves WHERE turma_fk IN (" + TURMAS + ") AND cod_chave = ?",
                professor, codigo);
    }

    private static boolean existe(String sql, int professor, String codigo) throws SQLException {
        try (PreparedStatement ps = new TabelaDAO().getDatabase().getInstance().prepareStatement(sql)) {
            ps.setInt(1, professor);
            ps.setInt(2, Integer.parseInt(codigo));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
