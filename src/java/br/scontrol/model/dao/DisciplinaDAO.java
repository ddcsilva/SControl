package br.scontrol.model.dao;

import br.scontrol.model.dto.DisciplinaDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DisciplinaDAO extends TabelaDAO {

     /**
     * Seleciona disciplina através da chave primária
     * @param DisciplinaDTO - DisciplinaDTO com o atributo disciplina preenchido
     * @return DisciplinaDTO - DisciplinaDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public DisciplinaDTO selecionar(DisciplinaDTO DisciplinaDTO) throws SQLException {

        String sql = "SELECT cod_disciplina, disciplina, sigla, ativo "
                + "FROM Disciplinas WHERE cod_disciplina = ?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, DisciplinaDTO.getCodigoDisciplina());

        ResultSet resultadoDisciplina = argumento.executeQuery();

        if (resultadoDisciplina.next()) {
            DisciplinaDTO = registroParaDTO(resultadoDisciplina);
        } else {
            DisciplinaDTO = null;
        }

        return DisciplinaDTO;
    }

    /**
     * Verifica a data da chave na tabela
     * @param DisciplinaDTO - resultadoDisciplina com todos os atributos preenchidos
     * @return DisciplinaDTO - DisciplinaDTO atualizado na tabela ou null caso não encontrado
     * @throws java.sql.SQLException
     */
    public DisciplinaDTO verificar(DisciplinaDTO disciplinaDTO) throws SQLException {

        String sql = "SELECT cod_disciplina, disciplina, sigla, ativo "
                + "FROM Disciplinas WHERE disciplina = ? AND cod_disciplina <> ?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setString(1, disciplinaDTO.getDisciplina());
        argumento.setInt(2, disciplinaDTO.getCodigoDisciplina());

        ResultSet resultadoDisciplina = argumento.executeQuery();

        if (resultadoDisciplina.next()) {
            disciplinaDTO = registroParaDTO(resultadoDisciplina);
        } else {
            disciplinaDTO = null;
        }

        return disciplinaDTO;
    }

     /**
     * Lista todas as disciplinas do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return List listaDisciplinas - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where) throws SQLException {

        List listaDisciplinas = new ArrayList();

        String sql = "SELECT cod_disciplina, disciplina, sigla, ativo "
                + "FROM Disciplinas " + where + " ORDER BY disciplina";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaDisciplinas.add(registroParaDTO(lista));
        }

        return listaDisciplinas;
    }

    /**
     * Lista todas as disciplinas ativas do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return List listaDisciplinas - retorna os dados do registro
     * @throws java.sql.SQLException
     *
     */
     public List listarDisciplinas(String where) throws SQLException {

        List listaDisciplinas = new ArrayList();

        String sql = "SELECT cod_disciplina, disciplina, sigla, ativo "
                + "FROM Disciplinas " + where + " where ativo = 1 ORDER BY disciplina";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaDisciplinas.add(registroParaDTO(lista));
        }

        return listaDisciplinas;
    }

     /**
     * Lista todas as disciplinas ativas por curso ativo do banco de dados
     * @param String - clausula where
      * @return List listaCursoDisciplinas - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listarDisciplinasCurso(String where) throws SQLException {

        List listaCursoDisciplinas = new ArrayList();

        String sql = " Select t.cod_disciplina, t.disciplina, t.sigla, t.ativo, u.ativo " +
                " from   disciplinas t, cursos u, cursos_disciplinas pt " +
                " where  u.cod_curso = pt.curso_fk and pt.disciplina_fk = t.cod_disciplina and t.ativo = 1 and u.ativo = 1";


        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaCursoDisciplinas.add(registroParaDTO(lista));
        }

        return listaCursoDisciplinas;
    }

    /**
     * Transfere dados do registro para o DisciplinaDTO
     * @param ResultSet - registro atual
     * @return disciplinaDTO - objeto disciplina com os dados do registro
     *
     */
    private DisciplinaDTO registroParaDTO(ResultSet resultadoDisciplina) {

        DisciplinaDTO disciplinaDTO = new DisciplinaDTO();
        try {
            disciplinaDTO.setCodigoDisciplina(resultadoDisciplina.getInt("cod_disciplina"));
            disciplinaDTO.setDisciplina(resultadoDisciplina.getString("disciplina"));
            disciplinaDTO.setSiglaDisciplina(resultadoDisciplina.getString("sigla"));
            disciplinaDTO.setAtivo(resultadoDisciplina.getInt("ativo") == 0 ? false : true);
        } catch (SQLException ex) {
            Logger.getLogger(DisciplinaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return disciplinaDTO;
    }

    /**
     * Verifica se é uma disciplina nova ou uma atualização
     * @param DisciplinaDTO - disciplinaDTO com os atributos preenchidos
     * @return DisciplinaDTO
     * @throws java.sql.SQLException
     */
    public DisciplinaDTO gravar(DisciplinaDTO DisciplinaDTO) throws SQLException {

        if (DisciplinaDTO.getCodigoDisciplina() == -1) {
            DisciplinaDTO = inserir(DisciplinaDTO);
        } else {
            DisciplinaDTO = atualizar(DisciplinaDTO);
        }

        return DisciplinaDTO;
    }

    /**
     * Insere uma nova disciplina na tabela
     * @param DisciplinaDTO - DisciplinaDTO com todos os atributos preenchidos
     * @return DisciplinaDTO - DisciplinaDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public DisciplinaDTO inserir(DisciplinaDTO disciplinaDTO) throws SQLException {

        String sql = "INSERT INTO Disciplinas (disciplina, sigla, ativo) "
                + "VALUES (?, ?, ?)";

        PreparedStatement pStatement = getDatabase().getInstance().prepareStatement(sql);

        pStatement.setString(1, disciplinaDTO.getDisciplina());
        pStatement.setString(2, disciplinaDTO.getSiglaDisciplina());
        pStatement.setInt(3, disciplinaDTO.isAtivo() ? 1 : 0);

        pStatement.executeUpdate();

        disciplinaDTO.setCodigoDisciplina(selecionarUltimoCodigo());

        return disciplinaDTO;
    }

    /**
     * Seleciona o codigo da Última disciplina inserida na tabela
     * @return int - número do codigo da última chave inserida
     * @throws java.sql.SQLException
     */
    private int selecionarUltimoCodigo() throws SQLException {

        String sql = "SELECT last_insert_id() AS ultimo";
        ResultSet resultado = getDatabase().getInstance().createStatement().executeQuery(sql);
        int codigoDisciplina = -1;
        if (resultado.next()) {
            codigoDisciplina = resultado.getInt("ultimo");
        }
        return codigoDisciplina;
    }

    /**
     * Atualiza uma disciplina na tabela
     * @param DisciplinaDTO - DisciplinaDTO com todos os atributos preenchidos
     * @return DisciplinaDTO - disciplinaDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    private DisciplinaDTO atualizar(DisciplinaDTO DisciplinaDTO) throws SQLException {

        String sql = "UPDATE Disciplinas SET "
                + " disciplina=?, sigla=?, ativo=? WHERE cod_disciplina=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setString(1, DisciplinaDTO.getDisciplina());
        pstmt.setString(2, DisciplinaDTO.getSiglaDisciplina());
        pstmt.setInt(3, DisciplinaDTO.isAtivo() ? 1 : 0);
        pstmt.setInt(4, DisciplinaDTO.getCodigoDisciplina());

        pstmt.executeUpdate();

        return DisciplinaDTO;
    }

     /**
     * Atualiza uma disciplina ativa na tabela
     * @param int - codigoDisciplina com todos os atributos preenchidos
     * @ param int - ativo
     * @throws java.sql.SQLException
     */
    public void atualizar(Integer codigoDisciplina, int ativo) throws SQLException {
        String sql = "Update disciplinas set "
                + "ativo=? "
                + "where cod_disciplina=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, ativo);
        pstmt.setInt(2, codigoDisciplina);

        pstmt.executeUpdate();
    }

    /**
      * Exclui uma disciplina da tabela
      * @param int - código da disciplina a ser excluído
      * @return int - DisciplinaDTO excluído da tabela
      * @throws java.sql.SQLException
     */
    public DisciplinaDTO excluir(DisciplinaDTO DisciplinaDTO) throws SQLException {

        String sql = "DELETE FROM Disciplinas  "
                + " WHERE cod_disciplina=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, DisciplinaDTO.getCodigoDisciplina());

        pstmt.executeUpdate();

        return DisciplinaDTO;
    }
}
