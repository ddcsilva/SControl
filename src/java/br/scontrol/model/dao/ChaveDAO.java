package br.scontrol.model.dao;

import br.scontrol.model.dto.ChaveDTO;
import br.scontrol.model.dto.DisciplinaDTO;
import br.scontrol.model.dto.ModuloDTO;
import br.scontrol.model.dto.TurmaDTO;
import java.sql.Timestamp;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ChaveDAO extends TabelaDAO {

     /** Creates a new instance of ChaveDAO
        @param int - clausula order by
        @return List - lista de objetos chaveDTO
        @throws java.sql.SQLException */
    public List listar(int modulo, int turmaEscolhida, int disciplinaEscolhida, Timestamp dataEscolhida) throws SQLException {
        return listar("", "ORDER BY cod_chave", modulo, turmaEscolhida, disciplinaEscolhida, dataEscolhida);
    //    ( " u.cod_usuario="+cod_usuario+" and extract(month from ch.data) =  " + mesEscolhido , "" )
    }

    /**
     * Seleciona chave através da chave primária
     * @param ChaveDTO - ChaveDTO com o atributo cod_alunos_turmas preenchido
     * @return ChaveDTO - ChaveDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public ChaveDTO selecionar(ChaveDTO chaveDTO) throws SQLException {

        String sql = "Select ch.cod_chave, d.cod_disciplina, m.cod_modulo, t.cod_turma, ch.data "
                + " from Chaves ch inner join Disciplinas d on ch.disciplina_fk = d.cod_disciplina "
                + " inner join Modulos m on ch.modulo_fk = m.cod_modulo "
                + " inner join Turmas t on ch.turma_fk = t.cod_turma where ch.cod_chave = ? order by ch.data";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, chaveDTO.getCodigoChave());

        ResultSet resultadoChave = argumento.executeQuery();

        if (resultadoChave.next()) {
            chaveDTO = registroParaDTO(resultadoChave);
        } else {
            chaveDTO = null;
        }

        return chaveDTO;
    }

     /**
     * Seleciona chaveDTO através da chave primária
     * @param ChaveDTO - chaveDTO com o atributo cod_chave preenchido
     * @return ChaveDTO - chaveDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     */
    public ChaveDTO selecionarLazyAttributes(ChaveDTO chaveDTO) throws SQLException {

        String sql = "Select  ch.cod_chave, " +
                "d.cod_disciplina, d.disciplina, d.sigla, d.ativo, " +
                "m.cod_modulo, m.modulo, m.ativo," +
                "t.cod_turma, t.turma, t.sigla_turma, t.ativo, ch.data " +
                "from Chaves ch inner join Disciplinas d on ch.disciplina_fk = d.cod_disciplina " +
                "inner join Modulos m on ch.modulo_fk = m.cod_modulo inner join Turmas t on ch.turma_fk = t.cod_turma where ch.cod_chave = ? order by ch.data";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, chaveDTO.getCodigoChave());

        ResultSet resultadoChave = argumento.executeQuery();

        if (resultadoChave.next())
            chaveDTO = registroLazyParaDTO(resultadoChave);
        else
            chaveDTO = null;

        
        return chaveDTO;
    }

     /**
     * Lista todas as chaves do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return listaChaves - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where, String orderBy, int modulo, int turmaEscolhida, int disciplinaEscolhida, Timestamp dataEscolhida) throws SQLException {
//int cod_usuario, 
        List listaChaves = new ArrayList();

         String sql = "Select ch.cod_chave, d.disciplina, m.modulo, t.turma, ch.data "+
                 " from Chaves ch inner join Disciplinas d on ch.disciplina_fk = d.cod_disciplina "+
                 " inner join Modulos m on ch.modulo_fk = m.cod_modulo "+
                 " inner join Turmas t on ch.turma_fk = t.cod_turma "+
                 " where ch.modulo_fk = "+modulo+" and ch.turma_fk = "+turmaEscolhida+" and ch.disciplina_fk = "+disciplinaEscolhida+" " +
                 " and ch.data='"+dataEscolhida+"' order by ch.data ";

//        String sql = "Select ch.cod_chave, d.disciplina, m.modulo, t.turma, ch.data, u.cod_usuario, co.chave_fk, co.usuario_fk "+
//                 " from Chaves ch inner join Disciplinas d on ch.disciplina_fk = d.cod_disciplina "+
//                 " inner join Modulos m on ch.modulo_fk = m.cod_modulo "+
//                 " inner join Turmas t on ch.turma_fk = t.cod_turma "+
//                 " inner join Conteudos co on co.chave_fk = ch.cod_chave "+
//                 " inner join Usuarios u on u.cod_usuario = co.usuario_fk "+
//                 " where u.cod_usuario="+cod_usuario+" and ch.modulo_fk = "+modulo+" and ch.turma_fk = "+turmaEscolhida+"  and ch.disciplina_fk = "+disciplinaEscolhida+" " +
//                 " and ch.data='"+dataEscolhida+"' order by ch.data ";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaChaves.add(registroParaDTO(lista));
        }

        return listaChaves;
    }

    /**
     * Transfere dados do registro para ChaveDTO 
     * @param ResultSet - registro atual
     * @return ChaveDTO - objeto chave com os dados do registro
     */
    private ChaveDTO registroLazyParaDTO(ResultSet resultadoChave) {

        ChaveDTO chaveDTO = new ChaveDTO();
        DisciplinaDTO disciplinaDTO = new DisciplinaDTO();
        ModuloDTO moduloDTO = new ModuloDTO();
        TurmaDTO turmaDTO = new TurmaDTO();

        try {
            chaveDTO.setCodigoChave(resultadoChave.getInt("cod_chave"));
            chaveDTO.setData(resultadoChave.getTimestamp("data"));

            disciplinaDTO.setCodigoDisciplina(resultadoChave.getInt("cod_disciplina"));
            disciplinaDTO.setDisciplina(resultadoChave.getString("disciplina"));
            disciplinaDTO.setSiglaDisciplina(resultadoChave.getString("sigla"));
            disciplinaDTO.setAtivo((resultadoChave.getString("ativo").equals("1")?true:false));

            chaveDTO.setDisciplinaDTO(disciplinaDTO);

            moduloDTO.setCodigoModulo(resultadoChave.getInt("cod_modulo"));
            moduloDTO.setModulo(resultadoChave.getString("modulo"));
            moduloDTO.setAtivo((resultadoChave.getString("ativo").equals("1")?true:false));

            chaveDTO.setModuloDTO(moduloDTO);

            turmaDTO.setCodigoTurma(resultadoChave.getInt("cod_turma"));
            turmaDTO.setTurma(resultadoChave.getString("turma"));
            turmaDTO.setSiglaTurma(resultadoChave.getString("sigla_turma"));
            turmaDTO.setAtivo((resultadoChave.getString("ativo").equals("1")?true:false));

            chaveDTO.setTurmaDTO(turmaDTO);

        } catch (SQLException ex) {
            Logger.getLogger(ChaveDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return chaveDTO;
    }

//    public List listarMes(String where, String orderBy, int cod_usuario) throws SQLException {
//
//        List listaMes = new ArrayList();
//
//         String sql = "Select ch.cod_chave, d.disciplina, m.modulo, t.turma, ch.data, u.cod_usuario, co.chave_fk, co.usuario_fk "+
//                " from Chaves ch inner join Disciplinas d on ch.disciplina_fk = d.cod_disciplina "+
//                 " inner join Modulos m on ch.modulo_fk = m.cod_modulo "+
//                 " inner join Turmas t on ch.turma_fk = t.cod_turma "+
//                 " inner join Conteudos co on co.chave_fk = ch.cod_chave "+
//                 " inner join Usuarios u on u.cod_usuario = co.usuario_fk "+
//                " where u.cod_usuario="+cod_usuario+" and extract(month from ch.data) = ? order by ch.data ";
//
//        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);
//
//        while (lista.next()) {
//            listaMes.add(registroParaDTO(lista));
//        }
//
//        return listaMes;
//    }

    /**
     * Transfere dados do registro para ChaveDTO
     * @param ResultSet - registro atual
     * @return ChaveDTO - objeto chave com os dados do registro
     */
    private ChaveDTO registroParaDTO(ResultSet resultadoChave) {

        ChaveDTO chaveDTO = new ChaveDTO();
        try {
            chaveDTO.setCodigoChave(resultadoChave.getInt("cod_chave"));
            chaveDTO.getDisciplinaDTO().setDisciplina(resultadoChave.getString("disciplina"));
            chaveDTO.getModuloDTO().setModulo(resultadoChave.getString("modulo"));
            chaveDTO.getTurmaDTO().setTurma(resultadoChave.getString("turma"));
            chaveDTO.setData(resultadoChave.getTimestamp("data"));
        } catch (SQLException ex) {
            Logger.getLogger(ChaveDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return chaveDTO;
    }

     /**
     * Verifica se é uma chave nova ou uma atualização
     * @param ChaveDTO - chaveDTO com os atributos preenchidos
     * @return ChaveDTO
     * @throws java.sql.SQLException
     */
    public ChaveDTO gravar(ChaveDTO chaveDTO) throws SQLException {

        if (chaveDTO.getCodigoChave() == -1) {
            chaveDTO = inserir(chaveDTO);
        } else {
            chaveDTO = atualizar(chaveDTO);
        }

        return chaveDTO;
    }

    /**
     * Insere uma nova chave na tabela
     * @param ChaveDTO - ChaveDTO com todos os atributos preenchidos
     * @return ChaveDTO - ChaveDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public ChaveDTO inserir(ChaveDTO chaveDTO) throws SQLException {

        String sql = "INSERT INTO Chaves (disciplina_fk, modulo_fk, turma_fk, data) "
                + "VALUES (?, ?, ?, ?)";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, chaveDTO.getDisciplinaDTO().getCodigoDisciplina());
        argumento.setInt(2, chaveDTO.getModuloDTO().getCodigoModulo());
        argumento.setInt(3, chaveDTO.getTurmaDTO().getCodigoTurma());
        argumento.setTimestamp(4, chaveDTO.getData());

        argumento.executeUpdate();

        chaveDTO.setCodigoChave(selecionarUltimoCodigo());

        return chaveDTO;
    }

    /**
     * Verifica a data da chave na tabela
     * @param ChaveDTO - resultadoChave com todos os atributos preenchidos
     * @return ChaveDTO - chaveDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
        public ChaveDTO verificar(ChaveDTO chaveDTO) throws SQLException {

        String sql = "Select ch.cod_chave, d.cod_disciplina, m.cod_modulo, t.cod_turma, ch.data "
                + " from Chaves ch inner join Disciplinas d on ch.disciplina_fk = d.cod_disciplina "
                + " inner join Modulos m on ch.modulo_fk = m.cod_modulo "
                + " inner join Turmas t on ch.turma_fk = t.cod_turma where ch.data = ? order by ch.data";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setTimestamp(1, chaveDTO.getData());

        ResultSet resultadoChave = argumento.executeQuery();

        if (resultadoChave.next()) {
            chaveDTO = registroParaDTO(resultadoChave);
        } else {
            chaveDTO = null;
        }

        return chaveDTO;
    }

      /**
     * Seleciona o codigo da Última chave inserida na tabela
     * @return int - número do codigo da última chave inserida
     * @throws java.sql.SQLException
     */
    public int selecionarUltimoCodigo() throws SQLException {

        String sql = "SELECT last_insert_id() AS ultimo";
        ResultSet resultado = getDatabase().getInstance().createStatement().executeQuery(sql);
        int codigoChave = -1;
        if (resultado.next()) {
            codigoChave = resultado.getInt("ultimo");
        }
        return codigoChave;
    }

     /**
     * Atualiza uma chave na tabela
     * @param ChaveDTO - ChaveDTO com todos os atributos preenchidos
     * @return ChaveDTO - chaveDTO atualizado na tabela
     * codigoChave
     */
    private ChaveDTO atualizar(ChaveDTO chaveDTO) throws SQLException {

        String sql = "UPDATE Chaves SET "
                + " disciplina_fk=?, modulo_fk=?, turma_fk=?, data=? WHERE cod_chave=?";

        PreparedStatement pStatement = getDatabase().getInstance().prepareStatement(sql);

        pStatement.setInt(1, chaveDTO.getDisciplinaDTO().getCodigoDisciplina());
        pStatement.setInt(2, chaveDTO.getModuloDTO().getCodigoModulo());
        pStatement.setInt(3, chaveDTO.getTurmaDTO().getCodigoTurma());
//        pStatement.setDate(4, chaveDTO.getData());
        pStatement.setInt(5, chaveDTO.getCodigoChave());

        pStatement.executeUpdate();

        return chaveDTO;
    }

    /**
      * Exclui uma chave da tabela no banco de dados
      * @param int - código da chave a ser excluída
      * @return int - chaveDTO excluído da tabela
      * @throws java.sql.SQLException
     */
    public ChaveDTO excluir(ChaveDTO chaveDTO) throws SQLException {

        String sql = "DELETE FROM Chaves "
                + " WHERE cod_chave=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, chaveDTO.getCodigoChave());

        pstmt.executeUpdate();

        return chaveDTO;
    }
}
