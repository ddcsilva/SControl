package br.scontrol.actions.cadastro.usuario;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.UsuarioDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListarProfessor extends Action {

    private List listaProfessores = new ArrayList();
    public String where = "";

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuUsuario/listarProfessor.jsp");

        String letra = request.getParameter("letra");

        preencherListaProfessores(letra);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaProfessores(String letra) {

        if (letra == null) {
        } else {
            where = "and Usuario like ('" + letra + "%')";
        }
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        try {
            listaProfessores = usuarioDAO.listarProfessores(where);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getListaProfessores() {
        return listaProfessores;
    }
}

