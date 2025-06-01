package br.scontrol.actions.cadastro.professorturma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ProfessorTurmaDAO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Listar extends Action {

    private List listaProfessorTurmas = new ArrayList();
    UsuarioDTO usuarioDTO = new UsuarioDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuProfessorTurma/listar.jsp");

        String codigoUsuario = request.getParameter("codigoUsuario");
        String nome = request.getParameter("nome");

        ProfessorTurmaDAO professorTurmaDAO = new ProfessorTurmaDAO();
        try {
            listaProfessorTurmas = professorTurmaDAO.listar(codigoUsuario, "");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        request.getSession().setAttribute("codigoUsuario", codigoUsuario);
        request.getSession().setAttribute("nome", nome);
        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

//
//    private void preencherListaAlunoTurma() {
//
//        AlunoTurmaDAO alunoTurmaDAO = new AlunoTurmaDAO();
//        try {
//            listaAlunoTurmas = alunoTurmaDAO.listar();
//        } catch (SQLException ex) {
//            ex.printStackTrace();
//        }
//    }
    public List getListaProfessorTurmas() {
        return listaProfessorTurmas;
    }
}

