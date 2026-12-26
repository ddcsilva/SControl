package br.scontrol.model.dao;

import br.scontrol.model.dto.ModuloDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ModuloDAO extends TabelaDAO {

    /**
     * Seleciona modulo através da chave primária
     * @param ModuloDTO - ModuloDTO com o atributo cod_modulo preenchido
     * @return ModuloDTO - moduloDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public ModuloDTO selecionar(ModuloDTO moduloDTO) throws SQLException {

        String sql = "SELECT cod_modulo, modulo, ativo "
                + "FROM Modulos WHERE cod_modulo=?";

        PreparedStatement pStatement = getDatabase().getInstance().prepareStatement(sql);

        pStatement.setInt(1, moduloDTO.getCodigoModulo());

        ResultSet resultadoModulo = pStatement.executeQuery();

        if (resultadoModulo.next()) {
            moduloDTO = registroParaDTO(resultadoModulo);
        } else {
            moduloDTO = null;
        }

        return moduloDTO;
    }

     /**
     * Verifica o modulo na tabela
     * @param ModuloDTO - resultadoModulo com todos os atributos preenchidos
     * @return ModuloDTO - ModuloDTO atualizado na tabela ou null caso não encontrado
     * @throws java.sql.SQLException
     */
    public ModuloDTO verificar(ModuloDTO moduloDTO) throws SQLException {

        String sql = "SELECT cod_modulo, modulo, ativo "
                + "FROM Modulos WHERE modulo = ? AND cod_modulo <> ?";

        PreparedStatement pStatement = getDatabase().getInstance().prepareStatement(sql);

        pStatement.setString(1, moduloDTO.getModulo());
        pStatement.setInt(2, moduloDTO.getCodigoModulo());

        ResultSet resultadoModulo = pStatement.executeQuery();

        if (resultadoModulo.next()) {
            moduloDTO = registroParaDTO(resultadoModulo);
        } else {
            moduloDTO = null;
        }

        return moduloDTO;
    }

     /**
     * Lista todos os modulos do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return List listaModulos - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where) throws SQLException {

        List listaModulos = new ArrayList();

        String sql = "SELECT cod_modulo, modulo, ativo "
                + "FROM Modulos " + where + " order by modulo";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaModulos.add(registroParaDTO(lista));
        }

        return listaModulos;
    }

     /**
     * Lista todos os modulos ativos do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return List listaModulos - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    //lista Modulos Ativos em cadastro.relatorio
    public List listarModulos(String where) throws SQLException {

        List listaModulos = new ArrayList();

        String sql = "SELECT cod_modulo, modulo, ativo "
                + "FROM Modulos " + where + " where ativo = 1 order by modulo";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaModulos.add(registroParaDTO(lista));
        }

        return listaModulos;
    }

     /**
     * Transfere dados do registro para o ModuloDTO
     * @param ResultSet - registro atual
     * @return ModuloDTO - objeto modulo com os dados do registro
     */
    private ModuloDTO registroParaDTO(ResultSet resultadoModulo) {

        ModuloDTO moduloDTO = new ModuloDTO();
        try {
            moduloDTO.setCodigoModulo(resultadoModulo.getInt("cod_modulo"));
            moduloDTO.setModulo(resultadoModulo.getString("modulo"));
            moduloDTO.setAtivo(resultadoModulo.getInt("ativo") == 0 ? false : true);
        } catch (SQLException ex) {
            Logger.getLogger(ModuloDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return moduloDTO;
    }

    /**
     * Verifica se é um modulo novo ou uma atualização
     * @param ModuloDTO - moduloDTO com os atributos preenchidos
     * @return ModuloDTO
     * @throws java.sql.SQLException
     */
    public ModuloDTO gravar(ModuloDTO moduloDTO) throws SQLException {

        if (moduloDTO.getCodigoModulo() == -1) {
            moduloDTO = inserir(moduloDTO);
        } else {
            moduloDTO = atualizar(moduloDTO);
        }

        return moduloDTO;
    }

    /**
     * Insere um novo modulo na tabela
     * @param ModuloDTO - ModuloDTO com todos os atributos preenchidos
     * @return ModuloDTO - ModuloDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public ModuloDTO inserir(ModuloDTO moduloDTO) throws SQLException {

        String sql = "INSERT INTO Modulos (modulo, ativo) "
                + "VALUES (?, ?)";

        PreparedStatement pStatement = getDatabase().getInstance().prepareStatement(sql);

        pStatement.setString(1, moduloDTO.getModulo());
        pStatement.setInt(2, moduloDTO.isAtivo() ? 1 : 0);

        pStatement.executeUpdate();

        moduloDTO.setCodigoModulo(selecionarUltimoCodigo());

        return moduloDTO;
    }

    /**
     * Seleciona o codigo da Último módulo inserida na tabela
     * @return int - número do codigo da último modulo inserido
     * @throws java.sql.SQLException
     */
    private int selecionarUltimoCodigo() throws SQLException {

        String sql = "SELECT last_insert_id() AS ultimo";
        ResultSet resultado = getDatabase().getInstance().createStatement().executeQuery(sql);
        int codigoModulo = -1;
        if (resultado.next()) {
            codigoModulo = resultado.getInt("ultimo");
        }
        return codigoModulo;
    }

    /**
     * Atualiza um modulo na tabela
     * @param ModuloDTO - ModuloDTO com todos os atributos preenchidos
     * @return ModuloDTO - ModuloDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    private ModuloDTO atualizar(ModuloDTO moduloDTO) throws SQLException {

        String sql = "UPDATE Modulos SET "
                + " modulo=?, ativo=? WHERE cod_modulo=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setString(1, moduloDTO.getModulo());
        argumento.setInt(2, moduloDTO.isAtivo() ? 1 : 0);
        argumento.setInt(3, moduloDTO.getCodigoModulo());

        argumento.executeUpdate();

        return moduloDTO;
    }

    /**
     * Atualiza um modulo ativo na tabela
     * @param Integer - ModuloDTO com todos os atributos preenchidos
     * @param int - codigoModulo atributo preenchido preenchido
     * @param int - ativo atributo preenchido
     * @return ModuloDTO - ModuloDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    public void atualizar(Integer codigoModulo, int ativo) throws SQLException {
        String sql = "Update modulos set "
                + "ativo=? "
                + "where cod_modulo=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, ativo);
        pstmt.setInt(2, codigoModulo);

        pstmt.executeUpdate();
    }

    /**
     * Exclui um modulo da tabela
     * @param int - código do modulo a ser excluído
     * @return int - moduloDTO excluído da tabela
     * @throws java.sql.SQLException
     */
    public ModuloDTO excluir(ModuloDTO moduloDTO) throws SQLException {

        String sql = "DELETE FROM Modulos  "
                + " WHERE cod_modulo=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, moduloDTO.getCodigoModulo());

        pstmt.executeUpdate();

        return moduloDTO;
    }
}
