package br.scontrol.model.dao;

import br.scontrol.model.dto.ConteudoDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConteudoDAO extends TabelaDAO {

    public List<ConteudoDTO> listar(int aula, int professor) throws SQLException {
        List<ConteudoDTO> itens = new ArrayList<ConteudoDTO>();
        String sql = "SELECT * FROM Conteudos WHERE chave_fk=? AND usuario_fk=? ORDER BY cod_conteudo";
        try (PreparedStatement ps = getDatabase().getInstance().prepareStatement(sql)) {
            ps.setInt(1, aula);
            ps.setInt(2, professor);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) itens.add(registroParaDTO(rs));
            }
        }
        return itens;
    }

    public ConteudoDTO selecionar(ConteudoDTO item) throws SQLException {
        String sql = "SELECT * FROM Conteudos WHERE cod_conteudo=? AND chave_fk=? AND usuario_fk=?";
        try (PreparedStatement ps = getDatabase().getInstance().prepareStatement(sql)) {
            ps.setInt(1, item.getCodigoConteudo());
            ps.setInt(2, item.getChaveDTO().getCodigoChave());
            ps.setInt(3, item.getUsuarioDTO().getCodigoUsuario());
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new IllegalArgumentException("Conteúdo inexistente.");
                return registroParaDTO(rs);
            }
        }
    }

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
                + " conteudo=?, observacao=? WHERE cod_conteudo=? AND chave_fk=? AND usuario_fk=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

//        argumento.setInt(1, conteudoDTO.getChaveDTO().getCodigoChave());
//        argumento.setInt(2, conteudoDTO.getUsuarioDTO().getCodigoUsuario());
        argumento.setString(1, conteudoDTO.getConteudo());
        argumento.setString(2, conteudoDTO.getObservacao());
        argumento.setInt(3, conteudoDTO.getCodigoConteudo());
        argumento.setInt(4, conteudoDTO.getChaveDTO().getCodigoChave());
        argumento.setInt(5, conteudoDTO.getUsuarioDTO().getCodigoUsuario());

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
                + " WHERE cod_conteudo=? AND chave_fk=? AND usuario_fk=?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, conteudoDTO.getCodigoConteudo());
        argumento.setInt(2, conteudoDTO.getChaveDTO().getCodigoChave());
        argumento.setInt(3, conteudoDTO.getUsuarioDTO().getCodigoUsuario());

        argumento.executeUpdate();

        return conteudoDTO;
    }  
}
