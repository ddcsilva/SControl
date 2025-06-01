package br.scontrol.actions.cadastro.turma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.view.cadastro.turma.TurmaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Selecionar extends Action {

    private TurmaHelper turmaHelper = new TurmaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuTurma/descricao.jsp");

        int codigoTurma = Integer.parseInt(request.getParameter("codigoTurma"));
        getTurmaHelper().getTurmaDTO().setCodigoTurma(codigoTurma);

        selecionaDisciplina();
        request.getSession().setAttribute("turmaDTO", getTurmaHelper().getTurmaDTO());
        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selecionaDisciplina() {

        TurmaDAO turmaDAO = new TurmaDAO();
        try {
            getTurmaHelper().setTurmaDTO(turmaDAO.selecionar(getTurmaHelper().getTurmaDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public TurmaHelper getTurmaHelper() {
        return turmaHelper;
    }
}
