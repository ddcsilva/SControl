package br.scontrol.actions.cadastro.cursodisciplina;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDisciplinaDAO;
import br.scontrol.model.dto.CursoDisciplinaDTO;
import br.scontrol.view.cadastro.cursodisciplina.CursoDisciplinaHelper;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Gravar extends Action {

    private CursoDisciplinaHelper cursoDisciplinaHelper = new CursoDisciplinaHelper();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage("Controller.fwk?_action=cadastro.cursodisciplina.ListarCurso");

        formularioParaCursoDisciplinaDTO(request);

        if (getErrorsSize() > 0) {
            request.getSession().setAttribute("action", this);
            setNextPage("Controller.fwk?_action=HTML/menuCursoDisciplina/formulario.jsp");
        } else {
                gravarCursoDisciplina();

                 }

        return getNextPage();
    }
//            try {
//                cursoDisciplinaDTO = cursoDisciplinaDAO.verificar(getCursoDisciplinaHelper().getCursoDisciplinaDTO());
//            } catch (SQLException ex) {
//                Logger.getLogger(Gravar.class.getName()).log(Level.SEVERE, null, ex);
//            }
//            if (cursoDisciplinaDTO != null) {
//                this.getErrors().add("Turma já cadastrada!");
//                request.setAttribute("action", this);
//                this.setNextPage("Controller.fwk?_action=HTML/menuCursoDisciplina/formulario.jsp");
//            } else {
//
//                try {
//                    getCursoDisciplinaHelper().setCursoDisciplinaDTO(cursoDisciplinaDAO.gravar(getCursoDisciplinaHelper().getCursoDisciplinaDTO()));
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
     private void gravarCursoDisciplina() {

        CursoDisciplinaDAO cursoDisciplinaDAO = new CursoDisciplinaDAO();
        try {
            getCursoDisciplinaHelper().setCursoDisciplinaDTO(cursoDisciplinaDAO.gravar(getCursoDisciplinaHelper().getCursoDisciplinaDTO()));
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

        private void formularioParaCursoDisciplinaDTO(HttpServletRequest request) {
            
        CursoDisciplinaDTO cursoDisciplinaDTO = getCursoDisciplinaHelper().getCursoDisciplinaDTO();

        cursoDisciplinaDTO.setCodigoCursoDisciplina(Integer.parseInt(request.getParameter("codigoCursoDisciplina")));

        cursoDisciplinaDTO.getCursoDTO().setCodigoCurso(Integer.parseInt(request.getParameter("curso")));

        cursoDisciplinaDTO.getDisciplinaDTO().setCodigoDisciplina(Integer.parseInt(request.getParameter("disciplina")));
//        if (cursoDisciplinaDTO.getDisciplinaDTO().getCodigoDisciplina() == -1) {
//            getErrors().add("Campo Disciplina é obrigatório");
//        }

    }

    public CursoDisciplinaHelper getCursoDisciplinaHelper() {
        return cursoDisciplinaHelper;
    }
}
