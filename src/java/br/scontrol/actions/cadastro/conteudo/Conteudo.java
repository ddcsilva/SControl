package br.scontrol.actions.cadastro.conteudo;

import br.scontrol.actions.cadastro.chave.Diario;
import br.scontrol.model.dao.ConteudoDAO;
import br.scontrol.model.dto.ConteudoDTO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;

enum Conteudo {
    NOVO, EDITAR, GRAVAR, ATUALIZAR, EXCLUIR;

    String executar(HttpServletRequest req) {
        Diario.preparar(req);
        int codigo = Integer.parseInt(req.getParameter("codigoChave"));
        ConteudoDAO dao = new ConteudoDAO();
        try {
            ConteudoDTO item = new ConteudoDTO();
            item.setCodigoConteudo(this == NOVO ? -1 : Integer.parseInt(req.getParameter("codigoConteudo")));
            item.setChaveDTO(Diario.aula(req, codigo));
            item.setUsuarioDTO(Diario.usuario(req));
            if (this == EXCLUIR) {
                dao.excluir(item);
                req.setAttribute("mensagem", "Conteúdo excluído com sucesso.");
            } else if (this == NOVO || this == EDITAR) {
                req.setAttribute("item", this == NOVO ? item : dao.selecionar(item));
                return "HTML/menuConteudo/formulario.jsp";
            } else {
                String texto = req.getParameter("conteudo");
                String obs = req.getParameter("observacao");
                item.setConteudo(texto == null ? "" : texto.trim());
                item.setObservacao(obs == null ? "" : obs.trim());
                if (item.getConteudo().isEmpty() || item.getConteudo().length() > 255 || item.getObservacao().length() > 255) {
                    req.setAttribute("erro", "Informe o conteúdo. Cada campo aceita até 255 caracteres.");
                    req.setAttribute("item", item);
                    return "HTML/menuConteudo/formulario.jsp";
                }
                dao.gravar(item);
                req.setAttribute("mensagem", "Conteúdo gravado com sucesso.");
            }
            return Diario.abrir(req, codigo, true);
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao acessar o conteúdo.", ex);
        }
    }
}
