package br.scontrol.model.dao;

import br.scontrol.model.dto.ChaveDTO;
import br.scontrol.model.dto.CursoDTO;
import br.scontrol.model.dto.DisciplinaDTO;
import br.scontrol.model.dto.NotaDTO;
import br.scontrol.model.dto.PresencaDTO;
import br.scontrol.model.dto.RelatorioDTO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class PresencaDAO extends TabelaDAO {

     /**
     * Seleciona presença através da chave primária
     * @param PresencaDTO - PresencaDTO com o atributo cod_presenca preenchido
     * @return PresencaDTO - PresencaDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public PresencaDTO selecionar(PresencaDTO presencaDTO) throws SQLException {
        String sql = "Select p.cod_presenca, ch.cod_chave, u.cod_usuario, p.total_aula, p.presenca "
                + " from Presencas p inner join Chaves ch on p.chave_fk = ch.cod_chave "
                + " inner join Usuarios u on p.usuario_fk = u.cod_usuario where p.cod_presenca = ?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, presencaDTO.getCodigoPresenca());

        ResultSet conteudo = argumento.executeQuery();

        if (conteudo.next()) {
            presencaDTO = registroParaDTO(conteudo);
        } else {
            presencaDTO = null;
        }

        return presencaDTO;

    }

     /**
     * Seleciona presença através da chave primária com usuario e modulo
     * @param int - codUsuario com o atributo preenchido
     * @param int - modulo com o atributo preenchido
     * @return List notas - notas com os atributos preenchidos 
     * @throws java.sql.SQLException
     **/
    public List selecionarLista(int codUsuario, int modulo) throws SQLException {
        List notas = new ArrayList();
      
        PresencaDTO presencaDTO;

        String sql = "Select p.cod_presenca, p.total_aula, p.presenca, " +
                "ch.cod_chave, " +
                "u.cod_usuario, u.usuario, u.senha, u.nome, u.matricula, u.tipo, u.ativo, " +
                "d.cod_disciplina, d.disciplina, d.sigla, d.ativo " +
                "from Presencas p " +
                "inner join Chaves ch on p.chave_fk = ch.cod_chave " +
                "inner join Usuarios u on p.usuario_fk = u.cod_usuario " +
                "inner join disciplinas d on ch.disciplina_fk = d.cod_disciplina " +
                "where u.cod_usuario = ? and ch.modulo_fk = ? ";
                

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, codUsuario);
        argumento.setInt(2, modulo);
        
        ResultSet resultadoPresenca = argumento.executeQuery();

        while (resultadoPresenca.next()) {
            presencaDTO = registroParaDTOConsulta(resultadoPresenca);
            notas.add(presencaDTO);
        }

        return notas;
    }

    /**
     * Seleciona presença para cadastro.relatorio através da chave primária
     * @param int - modulo com o atributo preenchido
     * @param int - turmaEscolhida com o atributo preenchido
     * @param int - disciplinaEscolhida com o atributo preenchido
     * @param Timestamp - dataEscolhida com o atributo preenchido
     * @return List lista - lista com os atributos preenchidos 
     **/
    public List selecionarRelatorio(int modulo, int turmaEscolhida, int disciplinaEscolhida, Timestamp dataEscolhida) throws SQLException {
        List lista = new ArrayList();
       
        RelatorioDTO relatorioDTO;

     /*   String sql = "Select sum(p.total_aula) as Total_aula, sum(p.presenca) as Presenca, (sum(p.total_aula) - sum(p.presenca)) as Faltas, " +
                "((sum(p.presenca) * 100)/sum(p.total_aula)) as Media, u.matricula, u.nome, d.disciplina, t.turma, ch.data, ch.modulo_fk " +
                "from Presencas p inner join Chaves ch on p.chave_fk = ch.cod_chave " +
                "inner join turmas t on ch.turma_fk = t.cod_turma inner join Usuarios u on p.usuario_fk = u.cod_usuario " +
                "inner join disciplinas d on ch.disciplina_fk = d.cod_disciplina  where ch.modulo_fk = ? and ch.turma_fk = "+turmaEscolhida+"  and ch.disciplina_fk = "+disciplinaEscolhida+" " +
                " and extract(month from ch.data)="+mesEscolhido+" and extract(year from ch.data)="+anoEscolhido+" " +
                "group by u.matricula, u.nome, d.disciplina, t.turma"; */

         String sql = "Select sum(p.total_aula) as Total_aula, sum(p.presenca) as Presenca, (sum(p.total_aula) - sum(p.presenca)) as Faltas, " +
                "((sum(p.presenca) * 100)/sum(p.total_aula)) as Media, u.matricula, u.nome, d.disciplina, t.turma, ch.data, ch.modulo_fk " +
                "from Presencas p inner join Chaves ch on p.chave_fk = ch.cod_chave " +
                "inner join turmas t on ch.turma_fk = t.cod_turma inner join Usuarios u on p.usuario_fk = u.cod_usuario " +
                "inner join disciplinas d on ch.disciplina_fk = d.cod_disciplina " +
                " where ch.modulo_fk = ? and ch.turma_fk = "+turmaEscolhida+"  " +
                "and ch.disciplina_fk = "+disciplinaEscolhida+" " +
                "and ch.data = '"+dataEscolhida+"' " +
                "group by u.matricula, u.nome, d.disciplina, t.turma"
                + " order by u.nome";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, modulo);
        
        ResultSet resultadoPresenca = argumento.executeQuery();

        while (resultadoPresenca.next()) {
            relatorioDTO = relatorioParaDTOConsulta(resultadoPresenca);
            lista.add(relatorioDTO);
        }
        return lista;
    }

    /**
     * Transfere dados do registro para RelatorioDTO para Consulta
     * @param ResultSet - registro atual
     * @return relatorioDTO - objeto chave com os dados do registro
     */
    private RelatorioDTO relatorioParaDTOConsulta(ResultSet relatorio) throws SQLException {
        RelatorioDTO relatorioDTO = new RelatorioDTO();
        UsuarioDTO usuario = new UsuarioDTO();
        ChaveDTO chave = new ChaveDTO();

        relatorioDTO.setTotalAula(relatorio.getInt("Total_aula"));
        relatorioDTO.setPresenca(relatorio.getInt("Presenca"));
        relatorioDTO.setFaltas(relatorio.getInt("Faltas"));
        relatorioDTO.setMediaFaltas(relatorio.getFloat("Media"));

        usuario.setMatricula(relatorio.getString("u.matricula"));
        usuario.setNome(relatorio.getString("u.nome"));

        relatorioDTO.setUsuario(usuario);
        relatorioDTO.setDisciplina(relatorio.getString("d.disciplina"));
        relatorioDTO.setTurma(relatorio.getString("t.turma"));

        relatorioDTO.setModulo(relatorio.getString("ch.modulo_fk"));
        
        relatorioDTO.setData(relatorio.getTimestamp("ch.data"));
        
        return relatorioDTO;
    }

    /**
     * Transfere dados do registro para RelatorioDTO
     * @param ResultSet - registro atual
     * @return presencaDTO - objeto presenca com os dados do registro
     */
    private PresencaDTO registroParaDTOConsulta(ResultSet presenca) throws SQLException {
        PresencaDTO presencaDTO = new PresencaDTO();
        ChaveDTO chaveDTO = new ChaveDTO();
        DisciplinaDTO disciplina = new DisciplinaDTO();
        UsuarioDTO usuario = new UsuarioDTO();

        presencaDTO.setCodigoPresenca(presenca.getInt("p.cod_presenca"));
        presencaDTO.setTotalAula(Integer.valueOf(presenca.getInt("p.total_aula")));
        presencaDTO.setPresenca(Integer.valueOf(presenca.getInt("p.presenca")));

        chaveDTO.setCodigoChave(presenca.getInt("ch.cod_chave"));


        disciplina.setCodigoDisciplina(presenca.getInt("d.cod_disciplina"));
        disciplina.setDisciplina(presenca.getString("d.disciplina"));
        disciplina.setSiglaDisciplina(presenca.getString("d.sigla"));
        boolean ativoD = ((presenca.getInt("d.ativo") == 1 )? true : false);
        disciplina.setAtivo(ativoD);

        chaveDTO.setDisciplinaDTO(disciplina);

        presencaDTO.setChaveDTO(chaveDTO);

        usuario.setCodigoUsuario(presenca.getInt("u.cod_usuario"));
        usuario.setUsuario(presenca.getString("u.usuario"));
        usuario.setNome(presenca.getString("u.nome"));
        usuario.setSenha(presenca.getString("u.senha"));
        usuario.setMatricula(presenca.getString("u.matricula"));
        usuario.setTipoUsuario(presenca.getInt("u.tipo"));
        boolean ativoU = ((presenca.getInt("u.ativo") == 1)? true : false);
        usuario.setAtivo(ativoU);

        presencaDTO.setUsuarioDTO(usuario);

        presencaDTO.setTotalAula(presenca.getInt("p.total_aula"));
        presencaDTO.setPresenca(presenca.getInt("p.presenca"));

        return presencaDTO;
    }


    /**
     * Verifica os dados do registroLazyParaDTO ou se é nulo
     * @param presencaDTO - presencaDTO com o atributo cod_usuario e cod_chave preenchido
     * @return presencaDTO - objeto registroLazyParaDTO com os dados do registro ou null caso não encontrado
     * @throws java.sql.SQLException
     */
    public PresencaDTO selecionarLazyAttributes(PresencaDTO presencaDTO) throws SQLException {
        String sql = "Select  p.cod_presenca, p.total_aula, p.presenca," +
                "ch.cod_chave, " +
                "u.cod_usuario, u.usuario, u.nome " +
                "from Presencas p inner join Chaves ch on p.chave_fk = ch.cod_chave " +
                "inner join Usuarios u on p.usuario_fk = u.cod_usuario " +
                "where u.cod_usuario = ? and p.chave_fk = ?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, presencaDTO.getUsuarioDTO().getCodigoUsuario());
        argumento.setInt(2, presencaDTO.getChaveDTO().getCodigoChave());

        ResultSet conteudo = argumento.executeQuery();

        if (conteudo.next()) {
            presencaDTO = registroLazyParaDTO(conteudo);
        } else {
            presencaDTO = null;
        }

        return presencaDTO;

    }

    /**
     * Transfere os dados do registroLazyParaDTO
     * @return presencaDTO - objeto registroLazyParaDTO com os dados do registro
     * @param ResultSet - registro atual
     * @return presencaDTO - objeto presencaDTO com os dados do registro
     */
    private PresencaDTO registroLazyParaDTO(ResultSet presenca) throws SQLException {
        PresencaDTO presencaDTO = new PresencaDTO();
        ChaveDTO chave = new ChaveDTO();
        UsuarioDTO usuario = new UsuarioDTO();

        chave.setCodigoChave(presenca.getInt("ch.cod_chave"));

        presencaDTO.setChaveDTO(chave);

        usuario.setCodigoUsuario(presenca.getInt("u.cod_usuario"));
        usuario.setUsuario(presenca.getString("u.usuario"));
        usuario.setNome(presenca.getString("u.nome"));

        presencaDTO.setUsuarioDTO(usuario);

        presencaDTO.setCodigoPresenca(presenca.getInt("p.cod_presenca"));
        presencaDTO.setTotalAula(presenca.getInt("p.total_aula"));
        presencaDTO.setPresenca(presenca.getInt("p.presenca"));

        return presencaDTO;
    }

     /** Creates a new instance of ChaveDAO
        @return List - lista de objetos presencaDTO
        @throws java.sql.SQLException
      */
    public List listar() throws SQLException {
        return listar("", "");
    }

     /**
     * Lista todas as presencas do banco de dados
     * @param String - clausula where
     * @param String - clausula order by
     * @return List listaPresencas - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where, String orderBy) throws SQLException {

        List listaPresencas = new ArrayList();

        String sql = "Select p.cod_presenca, ch.cod_chave, u.cod_usuario, p.total_aula, p.presenca "
                + " from Presencas p inner join Chaves ch on p.chave_fk = ch.cod_chave "
                + " inner join Usuarios u on p.usuario_fk = u.cod_usuario " + where + " " + orderBy;

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaPresencas.add(registroParaDTO(lista));
        }

        return listaPresencas;
    }

    /**
     * Transfere dados do registro para PresencaDTO
     * @param ResultSet - registro atual
     * @return presencaDTO - objeto presenca com os dados do registro
     */
    private PresencaDTO registroParaDTO(ResultSet presenca) throws SQLException {
        PresencaDTO presencaDTO = new PresencaDTO();

        presencaDTO.setCodigoPresenca(presenca.getInt("cod_presenca"));
        presencaDTO.getChaveDTO().setCodigoChave(presenca.getInt("chave_fk"));
        presencaDTO.getUsuarioDTO().setCodigoUsuario(presenca.getInt("usuario_fk"));
        presencaDTO.setTotalAula(presenca.getInt("total_aula"));
        presencaDTO.setPresenca(presenca.getInt("presenca"));

        return presencaDTO;
    }

    /**
     * Verifica se é uma presença nova ou uma atualização
     * @param PresencaDTO - PresencaDTO com os atributos preenchidos
     * @return presencaDTO
     * @throws java.sql.SQLException
     */
    public PresencaDTO gravar(PresencaDTO presencaDTO) throws SQLException {
        if (presencaDTO.getCodigoPresenca() == -1) {
            presencaDTO = inserir(presencaDTO);
        } else {
            presencaDTO = atualizar(presencaDTO);
        }
        return presencaDTO;
    }

     /**
     * Insere uma nova presenca na tabela
     * @param PresencaDTO - presencaDTO com todos os atributos preenchidos
     * @return PresencaDTO - PresencaDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public PresencaDTO inserir(PresencaDTO presencaDTO) throws SQLException {

        String sql = "INSERT INTO Presencas (chave_fk, usuario_fk, total_aula, presenca) "
                + "VALUES (?,?,?,?)";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, presencaDTO.getChaveDTO().getCodigoChave());
        pstmt.setInt(2, presencaDTO.getUsuarioDTO().getCodigoUsuario());
        pstmt.setInt(3, presencaDTO.getTotalAula());
        pstmt.setInt(4, presencaDTO.getPresenca());

        pstmt.executeUpdate();

        presencaDTO.setCodigoPresenca(selecionarUltimoId());

        return presencaDTO;
    }

     /**
     * Seleciona o id da Última presenca inserida na tabela
     * @return int - número do id da última presenca inserida
     * @throws java.sql.SQLException
     */
    private int selecionarUltimoId() throws SQLException {
        String sql = "select last_insert_id() as ultimo";
        ResultSet rs = getDatabase().getInstance().createStatement().executeQuery(sql);
        int id = -1;
        if (rs.next()) {
            id = rs.getInt("ultimo");
        }
        return id;
    }

     /**
     * Atualiza uma presença na tabela
     * @param PresencaDTO - PresencaDTO com todos os atributos preenchidos
     * @return PresencaDTO - PresencaDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    private PresencaDTO atualizar(PresencaDTO presencaDTO) throws SQLException {
        String sql = "UPDATE Presencas SET "
                + " chave_fk=?, usuario_fk=?, total_aula=?, presenca=? WHERE cod_presenca=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, presencaDTO.getChaveDTO().getCodigoChave());
        pstmt.setInt(2, presencaDTO.getUsuarioDTO().getCodigoUsuario());
        pstmt.setInt(3, presencaDTO.getTotalAula());
        pstmt.setInt(4, presencaDTO.getPresenca());
        pstmt.setInt(5, presencaDTO.getCodigoPresenca());

        pstmt.executeUpdate();

        return presencaDTO;
    }

    /**
     * Exclui uma presenca da tabela no banco de dados
     * @param int - código da presenca a ser excluído
     * @return int - presencaDTO excluído da tabela
     * @throws java.sql.SQLException
     */
    public PresencaDTO excluir(PresencaDTO presencaDTO) throws SQLException {

        String sql = "DELETE FROM Presencas "
                + "WHERE cod_presenca=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, presencaDTO.getCodigoPresenca());

        pstmt.executeUpdate();

        return presencaDTO;
    }

     /**
     * Calcula o somatório de presenças do aluno na tabela no banco de dados
     * @param presencaDTO - com os atributos preenchidos
     * @return presenca - calculo somado na tabela
     * @throws java.sql.SQLException
     */
    public int calculoPresenca(PresencaDTO presencaDTO) throws SQLException {
        int presenca = 0;
        String sql = "select sum(presenca) as soma " +
                "from presencas " +
                "where usuario_fk = ?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, presencaDTO.getUsuarioDTO().getCodigoUsuario());

        ResultSet conteudo = argumento.executeQuery();

        if (conteudo.next()) {
            presenca = conteudo.getInt("soma");
        } else {
            presenca = 0;
        }

        return presenca;
    }
}