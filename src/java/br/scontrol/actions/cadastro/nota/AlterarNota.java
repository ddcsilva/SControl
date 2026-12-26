package br.scontrol.actions.cadastro.nota;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.NotaDAO;
import br.scontrol.model.dto.NotaDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AlterarNota extends Action {

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        NotaDAO dao = new NotaDAO();
        NotaDTO chave = new NotaDTO();
        chave.setCodigoNota(Integer.parseInt(request.getParameter("codigoNota")));
        String valor = request.getParameter("nota");
        Inserir.validarNota(valor);
        try {
            NotaDTO nota = dao.selecionar(chave);
            nota.setNota(valor.trim());
            dao.gravar(nota);
            return "Controller.fwk?_action=cadastro.nota.Listar&turma=" + nota.getTurmaDTO().getCodigoTurma()
                    + "&curso=" + nota.getCursoDTO().getCodigoCurso()
                    + "&disciplina=" + nota.getDisciplinaDTO().getCodigoDisciplina();
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao atualizar a nota.", ex);
        }
    }
}
