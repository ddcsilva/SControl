package br.scontrol.controller;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Classe base para as Actions
 *
 *
 */
public abstract class Action
{

    private List errors; // armazena a lista de erros ocorridos na Action
    private String nextPage; // pr�xima p�gina 
    
    /**
     * M�todo chamado pelo Controller ao instanciar a Action
     * @param HttpServletResponse
     * @param HttpServletRequest
     * @return String - pr�xima p�gina a ser exibida
     */
    public String execute(HttpServletResponse response, HttpServletRequest request)
    {
        return "";
    }

    public List getErrors() {
        if ( errors == null) errors = new ArrayList();
        return errors;
    }

    public void setErros(List errors) {
        this.errors = errors;
    }

    public String getNextPage() {
        return nextPage;
    }

    public void setNextPage(String proximaPagina) {
        this.nextPage = proximaPagina;
    }
    
    public int getErrorsSize(){
        return getErrors().size();
    }
    
    
}
