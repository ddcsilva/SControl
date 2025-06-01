<%@page contentType="text/html" pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN"
    "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">

<%
//Verifica se está logado
            if (session.getValue("sessaoUsuarioLogado") == null) {
                request.getSession().setAttribute("sessaoMensagem", "Você não está logado, utilize o formulário abaixo.");
                pageContext.forward("/HTML/erro/erro.jsp");
            }
%>

<html xmlns="http://www.w3.org/1999/xhtml">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
        <title>.:: S-Control ::.</title>
        <link href="CSS/style.css" rel="stylesheet" type="text/css" />
        <script language="javascript" src="javaScript/formatadado.js" type="text/javascript"></script>
        <link href="styles.css" rel="stylesheet" type="text/css" media="screen" />
        <!-- calendar stylesheet -->
        <link rel="stylesheet" type="text/css" media="all" href="include/jscalendar-0.9.3/calendar-win2k-cold-1.css" title="win2k-cold-1" />
        <!-- main calendar program -->
        <script type="text/javascript" src="include/jscalendar-0.9.3/calendar.js"></script>

        <!-- language for the calendar -->
        <script type="text/javascript" src="include/jscalendar-0.9.3/lang/calendar-br.js"></script>

        <!-- the following script defines the Calendar.setup helper function, which makes
       adding a calendar a matter of 1 or 2 lines of code. -->
        <script type="text/javascript" src="include/jscalendar-0.9.3/calendar-setup.js"></script>
    </head>
    <body>
        <!-- topo -->
        <div id="logo"><a href="#">S-Control</a></div>
        <div id="logo_content"><a href="#">Caderneta Escolar Automatizada</a></div>
        <div id="header">
            <div id="left_header"></div>
            <div id="right_header"></div>
        </div>
        <!--fim topo -->
        <!-- main -->
        <div id="content">
            <div id="content_top">
                <div id="content_top_left"></div>
                <div id="content_top_right"></div>
            </div>
            <div id="content_body">
                <div id="text">
                    <div id="text_top">
                        <div id="text_top_left"></div>
                        <div id="text_top_right"></div>
                    </div>
                    <div id="text_body">
                        <h1><center>Consulta de Faltas:</center></h1>

                        <form action="Controller.fwk" method="post" name="frmDiario">
                            <input type="hidden" name="_action" value="cadastro.alunofalta.ConsultaFalta" />

                            <table cellspacing="3" cellpadding="0" width="95%" align="CENTER" border="0">
                                <tr>
                                    <td><center>
                                        Esta área será utilizada pelo aluno para consultar as
                                        <strong> faltas do curso por Módulo</strong>.
                                        <br />
                                        <strong> Atenção: </strong> selecione o
                                        <strong> Módulo </strong> para consultar suas faltas.
                                        </center> </td>
                                </tr>
                                <tr>
                                    <td>
                                        <c:if test="${action != null && action.errorsSize>0}">
                                            <center>
                                                <ul>
                                                    <c:forEach items="${action.errors}" var="erro">
                                                        <font color="red"><center><b> <li class='erroLI'><c:out value="${erro}" default="" /></li></b></center></font>
                                                    </c:forEach>
                                                </ul>
                                            </center>
                                        </c:if>
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="2">

                                        <table width="100%" border="0" align="center">
                                            <tr>
                                                <td align="right" width="45%">
                                                </td>
                                                <td width="70%">
                                                    <select name='modulo'>
                                                        <c:forEach items='${action.chaveHelper.opcoesListarModulo}' var='opcao'>
                                                            <option value='<c:out value="${opcao.value}"/>'
                                                                    <c:if test='${opcao.selected}'>selected</c:if>
                                                                    ><c:out value="${opcao.label}"/></option>
                                                        </c:forEach>
                                                    </select>
                                                </td>
                                            </tr>


                                        </table>

                                    </td>
                                </tr>
                                <tr>
                                    <td align="center">
                                        Após selecionar o módulo, clique no botão "Consultar"
                                    </td>
                                </tr>

                                <table align="center">
                                    <tr>
                                        <td>
                                            <input type="button" value="Voltar" onclick="document.frmDiario._action.value='Controller.fwk?_action=HTML/menuAluno/selecao.jsp';document.frmDiario.submit();" />
                                        </td>
                                        <td>
                                            <input type="submit" value="Consultar" />
                                        </td>
                                    </tr>
                                </table>
                            </table>
                        </form>

                        <div id="foot_text"></div>
                    </div>
                    <div id="text_bottom">
                        <div id="text_bottom_left"></div>
                        <div id="text_bottom_right"></div>
                    </div>
                </div>
            </div>
            <div id="content_bottom">
                <div id="content_bottom_left"></div>
                <div id="content_bottom_right"></div>
            </div>
        </div>
        <!-- end main -->
        <!-- footer -->
        <div id="footer">
            <div id="left_footer">&copy; Copyright 2010 <b>S-Control</b> </div>
            <div id="right_footer">

                Criado por Danilo e Lore

            </div>
        </div>
        <!-- end footer -->
    </body>
</html>