package br.scontrol.model.dao;

import br.scontrol.model.dto.ChaveDTO;
import br.scontrol.model.dto.FiltroDiario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChaveDAO extends TabelaDAO {
    private static final String AULAS =
            "SELECT ch.*, d.disciplina, t.turma, m.modulo, "
            + "EXISTS(SELECT 1 FROM Conteudos c WHERE c.chave_fk=ch.cod_chave AND c.usuario_fk=?) AS conteudo, "
            + "EXISTS(SELECT 1 FROM Presencas p WHERE p.chave_fk=ch.cod_chave) AS frequencia "
            + "FROM Chaves ch JOIN Disciplinas d ON d.cod_disciplina=ch.disciplina_fk "
            + "JOIN Modulos m ON m.cod_modulo=ch.modulo_fk JOIN Turmas t ON t.cod_turma=ch.turma_fk ";

    static final String FILTRO = "WHERE ch.turma_fk=? AND (?=0 OR ch.modulo_fk=?) "
            + "AND (?=0 OR ch.disciplina_fk=?) AND (? IS NULL OR ch.data>=?) AND (? IS NULL OR ch.data<=?) ";

    static void aplicar(PreparedStatement ps, int i, FiltroDiario filtro) throws SQLException {
        ps.setInt(i++, filtro.getTurma());
        ps.setInt(i++, filtro.getModulo());
        ps.setInt(i++, filtro.getModulo());
        ps.setInt(i++, filtro.getDisciplina());
        ps.setInt(i++, filtro.getDisciplina());
        ps.setDate(i++, filtro.getInicio());
        ps.setDate(i++, filtro.getInicio());
        ps.setDate(i++, filtro.getFim());
        ps.setDate(i, filtro.getFim());
    }

    public List<ChaveDTO> listar(FiltroDiario filtro, int professor) throws SQLException {
        String sql = AULAS + FILTRO + "ORDER BY ch.data DESC, ch.cod_chave DESC";
        List<ChaveDTO> aulas = new ArrayList<ChaveDTO>();
        try (PreparedStatement ps = getDatabase().getInstance().prepareStatement(sql)) {
            ps.setInt(1, professor);
            aplicar(ps, 2, filtro);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) aulas.add(registroParaDTO(rs));
            }
        }
        return aulas;
    }

    public ChaveDTO selecionar(int codigo, int professor) throws SQLException {
        String sql = AULAS + "WHERE ch.cod_chave=?";
        try (PreparedStatement ps = getDatabase().getInstance().prepareStatement(sql)) {
            ps.setInt(1, professor);
            ps.setInt(2, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new IllegalArgumentException("Aula inexistente.");
                return registroParaDTO(rs);
            }
        }
    }

    private ChaveDTO registroParaDTO(ResultSet rs) throws SQLException {
        ChaveDTO aula = new ChaveDTO();
        aula.setCodigoChave(rs.getInt("cod_chave"));
        aula.setData(rs.getTimestamp("data"));
        aula.getTurmaDTO().setCodigoTurma(rs.getInt("turma_fk"));
        aula.getTurmaDTO().setTurma(rs.getString("turma"));
        aula.getModuloDTO().setCodigoModulo(rs.getInt("modulo_fk"));
        aula.getModuloDTO().setModulo(rs.getString("modulo"));
        aula.getDisciplinaDTO().setCodigoDisciplina(rs.getInt("disciplina_fk"));
        aula.getDisciplinaDTO().setDisciplina(rs.getString("disciplina"));
        aula.setConteudo(rs.getBoolean("conteudo"));
        aula.setFrequencia(rs.getBoolean("frequencia"));
        return aula;
    }

    /** Devolve os registros existentes ou preenche o código da nova aula. */
    public List<ChaveDTO> registrar(FiltroDiario filtro, int professor, ChaveDTO nova) throws SQLException {
        if (filtro.getModulo() <= 0 || filtro.getDisciplina() <= 0 || filtro.getInicio() == null
                || !filtro.getInicio().equals(filtro.getFim()))
            throw new IllegalArgumentException("Informe o módulo, a disciplina e a data da aula.");

        List<ChaveDTO> existentes = new ArrayList<ChaveDTO>();
        transacao(() -> {
            Connection conexao = getDatabase().getInstance();
            // Serializa os dois formulários da turma, inclusive quando ainda não há aulas.
            try (PreparedStatement ps = conexao.prepareStatement("SELECT cod_turma FROM Turmas WHERE cod_turma=? FOR UPDATE")) {
                ps.setInt(1, filtro.getTurma());
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) throw new IllegalArgumentException("Turma inexistente.");
                }
            }
            existentes.addAll(listar(filtro, professor));
            if (!existentes.isEmpty()) return;
            String sql = "INSERT INTO Chaves (turma_fk, modulo_fk, disciplina_fk, data) VALUES (?,?,?,?)";
            try (PreparedStatement ps = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, filtro.getTurma());
                ps.setInt(2, filtro.getModulo());
                ps.setInt(3, filtro.getDisciplina());
                ps.setDate(4, filtro.getInicio());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) throw new SQLException("A aula ficou sem código.");
                    nova.setCodigoChave(rs.getInt(1));
                }
            }
        });
        return existentes;
    }

    public ChaveDTO excluir(ChaveDTO aula) throws SQLException {
        try (PreparedStatement ps = getDatabase().getInstance().prepareStatement("DELETE FROM Chaves WHERE cod_chave=?")) {
            ps.setInt(1, aula.getCodigoChave());
            ps.executeUpdate();
        }
        return aula;
    }
}
