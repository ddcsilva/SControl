package br.scontrol.actions.cadastro.disciplina;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.DisciplinaDAO;
import br.scontrol.view.cadastro.disciplina.DisciplinaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Selecionar extends Action {

    private DisciplinaHelper disciplinaHelper = new DisciplinaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuDisciplina/descricao.jsp");

        int codigoDisciplina = Integer.parseInt(request.getParameter("codigoDisciplina"));
        getDisciplinaHelper().getDisciplinaDTO().setCodigoDisciplina(codigoDisciplina);

        selecionaDisciplina();
        request.getSession().setAttribute("disciplinaDTO", getDisciplinaHelper().getDisciplinaDTO());
        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selecionaDisciplina() {

        DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
        try {
            getDisciplinaHelper().setDisciplinaDTO(disciplinaDAO.selecionar(getDisciplinaHelper().getDisciplinaDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public DisciplinaHelper getDisciplinaHelper() {
        return disciplinaHelper;
    }
}
