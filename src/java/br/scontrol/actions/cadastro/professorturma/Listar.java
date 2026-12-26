package br.scontrol.actions.cadastro.professorturma;

import br.scontrol.actions.cadastro.Vinculo;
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

        String codigoUsuario = Vinculo.usuario(request, "codigoUsuario", 2);

        ProfessorTurmaDAO professorTurmaDAO = new ProfessorTurmaDAO();
        try {
            listaProfessorTurmas = professorTurmaDAO.listar(codigoUsuario, "");
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao consultar os vínculos.", ex);
        }

        request.setAttribute("action", this);

        return getNextPage();
    }

//
//    private void preencherListaAlunoTurma() {
//
//        AlunoTurmaDAO alunoTurmaDAO = new AlunoTurmaDAO();
//        try {
//            listaAlunoTurmas = alunoTurmaDAO.listar();
//        } catch (SQLException ex) {
//            throw new IllegalStateException("Erro ao consultar os vínculos.", ex);
//        }
//    }
    public List getListaProfessorTurmas() {
        return listaProfessorTurmas;
    }
}

