package br.scontrol.model.dao;

import br.scontrol.model.dto.CursoDTO;
import br.scontrol.model.dto.CursoDisciplinaDTO;
import br.scontrol.model.dto.DisciplinaDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CursoDisciplinaDAO extends TabelaDAO {
    public boolean vinculada(int curso, int disciplina) throws SQLException {
        String sql = "SELECT 1 FROM Cursos_Disciplinas cd "
                + "JOIN Cursos c ON c.cod_curso = cd.curso_fk "
                + "JOIN Disciplinas d ON d.cod_disciplina = cd.disciplina_fk "
                + "WHERE cd.curso_fk = ? AND cd.disciplina_fk = ? AND c.ativo = 1 AND d.ativo = 1";
        try (PreparedStatement ps = getDatabase().getInstance().prepareStatement(sql)) {
            ps.setInt(1, curso);
            ps.setInt(2, disciplina);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean disponivel(CursoDisciplinaDTO vinculo) throws SQLException {
        String sql = "SELECT 1 FROM Cursos c, Disciplinas d WHERE c.cod_curso=? "
                + "AND d.cod_disciplina=? AND c.ativo=1 AND d.ativo=1 FOR UPDATE";
        try (PreparedStatement ps = getDatabase().getInstance().prepareStatement(sql)) {
            ps.setInt(1, vinculo.getCursoDTO().getCodigoCurso());
            ps.setInt(2, vinculo.getDisciplinaDTO().getCodigoDisciplina());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean existe(CursoDisciplinaDTO vinculo) throws SQLException {
        String sql = "SELECT 1 FROM Cursos_disciplinas WHERE curso_fk=? AND disciplina_fk=? AND cod_cursos_disciplinas<>?";
        try (PreparedStatement ps = getDatabase().getInstance().prepareStatement(sql)) {
            ps.setInt(1, vinculo.getCursoDTO().getCodigoCurso());
            ps.setInt(2, vinculo.getDisciplinaDTO().getCodigoDisciplina());
            ps.setInt(3, vinculo.getCodigoCursoDisciplina());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }


    /** Creates a new instance of CursoDisciplinaDTO
        @param int - clausula order by
        @return List - lista de objetos cursoDisciplinaDTO
        @throws java.sql.SQLException
    */
    public List listar() throws SQLException {
        return listar("", "ORDER BY cod_cursos_disciplinas");
    }

     /**
     * Seleciona cursodisciplina através da chave primária
     * @param CursoDisciplinaDTO - cursoDisciplinaDTO com o atributo cod_curso preenchido
     * @return CursoDisciplinaDTO - cursoDisciplinaDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public CursoDisciplinaDTO selecionar(CursoDisciplinaDTO cursoDisciplinaDTO) throws SQLException {

        String sql = "Select cd.cod_cursos_disciplinas, cr.curso, d.disciplina from Cursos_disciplinas cd "
                + " inner join Cursos cr on cd.curso_fk = cr.cod_curso "
                + " inner join Disciplinas d on cd.disciplina_fk = d.cod_disciplina where cd.cod_cursos_disciplinas = ? ";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, cursoDisciplinaDTO.getCodigoCursoDisciplina());

        ResultSet resultadoCursoDisciplina = argumento.executeQuery();

        if (resultadoCursoDisciplina.next()) {
            cursoDisciplinaDTO = registroParaDTO(resultadoCursoDisciplina);
        } else {
            cursoDisciplinaDTO = null;
        }

        return cursoDisciplinaDTO;
    }

    /**
     * Seleciona cursoDisciplinaDTO através da chave primária
     * @param CursoDisciplinaDTO - cursoDisciplinaDTO com o atributo cod_cursos_disciplinas preenchido
     * @return cursoDisciplinaDTO - CursoDisciplinaDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     */
    public CursoDisciplinaDTO selecionarLazyAttributes(CursoDisciplinaDTO cursoDisciplinaDTO) throws SQLException {

        String sql = "Select cd.cod_cursos_disciplinas,"
                + "cr.cod_curso, cr.curso, cr.duracao_curso, cr.modalidade_curso, cr.ativo, "
                + "d.cod_disciplina, d.disciplina, d.sigla, d.ativo "
                + "from Cursos_disciplinas cd inner join Cursos cr on cd.curso_fk = cr.cod_curso "
                + "inner join Disciplinas d on cd.disciplina_fk = d.cod_disciplina where cd.cod_cursos_disciplinas = ? and cr.ativo = 1";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, cursoDisciplinaDTO.getCodigoCursoDisciplina());

        ResultSet resultadoCurso = argumento.executeQuery();

        if (resultadoCurso.next()) {
            cursoDisciplinaDTO = registroLazyParaDTO(resultadoCurso);
        } else {
            cursoDisciplinaDTO = null;
        }

        return cursoDisciplinaDTO;
    }

    /**
     * Seleciona dados do cursodisicplinas através da chave primária
     * @param List - lista de objetos cursoDisciplinaDTO
     * @return int cursoDisciplinas - objeto cursoDisciplinas com os dados do registro
     * @throws java.sql.SQLException
     */
    public List selecionarLazyAttributes(int codigo) throws SQLException {
        List cursoDisciplinas = new ArrayList();

        String sql = "Select cd.cod_cursos_disciplinas,"
                + "cr.cod_curso, cr.curso, cr.duracao_curso, cr.modalidade_curso, cr.ativo, "
                + "d.cod_disciplina, d.disciplina, d.sigla, d.ativo "
                + "from Cursos_disciplinas cd inner join Cursos cr on cd.curso_fk = cr.cod_curso "
                + "inner join Disciplinas d on cd.disciplina_fk = d.cod_disciplina where d.cod_disciplina = ? and cr.ativo = 1 order by cr.curso ";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, codigo);

        ResultSet resultadoCurso = argumento.executeQuery();

        while (resultadoCurso.next()) {
            CursoDisciplinaDTO curso = new CursoDisciplinaDTO();
            curso = registroLazyParaDTO(resultadoCurso);
            cursoDisciplinas.add(curso);
        }

        return cursoDisciplinas;
    }

    /**
     * Lista todas as disciplinas e cursos do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return List listaCursoDisciplinas - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where, String orderBy) throws SQLException {

        List listaCursoDisciplinas = new ArrayList();

        String sql = "Select cd.cod_cursos_disciplinas, cr.curso, cr.ativo, d.disciplina from Cursos_disciplinas cd "
                + "inner join Cursos cr on cd.curso_fk = cr.cod_curso "
                + "inner join Disciplinas d on cd.disciplina_fk = d.cod_disciplina where (? IS NULL OR cod_curso = ?) and cr.ativo = 1 " + orderBy;

        PreparedStatement consulta = getDatabase().getInstance().prepareStatement(sql);
        Integer codigo = "".equals(where) ? null : Integer.valueOf(where);
        consulta.setObject(1, codigo);
        consulta.setObject(2, codigo);
        ResultSet lista = consulta.executeQuery();

        while (lista.next()) {
            listaCursoDisciplinas.add(registroParaDTO(lista));
        }

        return listaCursoDisciplinas;
    }

    /**
     * Transfere dados do registro para o CursoDisciplinaDTO
     * @param ResultSet - registro atual
     * @return CursoDisciplinaDTO - objeto cursoDisciplinaDTO com os dados do registro
     */
    private CursoDisciplinaDTO registroParaDTO(ResultSet resultadoCursoDisciplina) {

        CursoDisciplinaDTO cursoDisciplinaDTO = new CursoDisciplinaDTO();
        try {
            cursoDisciplinaDTO.setCodigoCursoDisciplina(resultadoCursoDisciplina.getInt("cod_cursos_disciplinas"));
            cursoDisciplinaDTO.getCursoDTO().setCurso(resultadoCursoDisciplina.getString("curso"));
            cursoDisciplinaDTO.getDisciplinaDTO().setDisciplina(resultadoCursoDisciplina.getString("disciplina"));
        } catch (SQLException ex) {
            Logger.getLogger(CursoDisciplinaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return cursoDisciplinaDTO;
    }

    /**
     * Transfere dados do registro para o CursoDisciplinaDTO
     * @param ResultSet - registro atual
     * @return CursoDisciplinaDTO - objeto cursoDisciplinaDTO com os dados do registro
     */
    private CursoDisciplinaDTO registroLazyParaDTO(ResultSet resultadoCursoDisciplina) {

        CursoDisciplinaDTO cursoDisciplinaDTO = new CursoDisciplinaDTO();
        CursoDTO cursoDTO = new CursoDTO();
        DisciplinaDTO disciplinaDTO = new DisciplinaDTO();
        try {
            cursoDisciplinaDTO.setCodigoCursoDisciplina(resultadoCursoDisciplina.getInt("cd.cod_cursos_disciplinas"));

            cursoDTO.setCodigoCurso(resultadoCursoDisciplina.getInt("cr.cod_curso"));
            cursoDTO.setCurso(resultadoCursoDisciplina.getString("cr.curso"));
            cursoDTO.setDuracaoCurso(resultadoCursoDisciplina.getString("cr.duracao_curso"));
            cursoDTO.setModalidadeCurso(resultadoCursoDisciplina.getString("cr.modalidade_curso"));
            cursoDTO.setAtivo((resultadoCursoDisciplina.getString("cr.ativo").equals("1") ? true : false));

            cursoDisciplinaDTO.setCursoDTO(cursoDTO);

            disciplinaDTO.setCodigoDisciplina(resultadoCursoDisciplina.getInt("d.cod_disciplina"));
            disciplinaDTO.setDisciplina(resultadoCursoDisciplina.getString("d.disciplina"));
            disciplinaDTO.setSiglaDisciplina(resultadoCursoDisciplina.getString("d.sigla_disciplina"));
            disciplinaDTO.setAtivo((resultadoCursoDisciplina.getString("d.ativo").equals("1") ? true : false));

            cursoDisciplinaDTO.setCursoDTO(cursoDTO);
        } catch (SQLException ex) {
            Logger.getLogger(AlunoTurmaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return cursoDisciplinaDTO;
    }


    /**
     * Verifica se é um cursodisciplina novo ou uma atualização
     * @param CursoDisciplinaDTO - cursoDisciplinaDTO com os atributos preenchidos
     * @return cursoDisciplinaDTO
     * @throws java.sql.SQLException
     */
    public CursoDisciplinaDTO gravar(CursoDisciplinaDTO cursoDisciplinaDTO) throws SQLException {

        if (cursoDisciplinaDTO.getCodigoCursoDisciplina() == -1) {
            cursoDisciplinaDTO = inserir(cursoDisciplinaDTO);
        } else {
            cursoDisciplinaDTO = atualizar(cursoDisciplinaDTO);
        }

        return cursoDisciplinaDTO;
    }

    /**
     * Insere um novo cursodisciplina na tabela
     * @param CursoDisciplinaDTO - CursoDisciplinaDTO com todos os atributos preenchidos
     * @return CursoDisciplinaDTO - CursoDisciplinaDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public CursoDisciplinaDTO inserir(CursoDisciplinaDTO cursoDisciplinaDTO) throws SQLException {

        String sql = "INSERT INTO Cursos_disciplinas (curso_fk, disciplina_fk) "
                + "VALUES (?, ?)";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, cursoDisciplinaDTO.getCursoDTO().getCodigoCurso());
        argumento.setInt(2, cursoDisciplinaDTO.getDisciplinaDTO().getCodigoDisciplina());

        argumento.executeUpdate();

        cursoDisciplinaDTO.setCodigoCursoDisciplina(selecionarUltimoCodigo());

        return cursoDisciplinaDTO;
    }

    /**
     * Seleciona o codigo do Último cursodisciplina inserido na tabela
     * @return int - número do codigo do último codigoCursoDisciplina inserido
     * @throws java.sql.SQLException
     */
    private int selecionarUltimoCodigo() throws SQLException {

        String sql = "SELECT last_insert_id() AS ultimo";

        ResultSet resultado = getDatabase().getInstance().createStatement().executeQuery(sql);

        int codigoCursoDisciplina = -1;
        if (resultado.next()) {
            codigoCursoDisciplina = resultado.getInt("ultimo");
        }
        return codigoCursoDisciplina;
    }

    /**
     * Atualiza um cursodisciplina na tabela
     * @param CursoDisciplinaDTO - CursoDisciplinaDTO com todos os atributos preenchidos
     * @return CursoDisciplinaDTO - CursoDisciplinaDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    private CursoDisciplinaDTO atualizar(CursoDisciplinaDTO cursoDisciplinaDTO) throws SQLException {

        String sql = "UPDATE Cursos_disciplinas SET curso_fk=?, disciplina_fk=? WHERE cod_cursos_disciplinas=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, cursoDisciplinaDTO.getCursoDTO().getCodigoCurso());
        argumento.setInt(2, cursoDisciplinaDTO.getDisciplinaDTO().getCodigoDisciplina());
        argumento.setInt(3, cursoDisciplinaDTO.getCodigoCursoDisciplina());

        argumento.executeUpdate();

        return cursoDisciplinaDTO;
    }

    /**
      * Exclui um cursodisciplina da tabela
      * @param int - código do cursodisciplina a ser excluído
      * @return int - cursoDisciplinaDTO excluído da tabela
      * @throws java.sql.SQLException
     */
    public CursoDisciplinaDTO excluir(CursoDisciplinaDTO cursoDisciplinaDTO) throws SQLException {

        String sql = "DELETE FROM Cursos_Disciplinas  "
                + " WHERE cod_cursos_disciplinas=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, cursoDisciplinaDTO.getCodigoCursoDisciplina());

        argumento.executeUpdate();

        return cursoDisciplinaDTO;
    }
}
