package br.scontrol.actions.cadastro.alunoturma;

import br.scontrol.actions.cadastro.Vinculo;
import br.scontrol.controller.Action;
import br.scontrol.model.dao.AlunoTurmaDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Listar extends Action {

    private List listaAlunoTurmas = new ArrayList();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=/HTML/menuAlunoTurma/listar.jsp");

        String codigoUsuario = Vinculo.usuario(request, "codigoUsuario", 3);

        AlunoTurmaDAO alunoTurmaDAO = new AlunoTurmaDAO();
        try {
            listaAlunoTurmas = alunoTurmaDAO.listar(codigoUsuario, "");
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao consultar os vínculos.", ex);
        }

        request.setAttribute("action", this);

        return getNextPage();
    }

    public List getListaAlunoTurmas() {
        return listaAlunoTurmas;
    }
}
