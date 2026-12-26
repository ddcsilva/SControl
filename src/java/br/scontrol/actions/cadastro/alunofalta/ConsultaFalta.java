package br.scontrol.actions.cadastro.alunofalta;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.DisciplinaDAO;
import br.scontrol.model.dao.ModuloDAO;
import br.scontrol.model.dto.ModuloDTO;
import br.scontrol.model.dao.PresencaDAO;
import br.scontrol.model.dto.DisciplinaDTO;
import br.scontrol.model.dto.PresencaDTO;
import br.scontrol.model.dto.TotalPresencao;
import br.scontrol.model.dto.UsuarioDTO;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ConsultaFalta extends Action {
    private UsuarioDTO usuarioDTO;
    private List faltas;
    private List listaDisciplinas;
    private List listaFaltas;
    private int numeroAula;
    private int numeroFalta;
    private int modulo;
    

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        PresencaDTO presenca;
        DisciplinaDTO disciplina;
        modulo = Integer.parseInt(request.getParameter("modulo"));

        usuarioDTO =  (UsuarioDTO) request.getSession().getAttribute("user");

        setNextPage("HTML/menuAluno/listarFaltas.jsp");

        ModuloDTO periodo = new ModuloDTO();
        periodo.setCodigoModulo(modulo);
        try {
            periodo = new ModuloDAO().selecionar(periodo);
            if (periodo == null) throw new IllegalArgumentException("Módulo inválido.");
            request.setAttribute("periodo", periodo);
        } catch (SQLException ex) {
            throw new IllegalStateException("Não foi possível consultar o módulo.", ex);
        }
        preencherListaCursos();
        preencherDisciplinas();
        TotalPresencao totalPresenca;
        numeroAula = 0;
        numeroFalta = 0;
        listaFaltas = new ArrayList();
        for (Object disciplinaObjeto : listaDisciplinas){
            disciplina = (DisciplinaDTO) disciplinaObjeto;
            totalPresenca = new TotalPresencao();
            totalPresenca.setDisciplina(disciplina);
            for (Object objeto : faltas) {
                presenca = (PresencaDTO) objeto;
                if(presenca.getChaveDTO().getDisciplinaDTO().getCodigoDisciplina() == disciplina.getCodigoDisciplina()){
                    numeroAula += presenca.getTotalAula();
                    numeroFalta += presenca.getPresenca();
                }
            }
            totalPresenca.setNumeroAula(numeroAula);
            totalPresenca.setFaltas(numeroAula - numeroFalta);
            if (numeroAula > 0) listaFaltas.add(totalPresenca);
            numeroAula = 0;
            numeroFalta = 0;
        }       

        request.setAttribute("action", this);

        return getNextPage();
    }

    private void preencherDisciplinas(){
        DisciplinaDAO disciplina = new DisciplinaDAO();

        try {
            listaDisciplinas = disciplina.listar("");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void preencherListaCursos() {
        PresencaDAO presencaDAO = new PresencaDAO();
        try {
            faltas = presencaDAO.selecionarLista(usuarioDTO.getCodigoUsuario(), modulo);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public int getNumeroAula() {
        return numeroAula;
    }

    public void setNumeroAula(int numeroAula) {
        this.numeroAula = numeroAula;
    }

    public int getNumeroFalta() {
        return numeroFalta;
    }

    public void setNumeroFalta(int numeroFalta) {
        this.numeroFalta = numeroFalta;
    }

    public List getFaltas() {
        return faltas;
    }

    public void setFaltas(List faltas) {
        this.faltas = faltas;
    }

    public UsuarioDTO getUsuario() {
        return usuarioDTO;
    }

    public void setUsuario(UsuarioDTO usuario) {
        this.usuarioDTO = usuario;
    }

    public List getListaDisciplinas() {
        return listaDisciplinas;
    }

    public void setListaDisciplinas(List listaDisciplinas) {
        this.listaDisciplinas = listaDisciplinas;
    }

    public List getListaFaltas() {
        return listaFaltas;
    }

    public void setListaFaltas(List listaFaltas) {
        this.listaFaltas = listaFaltas;
    }

    public UsuarioDTO getUsuarioDTO() {
        return usuarioDTO;
    }

    public void setUsuarioDTO(UsuarioDTO usuarioDTO) {
        this.usuarioDTO = usuarioDTO;
    }
}

