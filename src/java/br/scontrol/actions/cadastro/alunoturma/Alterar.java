package br.scontrol.actions.cadastro.alunoturma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.AlunoTurmaDAO;
import br.scontrol.view.cadastro.alunoturma.AlunoTurmaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Alterar extends Action {

    private AlunoTurmaHelper alunoTurmaHelper = new AlunoTurmaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=/HTML/menuAlunoTurma/formulario.jsp");

        int codigoAlunoTurma = Integer.parseInt(request.getParameter("codigoAlunoTurma"));
        getAlunoTurmaHelper().getAlunoTurmaDTO().setCodigoAlunoTurma(codigoAlunoTurma);

        selecionarCurso();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selecionarCurso() {

        AlunoTurmaDAO alunoTurmaDAO = new AlunoTurmaDAO();
        try {
            getAlunoTurmaHelper().setAlunoTurmaDTO(alunoTurmaDAO.selecionar(getAlunoTurmaHelper().getAlunoTurmaDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public AlunoTurmaHelper getAlunoTurmaHelper() {
        return alunoTurmaHelper;
    }
}
