package br.scontrol.actions.cadastro.curso;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dto.CursoDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    CursoDTO cursoDTO = new CursoDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.curso.Listar");

        cursoDTO = (CursoDTO) request.getSession().getAttribute("cursoDTO");

        excluirCurso();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void excluirCurso() {

        CursoDAO cursoDAO = new CursoDAO();
        try {
            cursoDTO = cursoDAO.excluir(cursoDTO);
        } catch (SQLException ex) {
            getErrors().add("Chave estrangeira");
        }
    }
}
