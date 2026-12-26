package br.scontrol.actions.cadastro.presenca;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.AlunoTurmaDAO;
import br.scontrol.actions.cadastro.chave.Diario;
import br.scontrol.model.dao.PresencaDAO;
import br.scontrol.model.dto.AlunoTurmaDTO;
import br.scontrol.model.dto.PresencaDTO;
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
    private final List<Integer> presencas = new ArrayList<Integer>();

    public List<Integer> getPresencas() {
        return presencas;
    }
    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        Diario.preparar(request);
        try {
            chave = Diario.aula(request, Integer.parseInt(request.getParameter("codigoChave")));
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao consultar a aula.", ex);
        }
        preencherListaAlunos(chave.getTurmaDTO().getCodigoTurma());
        tamanho = alunos.size();
        request.setAttribute("action", this);
        return "HTML/menuFrequencia/listarAlunos.jsp";
    }

    private void preencherListaAlunos(int codigoTurma) {
        AlunoTurmaDAO alunoDAO = new AlunoTurmaDAO();
        try {
            alunos = alunoDAO.selecionarLazyAttributes(codigoTurma);
            PresencaDAO dao = new PresencaDAO();
            for (Object item : alunos) {
                PresencaDTO registro = new PresencaDTO();
                registro.setChaveDTO(chave);
                registro.setUsuarioDTO(((AlunoTurmaDTO) item).getUsuarioDTO());
                PresencaDTO anterior = dao.selecionarLazyAttributes(registro);
                presencas.add(anterior == null ? 4 : anterior.getPresenca());
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao consultar a frequência.", ex);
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

