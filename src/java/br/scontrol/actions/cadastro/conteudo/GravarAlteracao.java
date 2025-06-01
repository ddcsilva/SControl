package br.scontrol.actions.cadastro.conteudo;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ConteudoDAO;
import br.scontrol.model.dto.ConteudoDTO;
import br.scontrol.util.Utilitario;
import br.scontrol.view.cadastro.conteudo.ConteudoHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class GravarAlteracao extends Action {

    private ConteudoHelper conteudoHelper = new ConteudoHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        ConteudoDAO conteudoDAO = new ConteudoDAO();
        ConteudoDTO conteudoDTO = new ConteudoDTO();

        setNextPage("Controller.fwk?_action=cadastro.conteudo.Listar");

       formularioParaConteudoDTO(request);

        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("Controller.fwk?_action=HTML/menuConteudo/formulario.jsp");
        } else {
            gravarConteudo();
        }

        return getNextPage();
    }

    private void gravarConteudo() {

        ConteudoDAO conteudoDAO = new ConteudoDAO();
        try {
            getConteudoHelper().setConteudoDTO(conteudoDAO.gravar(getConteudoHelper().getConteudoDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public ConteudoDTO formularioParaConteudoDTO(HttpServletRequest request) {
        ConteudoDTO conteudoDTO = getConteudoHelper().getConteudoDTO();

        conteudoDTO.setCodigoConteudo(Integer.parseInt(request.getParameter("codigoConteudo")));
//        conteudoDTO.getChaveDTO().setCodigoChave(Integer.parseInt(request.getParameter("codigoChave")));
//        conteudoDTO.getUsuarioDTO().setCodigoUsuario(Integer.parseInt(request.getParameter("codigoUsuario")));
        conteudoDTO.setConteudo(request.getParameter("conteudo"));
        if (Utilitario.isEmpty(conteudoDTO.getConteudo())) {
            getErrors().add("Campo CONTEÚDO é obrigatório");
        }
                conteudoDTO.setObservacao(request.getParameter("observacao"));

        return conteudoDTO;
    }

    public ConteudoHelper getConteudoHelper() {
        return conteudoHelper;
    }
} 
