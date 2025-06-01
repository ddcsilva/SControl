package br.scontrol.actions.cadastro.chave;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ChaveDAO;
import br.scontrol.util.Utilitario;
import java.sql.Timestamp;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Listar extends Action {

    private List listaChaves = new ArrayList();
    private List listaMes = new ArrayList();
    int modulo;
    int turmaEscolhida;
    int disciplinaEscolhida;
    private Timestamp dataEscolhida;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("HTML/menuDiario/listar.jsp");

       // int cod_usuario = Integer.parseInt(request.getSession().getAttribute("sessaoUsuarioCodigo").toString());
        modulo = Integer.parseInt(request.getParameter("modulo"));
        turmaEscolhida = Integer.parseInt(request.getParameter("turma"));
        disciplinaEscolhida = Integer.parseInt(request.getParameter("disciplina"));
        
//        String mesEscolhido = request.getParameter("mesEscolhido");
        try {
            setDataEscolhida(Timestamp.valueOf(new Timestamp(Utilitario.convertDate(request.getParameter("data"), "dd/MM/yyyy").getTime()).toString()));
        } catch (Exception ex) {
            getErrors().add("Data inválida!");
        }
        

        preencherListaChaves(turmaEscolhida, disciplinaEscolhida, dataEscolhida); //cod_usuario,

        request.getSession().setAttribute("turmaEscolhida", turmaEscolhida);
        request.getSession().setAttribute("disciplinaEscolhida", disciplinaEscolhida);
         request.getSession().setAttribute("dataEscolhida", dataEscolhida);
//        request.getSession().setAttribute("mesEscolhido", mesEscolhido);
        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaChaves(int turmaEscolhida, int disciplinaEscolhida, Timestamp dataEscolhida) { //int cod_usuario, 

        ChaveDAO chaveDAO = new ChaveDAO();
        try {
            listaChaves = chaveDAO.listar(modulo, turmaEscolhida, disciplinaEscolhida, dataEscolhida);//cod_usuario,
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getListaPresenca() {
        return listaMes;
    }

    public List getListaChaves() {
        return listaChaves;
    }

    /**
     * @return the dataEscolhida
     */
    public Timestamp getDataEscolhida() {
        return dataEscolhida;
    }

    /**
     * @param dataEscolhida the dataEscolhida to set
     */
    public void setDataEscolhida(Timestamp dataEscolhida) {
        this.dataEscolhida = dataEscolhida;
    }
}
