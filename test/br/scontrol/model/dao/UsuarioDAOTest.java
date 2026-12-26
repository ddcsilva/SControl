package br.scontrol.model.dao;

import br.scontrol.model.dto.UsuarioDTO;
import java.sql.Connection;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Testes sobre os dados fictícios de docker/mysql/seed.sql.
 * @author Danilo
 */
public class UsuarioDAOTest {
    private UsuarioDAO dao;
    private Connection conexao;
    private UsuarioDTO novo;

    @Before
    public void setUp() throws Exception {
        TabelaDAO.iniciarRequisicao();
        dao = new UsuarioDAO();
        conexao = dao.getDatabase().getInstance();
        conexao.setAutoCommit(false);
        novo = new UsuarioDTO();
        novo.setCodigoUsuario(-1);
        novo.setUsuario("teste.junit");
        novo.setSenha("teste");
        novo.setNome("Aluno de teste");
        novo.setMatricula("900001");
        novo.setTipoUsuario(3);
        novo.setAtivo(true);
    }

    @After
    public void tearDown() throws Exception {
        try {
            if (conexao != null) conexao.rollback();
        } finally {
            TabelaDAO.encerrarRequisicao();
        }
    }

    @Test
    public void testValidarLogin() throws Exception {
        assertNull(dao.validarLogin("aluno", "invalida"));
        assertEquals(3, dao.validarLogin("aluno", "aluno").getTipoUsuario());
    }

    @Test
    public void testSelecionar() throws Exception {
        assertNull(dao.selecionar(novo));
        novo.setCodigoUsuario(2);
        assertEquals("professor", dao.selecionar(novo).getUsuario());
    }

    @Test
    public void testVerificar() throws Exception {
        assertNull(dao.verificar(novo));
        novo.setMatricula("0003");
        assertEquals(4, dao.verificar(novo).getCodigoUsuario());
        novo.setCodigoUsuario(4);
        assertNull(dao.verificar(novo));
    }

    @Test
    public void testListar() throws Exception {
        List usuarios = dao.listar("");
        assertFalse(usuarios.isEmpty());
        for (Object item : usuarios) assertTrue(((UsuarioDTO) item).getCodigoUsuario() != 1);
    }

    @Test
    public void testListarAlunos() throws Exception {
        List alunos = dao.listarAlunos("");
        assertEquals(10, alunos.size());
        for (Object item : alunos) assertEquals(3, ((UsuarioDTO) item).getTipoUsuario());
    }

    @Test
    public void testListarAlunosTurma() throws Exception {
        assertEquals(5, dao.listarAlunosTurma("1").size());
        assertTrue(dao.listarAlunosTurma("0").isEmpty());
    }

    @Test
    public void testListarProfessores() throws Exception {
        List professores = dao.listarProfessores("");
        assertEquals(4, professores.size());
        for (Object item : professores) assertEquals(2, ((UsuarioDTO) item).getTipoUsuario());
    }

    @Test
    public void testGravar() throws Exception {
        dao.gravar(novo);
        novo.setNome("Nome alterado");
        novo.setSenha("");
        dao.gravar(novo);
        assertEquals("Nome alterado", dao.validarLogin("teste.junit", "teste").getNome());
    }

    @Test
    public void testInserir() throws Exception {
        dao.inserir(novo);
        assertTrue(novo.getCodigoUsuario() > 0);
        assertEquals(novo.getMatricula(), dao.selecionar(novo).getMatricula());
    }

    @Test
    public void testAtualizar() throws Exception {
        dao.inserir(novo);
        dao.atualizar(novo.getCodigoUsuario(), 0);
        assertNull(dao.validarLogin("teste.junit", "teste"));
        dao.atualizar(novo.getCodigoUsuario(), 1);
        assertNotNull(dao.validarLogin("teste.junit", "teste"));
    }

    @Test
    public void testExcluir() throws Exception {
        dao.inserir(novo);
        dao.excluir(novo);
        assertNull(dao.selecionar(novo));
    }
}
