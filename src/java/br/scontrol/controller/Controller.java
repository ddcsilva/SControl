package br.scontrol.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

/**
 * Classe respons�vel por instanciar as Actions da aplica��o
 *
 */
public class Controller extends HttpServlet
{
    String prefixoAction; // prefixo dos pacotes das classes Action
    String filesActionLess; // lista de extens�es dos arquivos sem Action

    public Controller()
    {
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException
    {
        Action action = null;
        String redirectTo = "";
        String clazz  = request.getParameter("_action"); // vari�vel da p�gina ( request ) com a action a ser executada
        String clazzExtension = clazz.substring( clazz.lastIndexOf(".") );
        // se o valor for uma p�gina .jsp/.html/.htm n�o executa a action, apenas faz o redirect
        
        if( clazz.indexOf(".jsp") >= 0 || 
            clazz.indexOf(".html") >= 0 || 
            clazz.indexOf(".htm") >= 0 || 
            filesActionLess.indexOf(clazzExtension) >= 0 )
        {
            redirectTo = clazz;
        } else
        {
            if(clazz == null)
            {
                System.out.println("*** CONTROLLER ERROR : Verify REQUEST Parameter : '_action' is missing. ");
                return;
            }
            action = createAction( clazz);
            if(action == null)
                throw new NullPointerException((new StringBuilder()).append("*** CONTROLLER ERROR : '_action' is not Action instance or is not a valid class : ").append(prefixoAction).append(clazz).append(" not found.").toString());
            redirectTo = action.execute(response, request);
        }
        try {
        request.getRequestDispatcher(redirectTo).forward(request, response);
        } catch (NullPointerException erro ){
                System.out.println("*** CONTROLLER ERROR : Verify if resource for redirecTo exists : " + redirectTo);
                throw new NullPointerException((new StringBuilder()).append("*** CONTROLLER ERROR : Verify if resource for redirecTo exists : " + redirectTo).toString());
        }
    }

    /**
     * Instancia Action a partir do nome
     * @param String - nome completo da classe Action . Ex : br.faetec.aplicacao.NomeDaClasse
     * @return Action - inst�ncia da Action
     */
    private Action createAction(String classe)
    {
        Action action = null;
        try
        {
            action = (Action)Class.forName((new StringBuilder()).append(prefixoAction).append(classe).toString()).newInstance();
        }
        catch(InstantiationException ex)
        {
            ex.printStackTrace();
        }
        catch(IllegalAccessException ex)
        {
            ex.printStackTrace();
        }
        catch(ClassNotFoundException ex)
        {
            ex.printStackTrace();
        }
        return action;
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException
    {
        processRequest(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException
    {
        processRequest(request, response);
    }

    public String getServletInfo()
    {
        return "Controller.fwk created by Pedro Quina";
    }

    public void init()
        throws ServletException
    {
        super.init();
        prefixoAction = (new StringBuilder()).append(getInitParameter("prefixAction")).append(".actions.").toString();
        filesActionLess = (new StringBuilder()).append(getInitParameter("filesActionLess")).toString();
        
        if (getInitParameter("prefixAction").equals(null)) prefixoAction = "";
        if (getInitParameter("filesActionLess").equals(null)) filesActionLess = "";
        
    }

}

/**
 * Exemplo de configura��o do 'web.xml' para o funcionamento do Controller
 *
    <servlet>
        <servlet-name>Controller</servlet-name>
        <servlet-class>br.faetec.aplicacaobasica.controller.Controller</servlet-class>
        <init-param>
            <description>prefixo das actions, para seguran�a do caminho do pacote</description>
            <param-name>prefixoAction</param-name>
            <param-value>br.faetec.aplicacaobasica</param-value>
        </init-param>
        <init-param>
            <description>lista de extens�es de arquivos sem action separados por v�rgula</description>
            <param-name>filesActionLess</param-name>
            <param-value>.jpg,.png,.jpeg</param-value>
        </init-param>
        <load-on-startup>1</load-on-startup>
        </servlet>
    <servlet-mapping>
        <servlet-name>Controller</servlet-name>
        <url-pattern>*.fwk</url-pattern>
    </servlet-mapping>
 
 **/



