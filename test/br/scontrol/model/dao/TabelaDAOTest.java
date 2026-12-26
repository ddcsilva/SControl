package br.scontrol.model.dao;

import java.sql.Connection;
import java.sql.SQLException;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/** Executar apenas no banco descartável de integração. */
public class TabelaDAOTest {
    private final UsuarioDAO usuarios = new UsuarioDAO();
    private Connection conexao;

    @Before
    public void iniciar() throws SQLException {
        TabelaDAO.iniciarRequisicao();
        conexao = usuarios.getDatabase().getInstance();
        assertNotNull(usuarios.validarLogin("aluno", "aluno"));
    }

    @After
    public void encerrar() {
        TabelaDAO.encerrarRequisicao();
    }

    @Test
    public void compartilhaConexaoSomenteNaMesmaRequisicao() throws SQLException {
        assertSame(conexao, new NotaDAO().getDatabase().getInstance());
        TabelaDAO.encerrarRequisicao();
        assertTrue(conexao.isClosed());
        TabelaDAO.iniciarRequisicao();
        assertNotSame(conexao, new UsuarioDAO().getDatabase().getInstance());
    }

    private void desativar() throws SQLException {
        new UsuarioDAO().atualizar(4, 0);
        assertNull(usuarios.validarLogin("aluno", "aluno"));
    }

    @Test
    public void desfazAlteracaoAposErroSql() throws SQLException {
        SQLException falha = new SQLException("Falha de teste");
        assertSame(falha, assertThrows(SQLException.class, () -> usuarios.transacao(() -> {
            desativar();
            throw falha;
        })));
        assertTrue(conexao.getAutoCommit());
        assertNotNull(usuarios.validarLogin("aluno", "aluno"));
    }

    @Test
    public void desfazAlteracaoAposErroDeValidacao() throws SQLException {
        assertThrows(IllegalArgumentException.class, () -> usuarios.transacao(() -> {
            desativar();
            throw new IllegalArgumentException("Linha inválida");
        }));
        assertTrue(conexao.getAutoCommit());
        assertNotNull(usuarios.validarLogin("aluno", "aluno"));
    }
}
