package br.scontrol.actions.cadastro.nota;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dao.NotaDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Listar extends Action {

    private List listaNotas = new ArrayList();
    private String letra = "";
    int turmaEscolhida;
    int disciplinaEscolhida;
    int cursoEscolhido;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        turmaEscolhida = Integer.parseInt(request.getParameter("turma"));
        disciplinaEscolhida = Integer.parseInt(request.getParameter("disciplina"));
        cursoEscolhido = Integer.parseInt(request.getParameter("curso"));

        setNextPage("Controller.fwk?_action=/HTML/menuNota/listar.jsp");

        preencherListaNotas(turmaEscolhida, disciplinaEscolhida, cursoEscolhido);

        request.getSession().setAttribute("turmaEscolhida", turmaEscolhida);
        request.getSession().setAttribute("disciplinaEscolhida", disciplinaEscolhida);
        request.getSession().setAttribute("cursoEscolhido", cursoEscolhido);
        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaNotas(int turmaEscolhida, int disciplinaEscolhida, int cursoEscolhido) {

        NotaDAO notaDAO = new NotaDAO();
        try {
            listaNotas = notaDAO.listar(letra, turmaEscolhida, disciplinaEscolhida, cursoEscolhido);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getListaNotas() {
        return listaNotas;
    }
}

