package br.scontrol.actions.cadastro.conteudo;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.ConteudoDAO;
import br.scontrol.model.dto.ConteudoDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Excluir extends Action {

    ConteudoDTO conteudoDTO = new ConteudoDTO();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.conteudo.Listar");

//        conteudoDTO = (ConteudoDTO) request.getSession().getAttribute("conteudoDTO");

        int codigoConteudo = Integer.parseInt(request.getParameter("codigoConteudo"));
        conteudoDTO.setCodigoConteudo(codigoConteudo);

        excluirConteudo();

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    private void excluirConteudo() {

        ConteudoDAO conteudoDAO = new ConteudoDAO();
        try {
            conteudoDTO = conteudoDAO.excluir(conteudoDTO);
       } catch (SQLException ex) {
            getErrors().add("Chave estrangeira");
        }
    }
}

