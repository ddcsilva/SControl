package br.scontrol.model.dao;

import br.scontrol.model.dto.CursoDTO;
import br.scontrol.model.dto.DisciplinaDTO;
import br.scontrol.model.dto.NotaDTO;
import br.scontrol.model.dto.TurmaDTO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class NotaDAO extends TabelaDAO {

     /**
     * Seleciona nota através da chave primária
     * @param NotaDTO - NotaDTO com o atributo cod_nota preenchido
     * @return NotaDTO - NotaDTO com os atributos preenchidos ou null caso não encontrado
     * @throws java.sql.SQLException
     **/
    public NotaDTO selecionar(NotaDTO notaDTO) throws SQLException {

        String sql = "Select nt.cod_nota, nt.curso_fk, nt.turma_fk, nt.disciplina_fk, cr.curso, u.usuario, u.nome, d.disciplina, t.turma, nt.nota "
                + " from Notas nt inner join Cursos cr on nt.curso_fk = cr.cod_curso "
                + " inner join Usuarios u on nt.usuario_fk = u.cod_usuario "
                + " inner join Disciplinas d on nt.disciplina_fk = d.cod_disciplina "
                + " inner join Turmas t on nt.turma_fk = t.cod_turma where nt.cod_nota = ?";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, notaDTO.getCodigoNota());

        ResultSet resultadoNota = argumento.executeQuery();

        if (resultadoNota.next()) {
            notaDTO = registroParaDTO(resultadoNota);
        } else {
            notaDTO = null;
        }

        return notaDTO;
    }

    /**
     * Seleciona nota através da chave primária juntamente com o usuario, disciplina, turma e curso
     * @param NotaDTO - NotaDTO com o atributo cod_nota preenchido
     * @return NotaDTO - NotaDTO com os atributos preenchidos ou null caso não encontrado
     **/
    public NotaDTO selecionar(int codigoUsuario, int codigoDisciplina, int codigoCurso, int codigoTurma) throws SQLException {
        NotaDTO notaDTO;
        String sql = "Select nt.cod_nota, nt.nota, cr.cod_curso, cr.curso, cr.duracao_curso, cr.modalidade_curso, cr.ativo, "
                + "u.cod_usuario, u.usuario, u.senha, u.nome, u.matricula, u.tipo, u.ativo, "
                + "d.cod_disciplina, d.disciplina, d.sigla, d.ativo, "
                + "t.cod_turma, t.turma, t.sigla_turma, t.ativo "
                + "from Notas nt inner join Cursos cr on nt.curso_fk = cr.cod_curso "
                + "inner join Usuarios u on nt.usuario_fk = u.cod_usuario "
                + "inner join Disciplinas d on nt.disciplina_fk = d.cod_disciplina "
                + "inner join Turmas t on nt.turma_fk = t.cod_turma where u.cod_usuario = ? and d.cod_disciplina = ? and cr.cod_curso = ? and nt.turma_fk = ? FOR UPDATE";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, codigoUsuario);
        argumento.setInt(2, codigoDisciplina);
        argumento.setInt(3, codigoCurso);
        argumento.setInt(4, codigoTurma);

        ResultSet resultadoNota = argumento.executeQuery();

        if (resultadoNota.next()) {
            notaDTO = registroParaDTOConsulta(resultadoNota);
            return notaDTO;
        }

        return null;
    }

    /** Notas são registradas por curso, turma e disciplina, sem módulo. */
    public List selecionarLista(int codUsuario) throws SQLException {
        List notas = new ArrayList();

        NotaDTO notaDTO;

        String sql = "Select nt.cod_nota, nt.nota, cr.cod_curso, cr.curso, cr.duracao_curso, cr.modalidade_curso, cr.ativo, "
                + "u.cod_usuario, u.usuario, u.senha, u.nome, u.matricula, u.tipo, u.ativo, "
                + "d.cod_disciplina, d.disciplina, d.sigla, d.ativo, "
                + "t.cod_turma, t.turma, t.sigla_turma, t.ativo "
                + "from Notas nt inner join Cursos cr on nt.curso_fk = cr.cod_curso "
                + "inner join Usuarios u on nt.usuario_fk = u.cod_usuario "
                + "inner join Disciplinas d on nt.disciplina_fk = d.cod_disciplina "
                + "inner join Turmas t on nt.turma_fk = t.cod_turma where u.cod_usuario = ?";
        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, codUsuario);

        ResultSet resultadoNota = argumento.executeQuery();

        while (resultadoNota.next()) {
            notaDTO = registroParaDTOConsulta(resultadoNota);
            notas.add(notaDTO);
        }

        return notas;
    }

    /**
     * Lista todas as notas do banco de dados
     * @param String - clausula where
     * @param int - turmaEscolhida
     * @param int - disciplinaEscolhida
     * @param int cursoEscolhido
     * @return listaNotas - retorna os dados do registro
     * @throws java.sql.SQLException
     */
    public List listar(String where, int turmaEscolhida, int disciplinaEscolhida, int cursoEscolhido) throws SQLException {

        List listaNotas = new ArrayList();

        String sql = "Select nt.cod_nota, nt.curso_fk, nt.turma_fk, nt.disciplina_fk, cr.curso, u.usuario, u.nome, d.disciplina, t.turma, nt.nota "
                + " from Notas nt inner join Cursos cr on nt.curso_fk = cr.cod_curso "
                + " inner join Usuarios u on nt.usuario_fk = u.cod_usuario "
                + " inner join Disciplinas d on nt.disciplina_fk = d.cod_disciplina "
                + " inner join turmas t on nt.turma_fk = t.cod_turma "
                + "where nt.turma_fk = "+turmaEscolhida+" and nt.disciplina_fk = "+disciplinaEscolhida+" and nt.curso_fk = "+cursoEscolhido+" ";

        ResultSet lista = getDatabase().getInstance().createStatement().executeQuery(sql);

        while (lista.next()) {
            listaNotas.add(registroParaDTO(lista));
        }

        return listaNotas;
    }

    /**
     * Transfere dados do registro para NotaDTO
     * @param ResultSet - registro atual
     * @return NotaDTO - objeto nota com os dados do registro
     */
    private NotaDTO registroParaDTO(ResultSet resultadoNota) {

        NotaDTO notaDTO = new NotaDTO();
        try {
            notaDTO.setCodigoNota(resultadoNota.getInt("cod_nota"));
            notaDTO.getCursoDTO().setCodigoCurso(resultadoNota.getInt("curso_fk"));
            notaDTO.getDisciplinaDTO().setCodigoDisciplina(resultadoNota.getInt("disciplina_fk"));
            notaDTO.getTurmaDTO().setCodigoTurma(resultadoNota.getInt("turma_fk"));
            notaDTO.getCursoDTO().setCurso(resultadoNota.getString("curso"));
            notaDTO.getUsuarioDTO().setUsuario(resultadoNota.getString("usuario"));
            notaDTO.getUsuarioDTO().setNome(resultadoNota.getString("nome"));
            notaDTO.getDisciplinaDTO().setDisciplina(resultadoNota.getString("disciplina"));
            notaDTO.getTurmaDTO().setTurma(resultadoNota.getString("turma"));
            notaDTO.setNota(resultadoNota.getString("nota"));
        } catch (SQLException ex) {
            Logger.getLogger(NotaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return notaDTO;
    }

    /**
     * Transfere dados do registro para NotaDTO para consulta
     * @param ResultSet - registro atual de resultadoNota
     * @return NotaDTO - objeto nota com os dados do registro
     */
    private NotaDTO registroParaDTOConsulta(ResultSet resultadoNota) {
        NotaDTO notaDTO = new NotaDTO();

        CursoDTO cursoDTO = new CursoDTO();
        UsuarioDTO usuarioDTO = new UsuarioDTO();
        DisciplinaDTO disciplinaDTO = new DisciplinaDTO();
        TurmaDTO turmaDTO = new TurmaDTO();

        try {

            notaDTO.setCodigoNota(resultadoNota.getInt("cod_nota"));
            notaDTO.setNota(resultadoNota.getString("nota"));

            cursoDTO.setCodigoCurso(resultadoNota.getInt("cr.cod_curso"));
            cursoDTO.setCurso(resultadoNota.getString("cr.curso"));
            cursoDTO.setDuracaoCurso(resultadoNota.getString("cr.duracao_curso"));
            cursoDTO.setModalidadeCurso(resultadoNota.getString("cr.modalidade_curso"));
            boolean ativoCurso = (resultadoNota.getInt("cr.ativo") == 1) ? true : false;
            cursoDTO.setAtivo(ativoCurso);

            usuarioDTO.setCodigoUsuario(resultadoNota.getInt("u.cod_usuario"));
            usuarioDTO.setNome(resultadoNota.getString("u.nome"));
            usuarioDTO.setSenha(resultadoNota.getString("u.senha"));
            usuarioDTO.setUsuario(resultadoNota.getString("u.usuario"));
            usuarioDTO.setMatricula(resultadoNota.getString("u.matricula"));
            usuarioDTO.setTipoUsuario(resultadoNota.getInt("u.tipo"));
            boolean ativoUsuario = (resultadoNota.getInt("u.ativo") == 1) ? true : false;
            usuarioDTO.setAtivo(ativoUsuario);

            disciplinaDTO.setCodigoDisciplina(resultadoNota.getInt("d.cod_disciplina"));
            disciplinaDTO.setDisciplina(resultadoNota.getString("d.disciplina"));
            disciplinaDTO.setSiglaDisciplina(resultadoNota.getString("d.sigla"));
            boolean ativoDisciplina = (resultadoNota.getInt("d.ativo") == 1) ? true : false;
            disciplinaDTO.setAtivo(ativoDisciplina);

            turmaDTO.setCodigoTurma(resultadoNota.getInt("t.cod_turma"));
            turmaDTO.setSiglaTurma(resultadoNota.getString("t.sigla_turma"));
            turmaDTO.setTurma(resultadoNota.getString("t.turma"));
            boolean ativoTurma = (resultadoNota.getInt("t.ativo") == 1) ? true : false;
            turmaDTO.setAtivo(ativoTurma);

            notaDTO.setCursoDTO(cursoDTO);
            notaDTO.setUsuarioDTO(usuarioDTO);
            notaDTO.setDisciplinaDTO(disciplinaDTO);
            notaDTO.setTurmaDTO(turmaDTO);

        } catch (SQLException ex) {
            Logger.getLogger(NotaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return notaDTO;
    }

    /**
     * Verifica se é uma nota nova ou uma atualização
     * @param NotaDTO - NotaDTO com os atributos preenchidos
     * @return NotaDTO
     * @throws java.sql.SQLException
     */
    public NotaDTO gravar(NotaDTO notaDTO) throws SQLException {

        if (notaDTO.getCodigoNota() == -1) {
            notaDTO = inserir(notaDTO);
        } else {
            notaDTO = atualizar(notaDTO);
        }

        return notaDTO;
    }

    /**
     * Insere uma nova nota na tabela
     * @param NotaDTO - NotaDTO com todos os atributos preenchidos
     * @return NotaDTO - NotaDTO inserido na tabela
     * @throws java.sql.SQLException
     */
    public NotaDTO inserir(NotaDTO notaDTO) throws SQLException {

        String sql = "INSERT INTO Notas (curso_fk, usuario_fk, disciplina_fk, turma_fk, nota) "
                + "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement argumento = getDatabase().getInstance().prepareStatement(sql);

        argumento.setInt(1, notaDTO.getCursoDTO().getCodigoCurso());
        argumento.setInt(2, notaDTO.getUsuarioDTO().getCodigoUsuario());
        argumento.setInt(3, notaDTO.getDisciplinaDTO().getCodigoDisciplina());
        argumento.setInt(4, notaDTO.getTurmaDTO().getCodigoTurma());
        argumento.setString(5, notaDTO.getNota());

        argumento.executeUpdate();

        notaDTO.setCodigoNota(selecionarUltimoCodigo());

        return notaDTO;
    }

    /**
     * Seleciona o codigo da Última nota inserida na tabela
     * @return int - número do codigo da última nota inserida
     * @throws java.sql.SQLException
     */
    public int selecionarUltimoCodigo() throws SQLException {

        String sql = "SELECT last_insert_id() AS ultimo";
        ResultSet resultado = getDatabase().getInstance().createStatement().executeQuery(sql);
        int codigoNota = -1;
        if (resultado.next()) {
            codigoNota = resultado.getInt("ultimo");
        }
        return codigoNota;
    }

     /**
     * Atualiza uma nota na tabela
     * @param NotaDTO - NotaDTO com todos os atributos preenchidos
     * @return NotaDTO - NotaDTO atualizado na tabela
     * @throws java.sql.SQLException
     */
    private NotaDTO atualizar(NotaDTO notaDTO) throws SQLException {
//
//        String sql = "UPDATE Notas SET "
//                + " curso_fk=?, usuario_fk=?, disciplina_fk=?, turma_fk=?, nota=? WHERE cod_nota=?";
        String sql = "UPDATE Notas SET nota=? WHERE cod_nota=?";

        PreparedStatement pStatement = getDatabase().getInstance().prepareStatement(sql);

//        pStatement.setInt(1, notaDTO.getCursoDTO().getCodigoCurso());
//        pStatement.setInt(2, notaDTO.getUsuarioDTO().getCodigoUsuario());
//        pStatement.setInt(3, notaDTO.getDisciplinaDTO().getCodigoDisciplina());
//        pStatement.setInt(4, notaDTO.getTurmaDTO().getCodigoTurma());
        pStatement.setString(1, notaDTO.getNota());
        pStatement.setInt(2, notaDTO.getCodigoNota());

        pStatement.executeUpdate();

        return notaDTO;
    }

    /**
     * Exclui uma nota da tabela
     * @param int - código da nota a ser excluída
     * @return int - notaDTO excluído da tabela
     * @throws java.sql.SQLException
     */
    public NotaDTO excluir(NotaDTO notaDTO) throws SQLException {

        String sql = "DELETE FROM Notas  "
                + " WHERE cod_nota=?";

        PreparedStatement pstmt = getDatabase().getInstance().prepareStatement(sql);

        pstmt.setInt(1, notaDTO.getCodigoNota());

        pstmt.executeUpdate();

        return notaDTO;
    }
}
