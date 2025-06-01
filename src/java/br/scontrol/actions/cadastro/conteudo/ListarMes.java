package br.scontrol.actions.cadastro.conteudo;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ConteudoDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListarMes extends Action {

    private List listaConteudos = new ArrayList();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=/HTML/menuConteudo/listarMes.jsp");

        int cod_usuario = Integer.parseInt(request.getSession().getAttribute("sessaoUsuarioCodigo").toString());
        String mesEscolhido = request.getParameter("mesEscolhido");

        preencherListaConteudos(cod_usuario, mesEscolhido);

        request.getSession().setAttribute("action", this);
        request.getSession().setAttribute("mesEscolhido", mesEscolhido);

        return getNextPage();
    }

    private void preencherListaConteudos(int cod_usuario, String mesEscolhido) {

        ConteudoDAO conteudoDAO = new ConteudoDAO();
        try {
            listaConteudos = conteudoDAO.listar(cod_usuario, mesEscolhido);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getListaConteudos() {
        return listaConteudos;
    }
}

