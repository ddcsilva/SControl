package br.scontrol.actions.cadastro.nota;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.CursoDAO;
import br.scontrol.model.dao.DisciplinaDAO;
import br.scontrol.model.dao.NotaDAO;
import br.scontrol.model.dao.TurmaDAO;
import br.scontrol.model.dao.UsuarioDAO;
import br.scontrol.model.dto.CursoDTO;
import br.scontrol.model.dto.DisciplinaDTO;
import br.scontrol.model.dto.NotaDTO;
import br.scontrol.model.dto.TurmaDTO;
import br.scontrol.model.dto.UsuarioDTO;
import br.scontrol.util.Utilitario;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private NotaDAO notaDAO = new NotaDAO();
    private NotaDTO notaDTO = new NotaDTO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private CursoDAO cursoDAO = new CursoDAO();
    private DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
    private TurmaDAO turmaDAO = new TurmaDAO();
    private List listaNotas = new ArrayList();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        int codigoCurso = Integer.valueOf(request.getParameter("curso"));
        int codigoDisciplina = Integer.valueOf(request.getParameter("disciplina"));
        int codigoTurma = Integer.valueOf(request.getParameter("turma"));
        int quantidadeAluno = Integer.valueOf(request.getParameter("tamanho"));

        CursoDTO cursoDTO = new CursoDTO();
        DisciplinaDTO disciplinaDTO = new DisciplinaDTO();
        TurmaDTO turmaDTO = new TurmaDTO();
        try{
            cursoDTO.setCodigoCurso(codigoCurso);
            disciplinaDTO.setCodigoDisciplina(codigoDisciplina);
            turmaDTO.setCodigoTurma(codigoTurma);

            cursoDTO = cursoDAO.selecionar(cursoDTO);
            disciplinaDTO = disciplinaDAO.selecionar(disciplinaDTO);
            turmaDTO = turmaDAO.selecionar(turmaDTO);

        }catch(SQLException e){
            e.printStackTrace();
        }

        UsuarioDTO usuarioDTO;
        NotaDTO notasDTO;

        int codigoAluno;
        String nota;
        for (int index = 0; index < quantidadeAluno; index++) {
            codigoAluno = Integer.valueOf(request.getParameter("codigoAluno"+ index));
            nota = request.getParameter("nota"+ index);
    
            usuarioDTO = new UsuarioDTO();
            usuarioDTO.setCodigoUsuario(codigoAluno);
            try{
                usuarioDTO = usuarioDAO.selecionar(usuarioDTO);
            }catch (SQLException e){
                e.printStackTrace();
            }

            notasDTO = new NotaDTO();

            notasDTO.setUsuarioDTO(usuarioDTO);
            notasDTO.setCursoDTO(cursoDTO);
            notasDTO.setDisciplinaDTO(disciplinaDTO);
            notasDTO.setTurmaDTO(turmaDTO);
            notasDTO.setNota(nota);

            listaNotas.add(notasDTO);
            try {
                NotaDTO notaAuxiliar = notaDAO.selecionar(codigoAluno, codigoDisciplina, codigoCurso);
                if (notaAuxiliar == null)
                    notasDTO.setCodigoNota(-1);

                else
                    notasDTO.setCodigoNota(notaAuxiliar.getCodigoNota());
                       

                notaDAO.gravar(notasDTO);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }


        setNextPage("HTML/menuNota/listarNotas.jsp");

        request.getSession().setAttribute("tamanho", quantidadeAluno);
        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public List getListaNotas() {
        return listaNotas;
    }

    public void setListaNotas(List listaNotas) {
        this.listaNotas = listaNotas;
    }
}