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
    <link href="CSS/style.css" rel="stylesheet" type="text/css" /></head>
    <body>
        <!-- topo -->
        <div id="logo"><a href="#">S-Control</a></div>
        <div id="logo_content"><a href="#">Caderneta Escolar Automatizada</a></div>
        <div id="header">
            <div id="left_header"></div>
            <div id="right_header"></div>
        </div>
        <div id="menu">
            <ul>
                <li><a href="Controller.fwk?_action=HTML/menuProfessor/professor.jsp">Principal</a></li>
                <li><a href="Controller.fwk?_action=HTML/menuProfessor/notas.jsp">Notas</a></li>
                <li><a href="Controller.fwk?_action=HTML/menuProfessor/presencas.jsp">Frequência</a></li>
                <li><a href="Controller.fwk?_action=login.Logoff">Logoff</a></li>
            </ul>
        </div>
        <!--fim topo -->
        <!-- main -->
        <c:if test="${action != null && action.errorsSize>0}">
            <p class='erroP'><c:out value="Erro" default="Erro"/></p>
            <ul>
                <c:forEach items="${action.errors}" var="erro">
                    <li class='erroLI'><c:out value="${erro}" default="" /></li>
                </c:forEach>
            </ul>
        </c:if>
        <form action="Controller.fwk" method="POST" name="frm" ONSUBMIT="return validaForm()">
        <input type="hidden" name="_action" value="cadastro.nota.Gravar">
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
                        <h1><span>Escolha a Disciplina para Lançar as Notas:</span></h1>
                        Disciplinas:
                        <p>
                            <tr>
                                <td>
                                    <select name='disciplina'>
                                        <option value='-1'>Escolha a Disciplina:</option>
                                        <c:forEach items='${action.DsciplinaHelper.opcoesDisciplinas}' var='opcao'>
                                            <option value='<c:out value="${opcao.value}"/>'
                                                    ><c:if test='${opcao.selected}'>selected</c:if>
                                            <c:out value="${opcao.label}"/></option>
                                        </c:forEach>
                                    </select>
                                </td>
                            </tr> ou... por enqto:
   <li><a href="Controller.fwk?_action=HTML/menuNota/listar.jsp">Notas</a></li>
                        </p>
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
        </div></input></form>
        <!-- end main -->
        <!-- footer -->
        <div id="footer">
            <div id="left_footer">&copy; Copyright 2010 <b>S-Control</b> </div>
            <div id="right_footer">

                <!-- Please do not change or delete this link. Read the license! Thanks. :-) -->
                Criado por Danilo e Lore

            </div>
        </div>
        <!-- end footer -->
    </body>
</html>