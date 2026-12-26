package br.scontrol.actions.cadastro.cursodisciplina;

import br.scontrol.actions.cadastro.Vinculo;
import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDisciplinaDAO;
import br.scontrol.model.dto.CursoDisciplinaDTO;
import br.scontrol.view.cadastro.cursodisciplina.CursoDisciplinaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private CursoDisciplinaHelper cursoDisciplinaHelper = new CursoDisciplinaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        Vinculo.curso(request, "curso");

        formularioParaCursoDisciplinaDTO(request);
        CursoDisciplinaDTO vinculo = cursoDisciplinaHelper.getCursoDisciplinaDTO();
        CursoDisciplinaDAO dao = new CursoDisciplinaDAO();
        try {
            dao.transacao(() -> {
                if (!dao.disponivel(vinculo))
                    getErrors().add("Selecione um curso e uma disciplina ativos.");
                else if (dao.existe(vinculo))
                    getErrors().add("Disciplina já vinculada ao curso.");
                else
                    dao.inserir(vinculo);
            });
            if (getErrorsSize() > 0) {
                request.setAttribute("action", this);
                return "HTML/menuCursoDisciplina/formulario.jsp";
            }
            return Vinculo.listaCursos(request);
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao vincular a disciplina.", ex);
        }
    }

    private void formularioParaCursoDisciplinaDTO(HttpServletRequest request) {
        CursoDisciplinaDTO vinculo = cursoDisciplinaHelper.getCursoDisciplinaDTO();
        vinculo.setCodigoCursoDisciplina(-1);
        vinculo.getCursoDTO().setCodigoCurso(Integer.parseInt(request.getParameter("curso")));
        vinculo.getDisciplinaDTO().setCodigoDisciplina(Integer.parseInt(request.getParameter("disciplina")));
    }

    public CursoDisciplinaHelper getCursoDisciplinaHelper() {
        return cursoDisciplinaHelper;
    }
}
