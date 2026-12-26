package br.scontrol.model.dao;

import java.sql.SQLException;

public class TabelaDAO {

    private Database database;

    // As ações e os helpers das JSPs compartilham a conexão só durante a requisição.
    private static final ThreadLocal<TabelaDAO> atual = new ThreadLocal<TabelaDAO>();

    public static void iniciarRequisicao() {
        atual.set(new TabelaDAO());
    }

    public static void encerrarRequisicao() {
        TabelaDAO tabela = atual.get();
        atual.remove();
        if (tabela != null && tabela.database != null) {
            try {
                tabela.database.fechaConexao();
            } catch (SQLException ex) {
                java.util.logging.Logger.getLogger(TabelaDAO.class.getName())
                        .log(java.util.logging.Level.WARNING, "Erro ao fechar a conexão", ex);
            }
        }
    }

    public interface Operacao {
        void executar() throws SQLException;
    }

    /** Cada envio de uma turma é indivisível, inclusive se uma linha falhar. */
    public void transacao(Operacao operacao) throws SQLException {
        java.sql.Connection conexao = getDatabase().getInstance();
        conexao.setAutoCommit(false);
        try {
            operacao.executar();
            conexao.commit();
        } catch (SQLException | RuntimeException ex) {
            conexao.rollback();
            throw ex;
        } finally {
            conexao.setAutoCommit(true);
        }
    }

    public TabelaDAO() {
    }

    public Database getDatabase() throws SQLException {
        TabelaDAO tabela = atual.get();
        if (tabela != null && tabela != this && database == null) return tabela.getDatabase();
        if (database == null) {
            database = new Database();
        }
        return database;
    }

    public void setDatabase(Database database) {
        this.database = database;
    }
}
