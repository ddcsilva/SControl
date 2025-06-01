/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.scontrol.model.dao;

import br.scontrol.model.dto.UsuarioDTO;
import java.util.List;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Danilo
 */
public class UsuarioDAOTest {

    public UsuarioDAOTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    /**
     * Test of validarLogin method, of class UsuarioDAO.
     */
    @Test
    public void testValidarLogin() throws Exception {
        System.out.println("validarLogin");
        String usuario = "";
        String senha = "";
        UsuarioDAO instance = new UsuarioDAO();
        UsuarioDTO expResult = null;
        UsuarioDTO result = instance.validarLogin(usuario, senha);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selecionar method, of class UsuarioDAO.
     */
    @Test
    public void testSelecionar() throws Exception {
        System.out.println("selecionar");
        UsuarioDTO usuarioDTO = null;
        UsuarioDAO instance = new UsuarioDAO();
        UsuarioDTO expResult = null;
        UsuarioDTO result = instance.selecionar(usuarioDTO);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of verificar method, of class UsuarioDAO.
     */
    @Test
    public void testVerificar() throws Exception {
        System.out.println("verificar");
        UsuarioDTO usuarioDTO = null;
        UsuarioDAO instance = new UsuarioDAO();
        UsuarioDTO expResult = null;
        UsuarioDTO result = instance.verificar(usuarioDTO);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of listar method, of class UsuarioDAO.
     */
    @Test
    public void testListar() throws Exception {
        System.out.println("listar");
        String where = "";
        UsuarioDAO instance = new UsuarioDAO();
        List expResult = null;
        List result = instance.listar(where);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of listarAlunos method, of class UsuarioDAO.
     */
    @Test
    public void testListarAlunos() throws Exception {
        System.out.println("listarAlunos");
        String where = "";
        UsuarioDAO instance = new UsuarioDAO();
        List expResult = null;
        List result = instance.listarAlunos(where);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of listarAlunosTurma method, of class UsuarioDAO.
     */
    @Test
    public void testListarAlunosTurma() throws Exception {
        System.out.println("listarAlunosTurma");
        String turma = "";
        UsuarioDAO instance = new UsuarioDAO();
        List expResult = null;
        List result = instance.listarAlunosTurma(turma);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of listarProfessores method, of class UsuarioDAO.
     */
    @Test
    public void testListarProfessores() throws Exception {
        System.out.println("listarProfessores");
        String where = "";
        UsuarioDAO instance = new UsuarioDAO();
        List expResult = null;
        List result = instance.listarProfessores(where);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of gravar method, of class UsuarioDAO.
     */
    @Test
    public void testGravar() throws Exception {
        System.out.println("gravar");
        UsuarioDTO usuarioDTO = null;
        UsuarioDAO instance = new UsuarioDAO();
        UsuarioDTO expResult = null;
        UsuarioDTO result = instance.gravar(usuarioDTO);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of inserir method, of class UsuarioDAO.
     */
    @Test
    public void testInserir() throws Exception {
        System.out.println("inserir");
        UsuarioDTO usuarioDTO = null;
        UsuarioDAO instance = new UsuarioDAO();
        UsuarioDTO expResult = null;
        UsuarioDTO result = instance.inserir(usuarioDTO);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of atualizar method, of class UsuarioDAO.
     */
    @Test
    public void testAtualizar() throws Exception {
        System.out.println("atualizar");
        Integer codigoUsuario = null;
        int ativo = 0;
        UsuarioDAO instance = new UsuarioDAO();
        instance.atualizar(codigoUsuario, ativo);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of excluir method, of class UsuarioDAO.
     */
    @Test
    public void testExcluir() throws Exception {
        System.out.println("excluir");
        UsuarioDTO usuarioDTO = null;
        UsuarioDAO instance = new UsuarioDAO();
        UsuarioDTO expResult = null;
        UsuarioDTO result = instance.excluir(usuarioDTO);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

}