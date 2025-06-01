package br.scontrol.actions.cadastro.chave;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ChaveDAO;
import br.scontrol.model.dto.ChaveDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.chave.ChaveHelper;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar2 extends Action {

    private ChaveHelper chaveHelper = new ChaveHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.chave.Listar"); //.conteudo.Inserir
        try {
            formularioParaChaveDTO(request);
        } catch (ParseException ex) {
            Logger.getLogger(Gravar2.class.getName()).log(Level.SEVERE, null, ex);
        }

        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("Controller.fwk?_action=HTML/menuProfessor/diario.jsp");
        } else {
            gravarChave();
            request.getSession().setAttribute("chaveDTO", getChaveHelper().getChaveDTO());
        }

        return getNextPage();
    }

    private void gravarChave() {

        ChaveDAO chaveDAO = new ChaveDAO();
        try {
            getChaveHelper().setChaveDTO(chaveDAO.gravar(getChaveHelper().getChaveDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void formularioParaChaveDTO(HttpServletRequest request) throws ParseException {
        ChaveDTO chaveDTO = getChaveHelper().getChaveDTO();

        chaveDTO.setCodigoChave(Integer.parseInt(request.getParameter("codigoChave")));

        chaveDTO.getTurmaDTO().setCodigoTurma(Integer.parseInt(request.getParameter("turma")));

        chaveDTO.getModuloDTO().setCodigoModulo(Integer.parseInt(request.getParameter("modulo")));

        chaveDTO.getDisciplinaDTO().setCodigoDisciplina(Integer.parseInt(request.getParameter("disciplina")));

        try {
            chaveDTO.setData(new Timestamp(Utilitario.convertDate(
                    request.getParameter("data"), "dd/MM/yyyy").getTime()));
        } catch (Exception ex) {
            getErrors().add("Data inválida!");
        }
    }

    public ChaveHelper getChaveHelper() {
        return chaveHelper;
    }
} 
