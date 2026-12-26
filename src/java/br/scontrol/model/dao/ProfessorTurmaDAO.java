package br.scontrol.model.dao;

import br.scontrol.model.dto.ProfessorTurmaDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ProfessorTurmaDAO extends TabelaDAO {

    /** Creates a new instance of ProfessorTurmaDAO
        @param int - clausula order by
        @return List - lista de objetos professorTurmaDTO
        @throws java.sql.SQLException
     */
    public List listar() throws SQLException {
        return listar("", "ORDER BY cod_professores_turmas");
    }

    /**
     * Seleciona professorturma através da chave primária
     * @param ProfessorTurmaDTO - ProfessorTurmaDTO com o atributo cod_professores_turmas preenchido
     * @return ProfessorTurmaDTO - ProfessorTurmaDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public ProfessorTurmaDTO selecionar(ProfessorTurmaDTO professorTurmaDTO) throws SQLException {

        String sql = "Select p.cod_professores_turmas, u.nome, t.turma from Professores_turmas p "
                + " inner join Usuarios u on p.usuario_fk = u.cod_usuario "
                + " inner join Turmas t on p.turma_fk = t.cod_turma where p.cod_professores_turmas = ? and u.ativo = 1";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, professorTurmaDTO.getCodigoProfessorTurma());

        ResultSet resultadoProfessorTurma = argumento.executeQuery();

        if (resultadoProfessorTurma.next()) {
            professorTurmaDTO = registroParaDTO(resultadoProfessorTurma);
        } else {
            professorTurmaDTO = null;
        }

        return professorTurmaDTO;
    }

    /**
     * Verifica professorTurma na tabela
     * @param ProfessorTurmaDTO - resultadoProfessorTurma com todos os atributos preenchidos
     * @return ProfessorTurmaDTO - ProfessorTurmaDTO atualizado na tabela ou null caso não encontrado
     * @throws java.sql.SQLException
     */
    public ProfessorTurmaDTO verificar(ProfessorTurmaDTO professorTurmaDTO) throws SQLException {

        String sql = "Select p.cod_professores_turmas, p.usuario_fk, p.turma_fk, u.nome, u.ativo, t.turma from Professores_turmas p "
                + " inner join Usuarios u on p.usuario_fk = u.cod_usuario "
                + " inner join Turmas t on p.turma_fk = t.cod_turma where p.usuario_fk = ? and p.turma_fk = ?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, professorTurmaDTO.getUsuarioDTO().getCodigoUsuario());
        argumento.setInt(2, professorTurmaDTO.getTurmaDTO().getCodigoTurma());

        ResultSet resultadoProfessorTurma = argumento.executeQuery();

        if (resultadoProfessorTurma.next()) {
            professorTurmaDTO = registroParaDTO(resultadoProfessorTurma);
        } else {
            professorTurmaDTO = null;
        }

        return professorTurmaDTO;
    }

    /**
     * Lista todos os professores_turmas do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return List listaProfessor - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where, String orderBy) throws SQLException {

        List listaProfessor = new ArrayList();

        String sql = "Select p.cod_professores_turmas, u.nome, u.ativo, t.turma from Professores_turmas p "
                + "inner join Usuarios u on p.usuario_fk = u.cod_usuario "
                + "inner join Turmas t on p.turma_fk = t.cod_turma where (? IS NULL OR cod_usuario = ?) and u.ativo = 1 " + orderBy;

        PreparedStatement consulta = getDatabase().getInstance().prepareStatement(sql);
        Integer codigo = "".equals(where) ? null : Integer.valueOf(where);
        consulta.setObject(1, codigo);
        consulta.setObject(2, codigo);
        ResultSet lista = consulta.executeQuery();

        while (lista.next()) {
            listaProfessor.add(registroParaDTO(lista));
        }

        return listaProfessor;
    }

    /**
     * Transfere dados do registro para ProfessorTurmaDTO
     * @param ResultSet - registro atual
     * @return ProfessorTurmaDTO - objeto professorTurmaDTO com os dados do registro
     */
    private ProfessorTurmaDTO registroParaDTO(ResultSet resultadoProfessorTurma) {

        ProfessorTurmaDTO professorTurmaDTO = new ProfessorTurmaDTO(); // instanciar um objeto ProfessorTurmaDTO
        try {
            professorTurmaDTO.setCodigoProfessorTurma(resultadoProfessorTurma.getInt("cod_professores_turmas"));// pega informação do campo da tabela
            professorTurmaDTO.getUsuarioDTO().setNome(resultadoProfessorTurma.getString("nome"));
            professorTurmaDTO.getTurmaDTO().setTurma(resultadoProfessorTurma.getString("turma"));
        } catch (SQLException ex) {
            Logger.getLogger(ProfessorTurmaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        // TODO preenche
        return professorTurmaDTO;
    }

    /**
     * Verifica se é um professorTurma novo ou uma atualização
     * @param ProfessorTurmaDTO - ProfessorTurmaDTO com os atributos preenchidos
     * @return ProfessorTurmaDTO
     * @throws java.sql.SQLException
     */
    public ProfessorTurmaDTO gravar(ProfessorTurmaDTO professorTurmaDTO) throws SQLException {

        if (professorTurmaDTO.getCodigoProfessorTurma() == -1) {
            professorTurmaDTO = inserir(professorTurmaDTO);
        } else {
            professorTurmaDTO = atualizar(professorTurmaDTO);
        }

        return professorTurmaDTO;
    }

     /**
     * Insere um novo professotTurma na tabela
     * @param ProfessorTurmaDTO - ProfessorTurmaDTO com todos os atributos preenchidos
     * @return ProfessorTurmaDTO - ProfessorTurmaDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public ProfessorTurmaDTO inserir(ProfessorTurmaDTO professorTurmaDTO) throws SQLException {

        String sql = "INSERT INTO Professores_turmas (usuario_fk, turma_fk) "
                + "VALUES (?, ?)";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, professorTurmaDTO.getUsuarioDTO().getCodigoUsuario());
        argumento.setInt(2, professorTurmaDTO.getTurmaDTO().getCodigoTurma());

        argumento.executeUpdate();

        professorTurmaDTO.setCodigoProfessorTurma(selecionarUltimoCodigo());

        return professorTurmaDTO;
    }

     /**
     * Seleciona o codigo do Último professorTurma inserida na tabela
     * @return int - número do codigo do último professorTurma inserido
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
     * Atualiza um professorTurma na tabela
     * @param ProfessorTurmaDTO - ProfessorTurmaDTO com todos os atributos preenchidos
     * @return ProfessorTurmaDTO - ProfessorTurmaDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    private ProfessorTurmaDTO atualizar(ProfessorTurmaDTO professorTurmaDTO) throws SQLException {

        String sql = "UPDATE Professores_turmas SET usuario_fk=?, turma_fk=? WHERE cod_professores_turmas=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, professorTurmaDTO.getUsuarioDTO().getCodigoUsuario());
        argumento.setInt(2, professorTurmaDTO.getTurmaDTO().getCodigoTurma());
        argumento.setInt(3, professorTurmaDTO.getCodigoProfessorTurma());

        argumento.executeUpdate();

        return professorTurmaDTO;
    }

    /**
     * Exclui um professorTurma da tabela no banco de dados
     * @param int - código do professorturma a ser excluído
     * @return int - professorTurmaDTO excluído da tabela
     * @throws java.sql.SQLException
     */
    public ProfessorTurmaDTO excluir(ProfessorTurmaDTO professorTurmaDTO) throws SQLException {

        String sql = "DELETE FROM Professores_Turmas  "
                + " WHERE cod_professores_turmas=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, professorTurmaDTO.getCodigoProfessorTurma());

        argumento.executeUpdate();

        return professorTurmaDTO;
    }
}
