package br.scontrol.actions.cadastro.alunoturma;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.AlunoTurmaDAO;
import br.scontrol.model.dto.AlunoTurmaDTO;
import br.scontrol.view.cadastro.alunoturma.AlunoTurmaHelper;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private AlunoTurmaHelper alunoTurmaHelper = new AlunoTurmaHelper();
    int verifica = 0;

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        AlunoTurmaDAO alunoTurmaDAO = new AlunoTurmaDAO();
        AlunoTurmaDTO alunoTurmaDTO = new AlunoTurmaDTO();

        setNextPage("Controller.fwk?_action=cadastro.usuario.ListarAluno");

        formularioParaAlunoTurmaDTO(request);


        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("Controller.fwk?_action=HTML/menuAlunoTurma/formulario.jsp");
        } else {

            try {
                alunoTurmaDTO = alunoTurmaDAO.verificar(getAlunoTurmaHelper().getAlunoTurmaDTO());
            } catch (SQLException ex) {
                Logger.getLogger(Gravar.class.getName()).log(Level.SEVERE, null, ex);
            }

            if (verifica != 1 && request.getParameter("aluno") != null) {
                if (alunoTurmaDTO != null) {
                    this.getErrors().add("Turma já cadastrada para este Aluno!");
                    request.setAttribute("action", this);
                    this.setNextPage("Controller.fwk?_action=HTML/menuAlunoTurma/formulario.jsp");
                } else {

                    try {
                        getAlunoTurmaHelper().setAlunoTurmaDTO(alunoTurmaDAO.gravar(getAlunoTurmaHelper().getAlunoTurmaDTO()));
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }
            } else {
                try {
                    getAlunoTurmaHelper().setAlunoTurmaDTO(alunoTurmaDAO.gravar(getAlunoTurmaHelper().getAlunoTurmaDTO()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }

        return getNextPage();
    }

    private void formularioParaAlunoTurmaDTO(HttpServletRequest request) {
        AlunoTurmaDTO alunoTurmaDTO = getAlunoTurmaHelper().getAlunoTurmaDTO();

        alunoTurmaDTO.setCodigoAlunoTurma(Integer.parseInt(request.getParameter("codigoAlunoTurma")));

        alunoTurmaDTO.getUsuarioDTO().setCodigoUsuario(Integer.parseInt(request.getParameter("aluno")));

        alunoTurmaDTO.getTurmaDTO().setCodigoTurma(Integer.parseInt(request.getParameter("turma")));
        verifica = (Integer.parseInt(request.getParameter("codigoModificacao")));
    }

    public AlunoTurmaHelper getAlunoTurmaHelper() {
        return alunoTurmaHelper;
    }
}
