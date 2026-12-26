package br.scontrol.model.dao;

import br.scontrol.model.dto.AlunoTurmaDTO;
import br.scontrol.model.dto.TurmaDTO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AlunoTurmaDAO extends TabelaDAO {
    /** Confere e bloqueia a matrícula até o fim do lançamento. */
    public void confirmarMatricula(int aluno, int turma) throws SQLException {
        String sql = "SELECT 1 FROM Alunos_Turmas a JOIN Usuarios u ON u.cod_usuario = a.usuario_fk "
                + "WHERE a.usuario_fk = ? AND a.turma_fk = ? AND u.tipo = 3 AND u.ativo = 1 FOR UPDATE";
        try (PreparedStatement ps = getDatabase().getInstance().prepareStatement(sql)) {
            ps.setInt(1, aluno);
            ps.setInt(2, turma);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new IllegalArgumentException("Matrícula inválida.");
            }
        }
    }


     /** Creates a new instance of AlunoTurmaDAO
        @param int - clausula order by
        @return List - lista de objetos alunoTurmaDTO
        @throws java.sql.SQLException
    */
    public List listar() throws SQLException {
        return listar("", "ORDER BY cod_alunos_turmas");
    }

     /**
     * Seleciona alunoturma através da chave primária
     * @param AlunoTurmaDTO - alunoTurmaDTO com o atributo cod_alunos_turmas preenchido
     * @return AlunoTurmaDTO - alunoTurmaDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public AlunoTurmaDTO selecionar(AlunoTurmaDTO alunoTurmaDTO) throws SQLException {

        String sql = "Select a.cod_alunos_turmas, u.nome, u.ativo, t.turma from Alunos_turmas a "
                + "inner join Usuarios u on a.usuario_fk = u.cod_usuario "
                + "inner join Turmas t on a.turma_fk = t.cod_turma where a.cod_alunos_turmas = ? and u.ativo = 1";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, alunoTurmaDTO.getCodigoAlunoTurma());

        ResultSet resultadoAluno = argumento.executeQuery();

        if (resultadoAluno.next()) {
            alunoTurmaDTO = registroParaDTO(resultadoAluno);
        } else {
            alunoTurmaDTO = null;
        }

        return alunoTurmaDTO;
    }

     /**
     * Seleciona alunoTurmaDTO através da chave primária
     * @param AlunoTurmaDTO - AlunoTurmaDTO com o atributo cod_alunos_turmas preenchido
     * @return alunoTurmaDTO - alunoTurmaDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     */
    public AlunoTurmaDTO selecionarLazyAttributes(AlunoTurmaDTO alunoTurmaDTO) throws SQLException {

        String sql = "Select  a.cod_alunos_turmas," +
                "u.cod_usuario, u.usuario, u.senha, u.nome, u.matricula, u.tipo, u.ativo," +
                "t.cod_turma, t.turma, t.sigla_turma, t.ativo " +
                "from Alunos_turmas a inner join Usuarios u on a.usuario_fk = u.cod_usuario" +
                " inner join Turmas t on a.turma_fk = t.cod_turma where a.cod_alunos_turmas = ? and u.ativo = 1";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, alunoTurmaDTO.getCodigoAlunoTurma());

        ResultSet resultadoAluno = argumento.executeQuery();

        if (resultadoAluno.next()) {
            alunoTurmaDTO = registroLazyParaDTO(resultadoAluno);
        } else {
            alunoTurmaDTO = null;
        }

        return alunoTurmaDTO;
    }

     /**
     * Seleciona dados do alunoturma através da chave primária
     * @param List - lista de objetos alunoTurmaDTO
     * @return int alunoTurmas - objeto resultadoAluno com os dados do registro
     * @throws java.sql.SQLException
     */
    public List selecionarLazyAttributes(int codigo) throws SQLException {
        List alunoTurmas = new ArrayList();

        String sql = "Select  a.cod_alunos_turmas," +
                "u.cod_usuario, u.usuario, u.senha, u.nome, u.matricula, u.tipo, u.ativo," +
                "t.cod_turma, t.turma, t.sigla_turma, t.ativo " +
                "from Alunos_turmas a inner join Usuarios u on a.usuario_fk = u.cod_usuario" +
                " inner join Turmas t on a.turma_fk = t.cod_turma where t.cod_turma = ? and u.ativo = 1 order by u.nome ";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, codigo);

        ResultSet resultadoAluno = argumento.executeQuery();

        while(resultadoAluno.next()){
            AlunoTurmaDTO aluno = new AlunoTurmaDTO();
            aluno = registroLazyParaDTO(resultadoAluno);
            alunoTurmas.add(aluno) ;
        }

        return alunoTurmas;
    }

    /**
     * Lista todas as turmas e alunos do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return List listaAluno - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where, String orderBy) throws SQLException {

        List listaAluno = new ArrayList();

        String sql = "Select a.cod_alunos_turmas, u.nome, u.ativo, t.turma from Alunos_turmas a "
                + "inner join Usuarios u on a.usuario_fk = u.cod_usuario "
                + "inner join Turmas t on a.turma_fk = t.cod_turma where (? IS NULL OR cod_usuario = ?) and u.ativo = 1 " + orderBy;

        PreparedStatement consulta = getDatabase().getInstance().prepareStatement(sql);
        Integer codigo = "".equals(where) ? null : Integer.valueOf(where);
        consulta.setObject(1, codigo);
        consulta.setObject(2, codigo);
        ResultSet lista = consulta.executeQuery();

        while (lista.next()) {
            listaAluno.add(registroParaDTO(lista));
        }

        return listaAluno;
    }

    /**
     * Transfere dados do registro para o AlunoTurmaDTO
     * @param ResultSet - registro atual
     * @return AlunoTurmaDTO - objeto alunoturmaDTO com os dados do registro
     */
    private AlunoTurmaDTO registroParaDTO(ResultSet resultadoAlunoTurma) {

        AlunoTurmaDTO alunoTurmaDTO = new AlunoTurmaDTO(); // instanciar um objeto AlunoTurmaDTO
        try {
            alunoTurmaDTO.setCodigoAlunoTurma(resultadoAlunoTurma.getInt("cod_alunos_turmas"));// pega informação do campo da tabela
            alunoTurmaDTO.getUsuarioDTO().setNome(resultadoAlunoTurma.getString("nome"));
            alunoTurmaDTO.getTurmaDTO().setTurma(resultadoAlunoTurma.getString("turma"));
        } catch (SQLException ex) {
            Logger.getLogger(AlunoTurmaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        // TODO preenche 
        return alunoTurmaDTO;
    }

     /**
     * Transfere dados do registro para o AlunoTurmaDTO
     * @param ResultSet - registro atual
     * @return AlunoTurmaDTO - objeto alunoturmaDTO com os dados do registro
     */
    private AlunoTurmaDTO registroLazyParaDTO(ResultSet resultadoAlunoTurma) {

        AlunoTurmaDTO alunoTurmaDTO = new AlunoTurmaDTO();
        UsuarioDTO usuarioDTO = new UsuarioDTO();
        TurmaDTO turmaDTO = new TurmaDTO();
        try {
            alunoTurmaDTO.setCodigoAlunoTurma(resultadoAlunoTurma.getInt("a.cod_alunos_turmas"));

            usuarioDTO.setCodigoUsuario(resultadoAlunoTurma.getInt("u.cod_usuario"));
            usuarioDTO.setUsuario(resultadoAlunoTurma.getString("u.usuario"));
            usuarioDTO.setSenha(resultadoAlunoTurma.getString("u.senha"));
            usuarioDTO.setNome(resultadoAlunoTurma.getString("u.nome"));
            usuarioDTO.setMatricula(resultadoAlunoTurma.getString("u.matricula"));
            usuarioDTO.setTipoUsuario(resultadoAlunoTurma.getInt("u.tipo"));
            usuarioDTO.setAtivo((resultadoAlunoTurma.getString("u.ativo").equals("1")?true:false));

            alunoTurmaDTO.setUsuarioDTO(usuarioDTO);

            turmaDTO.setCodigoTurma(resultadoAlunoTurma.getInt("t.cod_turma"));
            turmaDTO.setTurma(resultadoAlunoTurma.getString("t.turma"));
            turmaDTO.setSiglaTurma(resultadoAlunoTurma.getString("t.sigla_turma"));
            turmaDTO.setAtivo((resultadoAlunoTurma.getString("t.ativo").equals("1")?true:false));

            alunoTurmaDTO.setUsuarioDTO(usuarioDTO);
        } catch (SQLException ex) {
            Logger.getLogger(AlunoTurmaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return alunoTurmaDTO;
    }

     /**
     * Verifica alunoturma na tabela
     * @param AlunoTurmaDTO - resultadoAlunoTurma com todos os atributos preenchidos
     * @return AlunoTurmaDTO - alunoTurmaDTO atualizado na tabela ou null caso não encontrado
     * @throws java.sql.SQLException
     */
    public AlunoTurmaDTO verificar(AlunoTurmaDTO alunoTurmaDTO) throws SQLException {

        String sql = "Select a.cod_alunos_turmas, u.nome, u.ativo, t.turma from Alunos_turmas a "
                + "inner join Usuarios u on a.usuario_fk = u.cod_usuario "
                + "inner join Turmas t on a.turma_fk = t.cod_turma where a.usuario_fk =? and a.turma_fk = ? ";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, alunoTurmaDTO.getUsuarioDTO().getCodigoUsuario());
        argumento.setInt(2, alunoTurmaDTO.getTurmaDTO().getCodigoTurma());

        ResultSet resultadoAlunoTurma = argumento.executeQuery();

        if (resultadoAlunoTurma.next()) {
            alunoTurmaDTO = registroParaDTO(resultadoAlunoTurma);
        } else {
            alunoTurmaDTO = null;
        }

        return alunoTurmaDTO;
    }

     /**
     * Verifica se é um alunoturma novo ou uma atualização
     * @param AlunoTurmaDTO - alunoTurmaDTO com os atributos preenchidos
     * @return alunoTurmaDTO
     * @throws java.sql.SQLException
     */
    public AlunoTurmaDTO gravar(AlunoTurmaDTO alunoTurmaDTO) throws SQLException {

        if (alunoTurmaDTO.getCodigoAlunoTurma() == -1) {
            alunoTurmaDTO = inserir(alunoTurmaDTO);
        } else {
            alunoTurmaDTO = atualizar(alunoTurmaDTO);
        }

        return alunoTurmaDTO;
    }

     /**
     * Insere um novo alunoturma na tabela
     * @param AlunoTurmaDTO - alunoTurmaDTO com todos os atributos preenchidos
     * @return AlunoTurmaDTO - alunoTurmaDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public AlunoTurmaDTO inserir(AlunoTurmaDTO alunoTurmaDTO) throws SQLException {

        String sql = "INSERT INTO Alunos_Turmas (usuario_fk, turma_fk) "
                + "VALUES (?, ?)";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, alunoTurmaDTO.getUsuarioDTO().getCodigoUsuario());
        argumento.setInt(2, alunoTurmaDTO.getTurmaDTO().getCodigoTurma());

        argumento.executeUpdate();

        alunoTurmaDTO.setCodigoAlunoTurma(selecionarUltimoCodigo()); // captura codigo gerado

        return alunoTurmaDTO;
    }

    /**
     * Seleciona o codigo do Último alunoturma inserido na tabela
     * @return int - número do codigo do último alunoturma inserido
     * @throws java.sql.SQLException
     */
    private int selecionarUltimoCodigo() throws SQLException {

        String sql = "SELECT last_insert_id() AS ultimo";

        ResultSet resultado = getDatabase().getInstance().createStatement().executeQuery(sql);

        int codigoAlunoTurma = -1;
        if (resultado.next()) {
            codigoAlunoTurma = resultado.getInt("ultimo");
        }
        return codigoAlunoTurma;
    }

    /**
     * Atualiza um alunoturma na tabela
     * @param AlunoTurmaDTO - AlunoTurmaDTO com todos os atributos preenchidos
     * @return AlunoTurmaDTO - AlunoTurmaDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    private AlunoTurmaDTO atualizar(AlunoTurmaDTO alunoTurmaDTO) throws SQLException {

        String sql = "UPDATE Alunos_Turmas SET usuario_fk=?, turma_fk=? WHERE cod_alunos_turmas=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, alunoTurmaDTO.getUsuarioDTO().getCodigoUsuario());
        argumento.setInt(2, alunoTurmaDTO.getTurmaDTO().getCodigoTurma());
        argumento.setInt(3, alunoTurmaDTO.getCodigoAlunoTurma());

        argumento.executeUpdate();

        return alunoTurmaDTO;
    }

     /**
      * Exclui um alunoturma da tabela
      * @param int - código do alunoturma a ser excluído
      * @return int - alunoTurmaDTO excluído da tabela
      * @throws java.sql.SQLException
     */
    public AlunoTurmaDTO excluir(AlunoTurmaDTO alunoTurmaDTO) throws SQLException {

        String sql = "DELETE FROM Alunos_Turmas  "
                + " WHERE cod_alunos_turmas=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, alunoTurmaDTO.getCodigoAlunoTurma());

        argumento.executeUpdate();

        return alunoTurmaDTO;
    }
}
