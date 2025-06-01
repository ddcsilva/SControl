/*
 * ControllerAjax.java
 *
 * Created on 19 de Setembro de 2007, 13:39
 */
package br.scontrol.controller;

import java.io.*;

import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.*;
import javax.servlet.http.*;

/**
 *
 * @author pedro.quina
 * @version
 */
public class ControllerAjax extends HttpServlet {

    String prefixoAction; // prefixo dos pacotes das classes Action
    String filesActionLess; // lista de extens�es dos arquivos sem Action

    public ControllerAjax() {
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        ActionAjax actionAjax = null;
        String clazz = request.getParameter("_action"); // nome da classe
        String methodName = request.getParameter("_method"); // nome do método

        if (clazz == null) {
            System.out.println("*** AJAX ERROR : Verify REQUEST Parameter : '_action' is missing. ");
            return;
        }
        actionAjax = createAction(clazz);
        actionAjax.setRequest(request);
        actionAjax.setResponse(response);
        if (actionAjax == null) {
            throw new NullPointerException((new StringBuilder()).append("*** AJAX ERROR : '_action' is not ActionAjax instance or is not a valid class : ").append(prefixoAction).append(clazz).append(" not found.").toString());
        }
        Object stringData = null;
        try {
            Method m = actionAjax.getClass().getDeclaredMethod(methodName, new Class[]{});
            stringData = m.invoke(actionAjax, new Object[]{});

        } catch (Exception ex) {
            System.out.println("*** AJAX ERROR : Trying execute method :" + methodName + "()");
            Logger.getLogger(ControllerAjax.class.getName()).log(Level.SEVERE, null, ex);
        }

        out.print((String) stringData); // valor de retorno para a página
        out.close();
    }

    /**
     * Instancia Action a partir do nome
     * @param String - nome completo da classe Action . Ex : br.faetec.aplicacao.NomeDaClasse
     * @return Action - inst�ncia da Action
     */
    private ActionAjax createAction(String classe) {
        ActionAjax actionService = null;
        try {
            actionService = (ActionAjax) Class.forName((new StringBuilder()).append(prefixoAction).append(classe).toString()).newInstance();
        } catch (InstantiationException ex) {
            ex.printStackTrace();
        } catch (IllegalAccessException ex) {
            ex.printStackTrace();
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
        }
        return actionService;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Ajax.ajx created by Pedro Quina";
    }

    @Override
    public void init()
            throws ServletException {
        super.init();
        prefixoAction = (new StringBuilder()).append(getInitParameter("prefixAction")).append(".actions.").toString();
        filesActionLess = (new StringBuilder()).append(getInitParameter("filesActionLess")).toString();
    }
}
