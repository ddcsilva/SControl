package br.scontrol.actions.cadastro.presenca;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.PresencaDAO;
import br.scontrol.model.dto.ChaveDTO;
import br.scontrol.model.dto.PresencaDTO;
import br.scontrol.model.dto.UsuarioDTO;
import br.scontrol.view.cadastro.presenca.PresencaHelper;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Inserir extends Action {

    private PresencaHelper presencaHelper = new PresencaHelper();
    private PresencaDAO presencaDAO = new PresencaDAO();
    private List presencaAlunos = new ArrayList();
    private List totalPresenca = new ArrayList();

    @Override
    public String execute(HttpServletResponse response, HttpServletRequest request) {
        
        int codigoChave = Integer.valueOf(request.getParameter("codigoChave"));
        int quantidadeAluno = Integer.valueOf(request.getParameter("tamanho"));
        String disciplina = request.getParameter("disciplina");
        ChaveDTO chave = new ChaveDTO();
        chave.setCodigoChave(codigoChave);

        UsuarioDTO usuario;
        
        int codigoAluno;
        String primeiraAulaAuxiliar;
        String segundaAulaAuxiliar;
        String terceiraAulaAuxiliar;
        String quartaAulaAuxiliar;
        int presenca;
        int somaAula;
        PresencaDTO presencaDTO;
        PresencaDTO presencaDTOAuxiliar;

        for (int index = 0; index < quantidadeAluno; index++) {
            presencaDTO = new PresencaDTO();
            usuario = new UsuarioDTO();
            somaAula = 0;
            codigoAluno = Integer.valueOf(request.getParameter("codigoUsuario"+ index));
            primeiraAulaAuxiliar = request.getParameter("primeiraaula"+ index);
            segundaAulaAuxiliar = request.getParameter("segundaaula"+ index);
            terceiraAulaAuxiliar = request.getParameter("terceiraaula"+ index);
            quartaAulaAuxiliar = request.getParameter("quartaaula"+ index);

            if(primeiraAulaAuxiliar != null)
                somaAula += 1;

            if(segundaAulaAuxiliar != null)
                somaAula += 1;

            if(terceiraAulaAuxiliar != null)
                somaAula += 1;

            if(quartaAulaAuxiliar != null)
                somaAula += 1;

            usuario.setCodigoUsuario(codigoAluno);
            try {
                presencaDTO.setChaveDTO(chave);
                presencaDTO.setUsuarioDTO(usuario);
                
                presencaDTOAuxiliar = presencaDAO.selecionarLazyAttributes(presencaDTO);
                if(presencaDTOAuxiliar == null){
                    presencaDTO.setCodigoPresenca(-1);
                    presencaDTO.setPresenca(somaAula);
                    presencaDTO.setTotalAula(4);
                    presencaDAO.gravar(presencaDTO);
                    presencaDTO = presencaDAO.selecionarLazyAttributes(presencaDTO);
                    totalPresenca.add(presencaDAO.calculoPresenca(presencaDTO));
                    presencaAlunos.add(presencaDTO);
                }else{
                    presencaDTO = presencaDTOAuxiliar;
                    presencaDTO.setPresenca(somaAula);
                    presencaDTO.setTotalAula(4);
                    presencaDAO.gravar(presencaDTO);
                    totalPresenca.add(presencaDAO.calculoPresenca(presencaDTO));
                    presencaAlunos.add(presencaDTO);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        setNextPage("HTML/menuFrequencia/listarPresenca.jsp");

        
        request.getSession().setAttribute("action", this);
        request.getSession().setAttribute("disciplina", disciplina);

        return getNextPage();
    }

    public PresencaHelper getPresencaHelper() {
        return presencaHelper;
    }

    public List getPresencaAlunos() {
        return presencaAlunos;
    }

    public PresencaDAO getPresencaDAO() {
        return presencaDAO;
    }

    public List getTotalPresenca() {
        return totalPresenca;
    }
}