package br.scontrol.actions.cadastro.relatorio;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.PresencaDAO;
import br.scontrol.model.dto.ChaveDTO;
import br.scontrol.model.dto.CursoDTO;
import br.scontrol.model.dto.RelatorioDTO;
import br.scontrol.model.dto.UsuarioDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.chave.ChaveHelper;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ConsultaRelatorio extends Action {
    int modulo;
    int turmaEscolhida;
    int disciplinaEscolhida;
    int cursoEscolhido;
    Timestamp dataEscolhida;
    UsuarioDTO usuarioDTO;
    private CursoDTO cursoDTO;
    RelatorioDTO relatorioDTO;
    private List lista = new ArrayList();
    RelatorioDTO cabecalho;
    private ChaveHelper chaveHelper = new ChaveHelper();
    ChaveDTO chaveDTO;
  
    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        modulo = Integer.parseInt(request.getParameter("modulo"));
        turmaEscolhida = Integer.parseInt(request.getParameter("turma"));
        disciplinaEscolhida = Integer.parseInt(request.getParameter("disciplina"));
        try {
            dataEscolhida = Timestamp.valueOf(new Timestamp(Utilitario.convertDate(request.getParameter("data"), "dd/MM/yyyy").getTime()).toString());
        } catch (Exception ex) {
            getErrors().add("Data inválida!");
        }
//        String mesEscolhido = request.getParameter("mesEscolhido");
//        String anoEscolhido = request.getParameter("anoEscolhido");
        usuarioDTO =  (UsuarioDTO) request.getSession().getAttribute("user");
     
        setNextPage("HTML/menuProfessor/listarRelatorio.jsp");

        preencherRelatorio(turmaEscolhida, disciplinaEscolhida, dataEscolhida);

        request.getSession().setAttribute("turmaEscolhida", turmaEscolhida);
        request.getSession().setAttribute("disciplinaEscolhida", disciplinaEscolhida);
        request.getSession().setAttribute("dataEscolhida", dataEscolhida);
//        request.getSession().setAttribute("mesEscolhido", mesEscolhido);
//        request.getSession().setAttribute("anoEscolhido", anoEscolhido);
        request.getSession().setAttribute("action", this);   
        
        return getNextPage();
    }

    private void preencherRelatorio(int turmaEscolhida, int disciplinaEscolhida, Timestamp dataEscolhida) {
        PresencaDAO presencaDAO = new PresencaDAO();
        try {
            lista = presencaDAO.selecionarRelatorio(modulo, turmaEscolhida, disciplinaEscolhida, dataEscolhida);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    
        public ChaveHelper getChaveHelper() {
        return chaveHelper;
    }

    public List getLista() {
        return lista;
    }

    public void setLista(List lista) {
        this.lista = lista;
    }

    
    public int getModulo() {
        return modulo;
    }

    public void setModulo(int modulo) {
        this.modulo = modulo;
    }

    public UsuarioDTO getUsuarioDTO() {
        return usuarioDTO;
    }

    public void setUsuarioDTO(UsuarioDTO usuarioDTO) {
        this.usuarioDTO = usuarioDTO;
    }

    /**
     * @return the relatorioDTO
     */
    public RelatorioDTO getRelatorioDTO() {
        return relatorioDTO;
    }

    /**
     * @param relatorioDTO the relatorioDTO to set
     */
    public void setRelatorioDTO(RelatorioDTO relatorioDTO) {
        this.relatorioDTO = relatorioDTO;
    }

    /**
     * @return the cabecalho
     */
    public RelatorioDTO getCabecalho() {
        return cabecalho;
    }

    /**
     * @param cabecalho the cabecalho to set
     */
    public void setCabecalho(RelatorioDTO cabecalho) {
        this.cabecalho = cabecalho;
    }

    /**
//     * @return the dataEscolhida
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

    /**
     * @return the cursoDTO
     */
    public CursoDTO getCursoDTO() {
        return cursoDTO;
    }

    /**
     * @param cursoDTO the cursoDTO to set
     */
    public void setCursoDTO(CursoDTO cursoDTO) {
        this.cursoDTO = cursoDTO;
    }
    
}
