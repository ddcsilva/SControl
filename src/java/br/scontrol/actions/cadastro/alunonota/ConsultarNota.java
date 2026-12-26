package br.scontrol.actions.cadastro.alunonota;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.NotaDAO;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ConsultarNota extends Action {
    private UsuarioDTO usuarioDTO;
    private List notas;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        usuarioDTO =  (UsuarioDTO) request.getSession().getAttribute("user");
        
        setNextPage("HTML/menuAluno/listar.jsp");

        preencherListaCursos();

        request.setAttribute("action", this);

        return getNextPage();
    }

    private void preencherListaCursos() {
        NotaDAO notaDAO = new NotaDAO();
        try {
            notas = notaDAO.selecionarLista(usuarioDTO.getCodigoUsuario());
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List getNotas() {
        return notas;
    }

    public void setNotas(List notas) {
        this.notas = notas;
    }

    public UsuarioDTO getUsuario() {
        return usuarioDTO;
    }

    public void setUsuario(UsuarioDTO usuario) {
        this.usuarioDTO = usuario;
    }
}

