package br.scontrol.model.dao;

import br.scontrol.model.dto.TurmaDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TurmaDAO extends TabelaDAO {

    // A linha da turma é compartilhada pelos dois tipos de vínculo.
    public boolean disponivel(int codigo) throws SQLException {
        try (PreparedStatement ps = getDatabase().getInstance().prepareStatement(
                "SELECT 1 FROM Turmas WHERE cod_turma = ? AND ativo = 1 FOR UPDATE")) {
            ps.setInt(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    /**
     * Seleciona turma através da chave primária
     * @param TurmaDTO - TurmaDTO com o atributo cod_turma preenchido
     * @return TurmaDTO - TurmaDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public TurmaDTO selecionar(TurmaDTO turmaDTO) throws SQLException {

        String sql = "SELECT cod_turma, turma, sigla_turma, ativo "
                + "FROM turmas WHERE cod_turma=?";

        PreparedStatement pStatement = getDatabase().getInstance().prepareStatement(sql);

        pStatement.setInt(1, turmaDTO.getCodigoTurma());

        ResultSet resultadoTurma = pStatement.executeQuery();

        if (resultadoTurma.next()) {
            turmaDTO = registroParaDTO(resultadoTurma);
        } else {
            turmaDTO = null;
        }

        return turmaDTO;
    }

     /**
     * Lista todas as turmas do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return List listaTurmas - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where) throws SQLException {

        List listaTurmas = new ArrayList();

        String sql = "SELECT cod_turma, turma, sigla_turma, ativo "
                + "FROM Turmas " + where + " ORDER BY turma";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaTurmas.add(registroParaDTO(lista));
        }

        return listaTurmas;
    }

     /**
     * Lista todas as turmas ativas do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return List listaTurmas - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    //Listar Turmas ativas em cadastro.relatório
    public List listarTurmas(String where) throws SQLException {

        List listaTurmas = new ArrayList();

        String sql = "SELECT cod_turma, turma, sigla_turma, ativo "
                + "FROM Turmas " + where + " where ativo = 1 ORDER BY turma";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaTurmas.add(registroParaDTO(lista));
        }

        return listaTurmas;
    }


     /**
     * Lista todas as turmas por professor do banco de dados
     * @param String - clausula where
     * @return List listaTurmas - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listarTurmaProfessor(String where) throws SQLException {

        List listaTurmas = new ArrayList();

        String sql = "Select t.cod_turma, t.turma, t.sigla_turma, t.ativo "
                + "from   turmas t, usuarios u, professores_turmas pt "
                + "where  u.cod_usuario = pt.usuario_fk and pt.turma_fk = t.cod_turma and "
                + "u.cod_usuario = " + where;


        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaTurmas.add(registroParaDTO(lista));
        }

        return listaTurmas;
    }

     /**
     * Transfere dados do registro para TurmaDTO
     * @param ResultSet - registro atual
     * @return TurmaDTO - objeto turma com os dados do registro
     */
    private TurmaDTO registroParaDTO(ResultSet resultadoTurma) {

        TurmaDTO turmaDTO = new TurmaDTO();
        try {
            turmaDTO.setCodigoTurma(resultadoTurma.getInt("cod_turma"));
            turmaDTO.setTurma(resultadoTurma.getString("turma"));
            turmaDTO.setSiglaTurma(resultadoTurma.getString("sigla_turma"));
            turmaDTO.setAtivo(resultadoTurma.getInt("ativo") == 0 ? false : true);
        } catch (SQLException ex) {
            Logger.getLogger(TurmaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return turmaDTO;
    }

    /**
     * Verifica a turma na tabela
     * @param TurmaDTO - resultadoTurma com todos os atributos preenchidos
     * @return TurmaDTO - TurmaDTO atualizado na tabela ou null caso não encontrado
     * @throws java.sql.SQLException
     */
    public TurmaDTO verificar(TurmaDTO turmaDTO) throws SQLException {

        String sql = "SELECT cod_turma, turma, sigla_turma, ativo "
                + "FROM turmas WHERE turma = ? AND cod_turma <> ?";

        PreparedStatement pStatement = getDatabase().getInstance().prepareStatement(sql);

        pStatement.setString(1, turmaDTO.getTurma());
        pStatement.setInt(2, turmaDTO.getCodigoTurma());

        ResultSet resultadoTurma = pStatement.executeQuery();

        if (resultadoTurma.next()) {
            turmaDTO = registroParaDTO(resultadoTurma);
        } else {
            turmaDTO = null;
        }

        return turmaDTO;
    }

     /**
     * Verifica se é uma turma nova ou uma atualização
     * @param TurmaDTO - chaveDTO com os atributos preenchidos
     * @return TurmaDTO
     * @throws java.sql.SQLException
     */
    public TurmaDTO gravar(TurmaDTO turmaDTO) throws SQLException {

        if (turmaDTO.getCodigoTurma() == -1) {
            turmaDTO = inserir(turmaDTO);
        } else {
            turmaDTO = atualizar(turmaDTO);
        }

        return turmaDTO;
    }

    /**
     * Insere uma nova turma na tabela
     * @param TurmaDTO - TurmaDTO com todos os atributos preenchidos
     * @return TurmaDTO - TurmaDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public TurmaDTO inserir(TurmaDTO turmaDTO) throws SQLException {

        String sql = "INSERT INTO Turmas (turma, sigla_turma, ativo) "
                + "VALUES (?, ?, ?)";

        PreparedStatement pStatement = getDatabase().getInstance().prepareStatement(sql);

        pStatement.setString(1, turmaDTO.getTurma());
        pStatement.setString(2, turmaDTO.getSiglaTurma());
        pStatement.setInt(3, turmaDTO.isAtivo() ? 1 : 0);

        pStatement.executeUpdate();

        turmaDTO.setCodigoTurma(selecionarUltimoCodigo());

        return turmaDTO;
    }

    /**
     * Seleciona o codigo da Última turma inserida na tabela
     * @return int - número do codigo da última turma inserida
     * @throws java.sql.SQLException
     */
    private int selecionarUltimoCodigo() throws SQLException {

        String sql = "SELECT last_insert_id() AS ultimo";
        ResultSet resultado = getDatabase().getInstance().createStatement().executeQuery(sql);
        int codigoCurso = -1;
        if (resultado.next()) {
            codigoCurso = resultado.getInt("ultimo");
        }
        return codigoCurso;
    }

    /**
     * Atualiza uma turma na tabela
     * @param TurmaDTO - TurmaDTO com todos os atributos preenchidos
     * @return TurmaDTO - TurmaDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    private TurmaDTO atualizar(TurmaDTO TurmaDTO) throws SQLException {

        String sql = "UPDATE Turmas SET "
                + " turma=?, sigla_turma=?, ativo=? WHERE cod_turma=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setString(1, TurmaDTO.getTurma());
        pstmt.setString(2, TurmaDTO.getSiglaTurma());
        pstmt.setInt(3, TurmaDTO.isAtivo() ? 1 : 0);
        pstmt.setInt(4, TurmaDTO.getCodigoTurma());

        pstmt.executeUpdate();

        return TurmaDTO;
    }

     /**
     * Atualiza uma turma ativa na tabela
     * @param TurmaDTO - TurmaDTO com todos os atributos preenchidos
     * @return TurmaDTO - TurmaDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    public void atualizar(Integer codigoTurma, int ativo) throws SQLException {
        String sql = "Update turmas set "
                + "ativo=? "
                + "where cod_turma=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, ativo);
        pstmt.setInt(2, codigoTurma);

        pstmt.executeUpdate();
    }

     /**
      * Exclui uma turma da tabela no banco de dados
      * @param int - código da turma a ser excluído
      * @return int - turmaDTO excluído da tabela
      * @throws java.sql.SQLException
     */
    public TurmaDTO excluir(TurmaDTO turmaDTO) throws SQLException {

        String sql = "DELETE FROM Turmas  "
                + " WHERE cod_turma=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, turmaDTO.getCodigoTurma());

        pstmt.executeUpdate();

        return turmaDTO;
    }
}
