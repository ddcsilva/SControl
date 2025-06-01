package br.scontrol.model.dao;

import br.scontrol.model.dto.ConteudoDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConteudoDAO extends TabelaDAO {

    /** Creates a new instance of ConteudoDAO
        @param int - codigo do usuario
        @param String - data mês
        @return List - lista de objetos conteudoDTO
        @throws java.sql.SQLException
     */
        public List listar(int cod_usuario, String mesEscolhido) throws SQLException {
        return listar("", "", cod_usuario, mesEscolhido);
    }

      /**
     * Seleciona conteudo através da chave primária
     * @param ConteudoDTO - conteudoDTO com o atributo cod_conteudo preenchido
     * @return ConteudoDTO - conteudoDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public ConteudoDTO selecionar(ConteudoDTO conteudoDTO) throws SQLException {
        String sql = "Select c.cod_conteudo, ch.cod_chave, u.cod_usuario, c.conteudo, c.observacao, c.chave_fk, c.usuario_fk "
                + " from Conteudos c inner join Chaves ch on c.chave_fk = ch.cod_chave "
                + " inner join Usuarios u on c.usuario_fk = u.cod_usuario where c.cod_conteudo = ?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, conteudoDTO.getCodigoConteudo());

        ResultSet ResultadoConteudo = argumento.executeQuery();

        if (ResultadoConteudo.next()) {
            conteudoDTO = registroParaDTO(ResultadoConteudo);
        } else {
            conteudoDTO = null;
        }

        return conteudoDTO;

    }

    /**
     * Lista todos os conteudos do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @param int - chave primária
     * @param String - data
     * @return List listaConteudos - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where, String orderBy, int cod_usuario, String mesEscolhido) throws SQLException {

        List listaConteudos = new ArrayList();

        String sql = "Select c.cod_conteudo, ch.cod_chave, u.cod_usuario, c.conteudo, c.observacao, c.chave_fk, ch.data, c.usuario_fk "
                + " from Conteudos c inner join Chaves ch on c.chave_fk = ch.cod_chave "
                + " inner join Usuarios u on c.usuario_fk = u.cod_usuario where u.cod_usuario = "+cod_usuario;

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaConteudos.add(registroParaDTO(lista));
        }

        return listaConteudos;
    }

    /**
     * Transfere dados do registro para o ConteudoDTO
     * @param ResultSet - registro atual
     * @return ConteudoDTO - objeto conteudo com os dados do registro
     * @throws java.sql.SQLException
     */
    private ConteudoDTO registroParaDTO(ResultSet conteudo) throws SQLException {
        ConteudoDTO conteudoDTO = new ConteudoDTO();

        conteudoDTO.setCodigoConteudo(conteudo.getInt("cod_conteudo"));
        conteudoDTO.getChaveDTO().setCodigoChave(conteudo.getInt("chave_fk"));
        conteudoDTO.getUsuarioDTO().setCodigoUsuario(conteudo.getInt("usuario_fk"));
        conteudoDTO.setConteudo(conteudo.getString("conteudo"));
        conteudoDTO.setObservacao(conteudo.getString("observacao"));

        return conteudoDTO;
    }

     /**
     * Verifica se é um conteudo novo ou uma atualização
     * @param ConteudoDTO - conteudoDTO com os atributos preenchidos
     * @return conteudoDTO
     * @throws java.sql.SQLException
     */
    public ConteudoDTO gravar(ConteudoDTO conteudoDTO) throws SQLException {
        if (conteudoDTO.getCodigoConteudo() == -1) {
            conteudoDTO = inserir(conteudoDTO);
        } else {
            conteudoDTO = atualizar(conteudoDTO);
        }
        return conteudoDTO;
    }

     /**
     * Insere um novo conteudo na tabela
     * @param ConteudoDTO - ConteudoDTO com todos os atributos preenchidos
     * @return ConteudoDTO - conteudoDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public ConteudoDTO inserir(ConteudoDTO conteudoDTO) throws SQLException {

        String sql = "INSERT INTO Conteudos (chave_fk, usuario_fk, conteudo, observacao) "
                + "VALUES (?,?,?,?)";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, conteudoDTO.getChaveDTO().getCodigoChave());
        argumento.setInt(2, conteudoDTO.getUsuarioDTO().getCodigoUsuario());
        argumento.setString(3, conteudoDTO.getConteudo());
        argumento.setString(4, conteudoDTO.getObservacao());

        argumento.executeUpdate();

        conteudoDTO.setCodigoConteudo(selecionarUltimoCodigo());

        return conteudoDTO;
    }

    /**
     * Seleciona o codigo do Último conteudo inserido na tabela
     * @return int - número do codigo do último conteudo inserido
     * @throws java.sql.SQLException
     */
    public int selecionarUltimoCodigo() throws SQLException {
        String sql = "select last_insert_id() as ultimo";
        ResultSet rs = getDatabase().getInstance().createStatement().executeQuery(sql);
        int codigoConteudo = -1;
        if (rs.next()) {
            codigoConteudo = rs.getInt("ultimo");
        }
        return codigoConteudo;
    }

    /**
     * Atualiza um conteudo na tabela
     * @param ConteudoDTO - conteudoDTO com todos os atributos preenchidos
     * @return ConteudoDTO - conteudoDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    private ConteudoDTO atualizar(ConteudoDTO conteudoDTO) throws SQLException {
        String sql = "UPDATE Conteudos SET "
                + " conteudo=?, observacao=? WHERE cod_conteudo=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

//        argumento.setInt(1, conteudoDTO.getChaveDTO().getCodigoChave());
//        argumento.setInt(2, conteudoDTO.getUsuarioDTO().getCodigoUsuario());
        argumento.setString(1, conteudoDTO.getConteudo());
        argumento.setString(2, conteudoDTO.getObservacao());
        argumento.setInt(3, conteudoDTO.getCodigoConteudo());

        argumento.executeUpdate();

        return conteudoDTO;
    }

     /**
      * Exclui um conteudo da tabela
      * @param int - código do conteudo a ser excluído
      * @return int - conteudoDTO excluído da tabela
      * @throws java.sql.SQLException
     */
    public ConteudoDTO excluir(ConteudoDTO conteudoDTO) throws SQLException {

        String sql = "DELETE FROM Conteudos "
                + " WHERE cod_conteudo=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, conteudoDTO.getCodigoConteudo());

        argumento.executeUpdate();

        return conteudoDTO;
    }  
}
