package br.scontrol.model.dao;

import br.scontrol.model.dto.UsuarioDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO extends TabelaDAO {

    public boolean possuiVinculos(int codigo) throws SQLException {
        String sql = "SELECT EXISTS (SELECT 1 FROM Alunos_Turmas WHERE usuario_fk=?) "
                + "OR EXISTS (SELECT 1 FROM Professores_Turmas WHERE usuario_fk=?) "
                + "OR EXISTS (SELECT 1 FROM Notas WHERE usuario_fk=?) "
                + "OR EXISTS (SELECT 1 FROM Presencas WHERE usuario_fk=?) "
                + "OR EXISTS (SELECT 1 FROM Conteudos WHERE usuario_fk=?)";
        try (PreparedStatement ps = getDatabase().getInstance().prepareStatement(sql)) {
            for (int i = 1; i <= 5; i++) ps.setInt(i, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getBoolean(1);
            }
        }
    }

    /**
     * Valida login/senha e ativo no banco de dados
     * @param String - retorna usuario da tabela
     * @param String - retorna senha da tabela
       @return usuarioDTO - usuarioDTO com os atributos preenchidos
       @throws java.sql.SQLException
     */
    public UsuarioDTO validarLogin(String usuario, String senha) throws SQLException {
        UsuarioDTO usuarioDTO = null;
        String sql = "Select cod_usuario, usuario, senha, nome, matricula, "
                + " tipo, ativo from Usuarios where usuario = ? and BINARY senha = BINARY ? and ativo=1";
        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);
        pstmt.setString(1, usuario);
        pstmt.setString(2, senha);
        ResultSet dados = pstmt.executeQuery();
        if (dados.next()) {
            usuarioDTO = registroParaDTO(dados);
        }
        return usuarioDTO;
    }

    /**
     * Seleciona usuario através da chave primária
     * @param UsuarioDTO - UsuarioDTO com o atributo cod_usuario preenchido
     * @return UsuarioDTO - UsuarioDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public UsuarioDTO selecionar(UsuarioDTO usuarioDTO) throws SQLException {
        String sql = "Select cod_usuario, usuario, senha, nome, matricula, tipo, "
                + "ativo from Usuarios where cod_usuario=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, usuarioDTO.getCodigoUsuario());

        ResultSet usuario = pstmt.executeQuery();

        if (usuario.next()) {
            usuarioDTO = registroParaDTO(usuario);
        } else {
            usuarioDTO = null;
        }

        return usuarioDTO;

    }

    /**
     * Verifica o usuario na tabela
     * @param UsuarioDTO - registroParaDTO com todos os atributos preenchidos
     * @return UsuarioDTO - UsuarioDTO atualizado na tabela ou null caso não encontrado
     * @throws java.sql.SQLException
     */
    public UsuarioDTO verificar(UsuarioDTO usuarioDTO) throws SQLException {
        String sql = "Select cod_usuario, usuario, senha, nome, matricula, tipo, "
                + "ativo from Usuarios where (usuario=? or matricula=?) and cod_usuario<>?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setString(1, usuarioDTO.getUsuario());
        pstmt.setString(2, usuarioDTO.getMatricula());
        pstmt.setInt(3, usuarioDTO.getCodigoUsuario());

        ResultSet usuario = pstmt.executeQuery();

        if (usuario.next()) {
            usuarioDTO = registroParaDTO(usuario);
        } else {
            usuarioDTO = null;
        }

        return usuarioDTO;

    }

     /**
     * Lista todas os usuários menos o Administrador, código 1, do banco de dados
     * @param String - clausula where
     * @return List listaUsuarios - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where) throws SQLException {

        List listaUsuarios = new ArrayList();

        String sql = "Select cod_usuario, usuario, senha, nome, matricula, tipo, "
                + "ativo from Usuarios where cod_usuario <> 1 " + where + " order by usuario";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaUsuarios.add(registroParaDTO(lista));
        }

        return listaUsuarios;
    }

    /**
     * Lista todas os usuários alunos (tipo 3) do banco de dados
     * @param String - clausula where
     * @return List listaAlunos - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listarAlunos(String where) throws SQLException {

        List listaAlunos = new ArrayList();

        String sql = "Select cod_usuario, usuario, senha, nome, matricula, tipo, "
                + "ativo from Usuarios where tipo = 3 and ativo = 1 " + where + " order by nome, usuario";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaAlunos.add(registroParaDTO(lista));
        }

        return listaAlunos;
    }

    /**
     * Lista todas os usuários alunos por turma do banco de dados
     * @param String - clausula where
     * @return List listaAlunos - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listarAlunosTurma(String turma) throws SQLException {

        List listaAlunos = new ArrayList();

        String sql = "Select u.cod_usuario, u.usuario, u.senha, u.nome, u.matricula, u.tipo, u.ativo"
                + " from Usuarios u, alunos_turmas atu, turmas t where tipo = 3 and u.ativo = 1 and"
                + " u.cod_usuario = atu.usuario_fk and"
                + " t.cod_turma = ? and"
                + " t.cod_turma = atu.turma_fk";

        PreparedStatement consulta = getDatabase().getInstance().prepareStatement(sql);
        consulta.setInt(1, Integer.parseInt(turma));
        ResultSet lista = consulta.executeQuery();

        while (lista.next()) {
            listaAlunos.add(registroParaDTO(lista));
        }

        return listaAlunos;
    }

    /**
     * Lista todas os usuários professores por turma do banco de dados
     * @param String - clausula where
     * @return List listaProfessores - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listarProfessores(String where) throws SQLException {

        List listaProfessores = new ArrayList();

        String sql = "Select cod_usuario, usuario, senha, nome, matricula, tipo, "
                + "ativo from Usuarios where tipo = 2 and ativo = 1 " + where + " order by nome, usuario";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaProfessores.add(registroParaDTO(lista));
        }

        return listaProfessores;
    }

    /**
     * Transfere dados do registro para UsuarioDTO
     * @param ResultSet - registro atual
     * @return UsuarioDTO - objeto usuario com os dados do registro
     */
    private UsuarioDTO registroParaDTO(ResultSet usuarios) throws SQLException {

        UsuarioDTO usuarioDTO = new UsuarioDTO();
        usuarioDTO.setCodigoUsuario(usuarios.getInt("cod_usuario"));
        usuarioDTO.setUsuario(usuarios.getString("usuario"));
        usuarioDTO.setSenha(usuarios.getString("senha"));
        usuarioDTO.setNome(usuarios.getString("nome"));
        usuarioDTO.setMatricula(usuarios.getString("matricula"));
        usuarioDTO.setTipoUsuario(usuarios.getInt("tipo"));
        usuarioDTO.setAtivo(usuarios.getInt("ativo") == 0 ? false : true);

        return usuarioDTO;
    }

    /**
     * Verifica se é um usuario novo ou uma atualização
     * @param UsuarioDTO - UsuarioDTO com os atributos preenchidos
     * @return UsuarioDTO
     * @throws java.sql.SQLException
     */
    public UsuarioDTO gravar(UsuarioDTO usuarioDTO) throws SQLException {
        if (usuarioDTO.getCodigoUsuario() == -1) {
            usuarioDTO = inserir(usuarioDTO);
        } else {
            usuarioDTO = atualizar(usuarioDTO);
        }
        return usuarioDTO;
    }

    /**
     * Insere um nov usuario na tabela
     * @param UsuarioDTO - UsuarioDTO com todos os atributos preenchidos
     * @return UsuarioDTO - UsuarioDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public UsuarioDTO inserir(UsuarioDTO usuarioDTO) throws SQLException {

        String sql = "insert into Usuarios ("
                + " usuario, senha, nome, matricula, tipo, ativo) values (?,?,?,?,?,?)";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setString(1, usuarioDTO.getUsuario());
        argumento.setString(2, usuarioDTO.getSenha());
        argumento.setString(3, usuarioDTO.getNome());
        argumento.setString(4, usuarioDTO.getMatricula());
        argumento.setInt(5, usuarioDTO.getTipoUsuario());
        argumento.setInt(6, usuarioDTO.isAtivo() ? 1 : 0);

        argumento.executeUpdate();

        usuarioDTO.setCodigoUsuario(selecionarUltimoId());

        return usuarioDTO;
    }

    /**
     * Seleciona o id do Último usuario inserido na tabela
     * @return int - número do id do último usuario inserido
     * @throws java.sql.SQLException
     */
    private int selecionarUltimoId() throws SQLException {
        String sql = "select last_insert_id() as ultimo";
        ResultSet rs = getDatabase().getInstance().createStatement().executeQuery(sql);
        int id = -1;
        if (rs.next()) {
            id = rs.getInt("ultimo");
        }
        return id;
    }

    /**
     * Atualiza um usuario na tabela
     * @param UsuarioDTO - UsuarioDTO com todos os atributos preenchidos
     * @return UsuarioDTO - usuarioDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    private UsuarioDTO atualizar(UsuarioDTO usuarioDTO) throws SQLException {
        String sql = "Update Usuarios set "
                + " usuario=?, senha=COALESCE(NULLIF(?, ''), senha), nome=?, matricula=?, tipo=?, ativo=? where cod_usuario=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setString(1, usuarioDTO.getUsuario());
        argumento.setString(2, usuarioDTO.getSenha());
        argumento.setString(3, usuarioDTO.getNome());
        argumento.setString(4, usuarioDTO.getMatricula());
        argumento.setInt(5, usuarioDTO.getTipoUsuario());
        argumento.setInt(6, usuarioDTO.isAtivo() ? 1 : 0);
        argumento.setInt(7, usuarioDTO.getCodigoUsuario());

        argumento.executeUpdate();

        return usuarioDTO;
    }

    /**
     * Atualiza ativo do usuario na tabela
     * @param Integer - codigoUsuario com o atributo preenchido
     * @param int - ativo com o atributo preenchido
     * @throws java.sql.SQLException
     */
    public void atualizar(Integer codigoUsuario, int ativo) throws SQLException {
        String sql = "Update usuarios set "
                + "ativo=? "
                + "where cod_usuario=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, ativo);
        pstmt.setInt(2, codigoUsuario);

        pstmt.executeUpdate();
    }

    /**
     * Exclui um usuario da tabela no banco de dados
     * @param int - código do usuario a ser excluído
     * @return int - usuarioDTO excluído da tabela
     * @throws java.sql.SQLException
     */
    public UsuarioDTO excluir(UsuarioDTO usuarioDTO) throws SQLException {

        String sql = "Delete from Usuarios  "
                + " where cod_usuario=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, usuarioDTO.getCodigoUsuario());

        argumento.executeUpdate();

        return usuarioDTO;
    }
}
