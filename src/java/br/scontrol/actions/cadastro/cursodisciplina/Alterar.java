package br.scontrol.actions.cadastro.cursodisciplina;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDisciplinaDAO;
import br.scontrol.view.cadastro.cursodisciplina.CursoDisciplinaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Alterar extends Action {

    private CursoDisciplinaHelper cursoDisciplinaHelper = new CursoDisciplinaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuCursoDisciplina/formulario.jsp");

        int codigoCursoDisciplina = Integer.parseInt(request.getParameter("codigoCursoDisciplina"));
        getCursoDisciplinaHelper().getCursoDisciplinaDTO().setCodigoCursoDisciplina(codigoCursoDisciplina);

        selecionarCurso();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void selecionarCurso() {

        CursoDisciplinaDAO cursoDisciplinaDAO = new CursoDisciplinaDAO();
        try {
            getCursoDisciplinaHelper().setCursoDisciplinaDTO(cursoDisciplinaDAO.selecionar(getCursoDisciplinaHelper().getCursoDisciplinaDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public CursoDisciplinaHelper getCursoDisciplinaHelper() {
        return cursoDisciplinaHelper;
    }

}
