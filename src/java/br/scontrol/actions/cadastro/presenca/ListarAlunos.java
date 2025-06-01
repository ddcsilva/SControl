package br.scontrol.actions.cadastro.presenca;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.AlunoTurmaDAO;
import br.scontrol.model.dao.ChaveDAO;
import br.scontrol.model.dto.ChaveDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListarAlunos extends Action {

    private List alunos = new ArrayList();
    private ChaveDTO chave = new ChaveDTO();
    private int tamanho;
    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        int codigoChave = Integer.valueOf(request.getParameter("codigoChave"));
        int codigoTurma = Integer.valueOf(request.getParameter("codigoTurma"));

        setNextPage("HTML/menuFrequencia/listarAlunos.jsp");
        chave.setCodigoChave(codigoChave);
        preencherListaAlunos(codigoTurma);
        preencherChave();
        tamanho = alunos.size();
    
        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaAlunos(int codigoTurma) {
        AlunoTurmaDAO alunoDAO = new AlunoTurmaDAO();
        try {
            alunos = alunoDAO.selecionarLazyAttributes(codigoTurma);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void preencherChave() {
        ChaveDAO chaveDAO = new ChaveDAO();
        try{
            chave = chaveDAO.selecionarLazyAttributes(chave);
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    public List getAlunos() {
        return alunos;
    }

    public ChaveDTO getChave() {
        return chave;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
    }

}

