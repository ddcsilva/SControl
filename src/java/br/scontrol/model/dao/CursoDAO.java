package br.scontrol.model.dao;

import br.scontrol.model.dto.CursoDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CursoDAO extends TabelaDAO {

     /**
     * Seleciona curso através da chave primária
     * @param CursoDTO - CursoDTO com o atributo curso preenchido
     * @return CursoDTO - CursoDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public CursoDTO selecionar(CursoDTO cursoDTO) throws SQLException {

        String sql = "SELECT cod_curso, curso, duracao_curso, modalidade_curso, ativo "
                + "FROM Cursos WHERE cod_curso = ?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, cursoDTO.getCodigoCurso());

        ResultSet resultadoCurso = argumento.executeQuery();

        if (resultadoCurso.next()) {
            cursoDTO = registroParaDTO(resultadoCurso);
        } else {
            cursoDTO = null;
        }

        return cursoDTO;
    }

     /**
     * Verifica curso na tabela
     * @param CursoDTO - resultadoCurso com todos os atributos preenchidos
     * @return CursoDTO - cursoDTO ou null caso não encontrado
     * @throws java.sql.SQLException
     */
    public CursoDTO verificar(CursoDTO cursoDTO) throws SQLException {

        String sql = "SELECT cod_curso, curso, duracao_curso, modalidade_curso, ativo "
                + "FROM Cursos WHERE curso = ? AND cod_curso <> ?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setString(1, cursoDTO.getCurso());
        argumento.setInt(2, cursoDTO.getCodigoCurso());

        ResultSet resultadoCurso = argumento.executeQuery();

        if (resultadoCurso.next()) {
            cursoDTO = registroParaDTO(resultadoCurso);
        } else {
            cursoDTO = null;
        }

        return cursoDTO;
    }

    /**
     * Lista todos os cursos do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return List listaCursos - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where) throws SQLException {

        List listaCursos = new ArrayList();

        String sql = "SELECT cod_curso, curso, duracao_curso, modalidade_curso, ativo "
                + "FROM Cursos " + where + " ORDER BY curso";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaCursos.add(registroParaDTO(lista));
        }

        return listaCursos;
    }

    /**
     * Lista todos os cursos ativos do banco de dados
     * @param String - clausula where
     * @return List listaCursos - retorna os dados do registro
     * @throws java.sql.SQLException
     */
     public List listarCursos(String where) throws SQLException {

        List listaCursos = new ArrayList();

        String sql = "Select cod_curso, curso, duracao_curso, modalidade_curso, "
                + "ativo from Cursos where ativo = 1 " + where + " order by curso";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaCursos.add(registroParaDTO(lista));
        }

        return listaCursos;
    }

     /**
     * Lista todos os cursos e disciplinas ativos do banco de dados
     * @param String - clausula where
     * @return List listaDisciplinas - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listarDisciplinasCurso(String disciplina) throws SQLException {

        List listaDisciplinas = new ArrayList();

        String sql = "Select cr.cod_curso, cr.curso, cr.duracao_curso, cr.modalidade_curso, cr.ativo"
                + " from Cursos cr, Cursos_disciplinas cd, disciplinas d where cr.ativo = 1 and"
                + " cr.cod_curso = cd.curso_fk and"
                + " d.cod_disciplina = " + disciplina + " and"
                + " d.cod_disciplina = cd.disciplina_fk";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaDisciplinas.add(registroParaDTO(lista));
        }

        return listaDisciplinas;
    }

    /**
     * Transfere dados do registro para o CursoDTO
     * @param ResultSet - registro atual
     * @return CursoDTO - objeto curso com os dados do registro
     */
    private CursoDTO registroParaDTO(ResultSet resultadoCurso) {

        CursoDTO cursoDTO = new CursoDTO();

        try {
            cursoDTO.setCodigoCurso(resultadoCurso.getInt("Cod_curso"));
            cursoDTO.setCurso(resultadoCurso.getString("Curso"));
            cursoDTO.setDuracaoCurso(resultadoCurso.getString("Duracao_Curso"));
            cursoDTO.setModalidadeCurso(resultadoCurso.getString("Modalidade_Curso"));
            cursoDTO.setAtivo(resultadoCurso.getInt("Ativo") == 0 ? false : true);
        } catch (SQLException ex) {
            Logger.getLogger(CursoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return cursoDTO;
    }

    /**
     * Verifica se é um curso novo ou uma atualização
     * @param CursoDTO - cursoDTO com os atributos preenchidos
     * @return cursoDTO
     * @throws java.sql.SQLException
     */
    public CursoDTO gravar(CursoDTO cursoDTO) throws SQLException {

        if (cursoDTO.getCodigoCurso() == -1) {
            cursoDTO = inserir(cursoDTO);
        } else {
            cursoDTO = atualizar(cursoDTO);
        }

        return cursoDTO;
    }

    /**
     * Insere um novo curso na tabela
     * @param CursoDTO - CursoDTO com todos os atributos preenchidos
     * @return CursoDTO - CursoDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public CursoDTO inserir(CursoDTO cursoDTO) throws SQLException {

        String sql = "INSERT INTO Cursos (curso, duracao_curso, modalidade_curso, ativo) "
                + " VALUES(?,?,?,?);";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setString(1, cursoDTO.getCurso());
        argumento.setString(2, cursoDTO.getDuracaoCurso());
        argumento.setString(3, cursoDTO.getModalidadeCurso());
        argumento.setInt(4, cursoDTO.isAtivo() ? 1 : 0);

        argumento.executeUpdate();

        cursoDTO.setCodigoCurso(selecionarUltimoCodigo());

        return cursoDTO;
    }

    /**
     * Seleciona o codigo do Último curso inserido na tabela
     * @return int - número do codigo do último curso inserido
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
     * Atualiza um curso na tabela
     * @param CursoDTO - CursoDTO com todos os atributos preenchidos
     * @return CursoDTO - CursoDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    private CursoDTO atualizar(CursoDTO cursoDTO) throws SQLException {

         String sql = "UPDATE Cursos SET "
                + " curso=?, duracao_curso=?, modalidade_curso=?, ativo=? WHERE cod_curso=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setString(1, cursoDTO.getCurso());
        argumento.setString(2, cursoDTO.getDuracaoCurso());
        argumento.setString(3, cursoDTO.getModalidadeCurso());
        argumento.setInt(4, cursoDTO.isAtivo() ? 1 : 0);
        argumento.setInt(5, cursoDTO.getCodigoCurso());

        argumento.executeUpdate();

        return cursoDTO;
    }

    /**
     * Atualiza um curso ativo na tabela
     * @param CursoDTO - CursoDTO com todos os atributos preenchidos
     * @return CursoDTO - CursoDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    public void atualizar(Integer codigoCurso, int ativo) throws SQLException {
        String sql = "Update cursos set "
                + "ativo=? "
                + "where cod_curso=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, ativo);
        pstmt.setInt(2, codigoCurso);

        pstmt.executeUpdate();
    }

    /**
     * Exclui um curso da tabela
     * @param int - código do curso a ser excluído
     * @return int - cursoDTO excluído da tabela
     * @throws java.sql.SQLException
     */
    public CursoDTO excluir(CursoDTO cursoDTO) throws SQLException {

        String sql = "DELETE FROM Cursos  "
                + " WHERE cod_curso=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, cursoDTO.getCodigoCurso());

        pstmt.executeUpdate();

        return cursoDTO;
    }
}
