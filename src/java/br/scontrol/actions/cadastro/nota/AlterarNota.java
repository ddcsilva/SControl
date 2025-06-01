package br.scontrol.actions.cadastro.nota;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.NotaDAO;
import br.scontrol.model.dto.NotaDTO;
import br.scontrol.view.cadastro.nota.NotaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AlterarNota extends Action {

    private NotaHelper notaHelper = new NotaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        NotaDAO notaDAO = new NotaDAO();
        NotaDTO notaDTO = new NotaDTO();

        setNextPage("HTML/menuNota/selecao.jsp");

        formularioParaNotaDTO(request);

        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("Controller.fwk?_action=HTML/menuProfessor/selecao.jsp");
        } else {
            gravarNota();
        }

        return getNextPage();
    }

    private void gravarNota() {

         NotaDAO notaDAO = new NotaDAO();
        try {
            getNotaHelper().setNotaDTO(notaDAO.gravar(getNotaHelper().getNotaDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public NotaDTO formularioParaNotaDTO(HttpServletRequest request) {
        NotaDTO notaDTO = getNotaHelper().getNotaDTO();

        notaDTO.setCodigoNota(Integer.parseInt(request.getParameter("codigoNota")));
//        notaDTO.getCursoDTO().setCodigoCurso(Integer.parseInt(request.getParameter("curso_fk")));
//        notaDTO.getUsuarioDTO().setCodigoUsuario(Integer.parseInt(request.getParameter("usuario_fk")));
//        notaDTO.getDisciplinaDTO().setCodigoDisciplina(Integer.parseInt(request.getParameter("disciplina_fk")));
//        notaDTO.getTurmaDTO().setCodigoTurma(Integer.parseInt(request.getParameter("turma_fk")));
        notaDTO.setNota(request.getParameter("nota"));

        return notaDTO;
    }



    public NotaHelper getNotaHelper() {
        return notaHelper;
    }
}
