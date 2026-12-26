<%@page contentType="text/html" pageEncoding="UTF-8"%>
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
        <%@include file="/WEB-INF/estilo.jspf" %>
    </head>
    <body>
        <!-- topo -->
        <div id="logo">
            <a href="#">S-Control</a>
        </div>
        <div id="logo_content">
            <a href="#">Caderneta Escolar Automatizada</a>
        </div>
        <div id="header">
            <div id="left_header"></div>
            <div id="right_header"></div>
        </div>
        <jsp:include page="/WEB-INF/menu.jsp" />
        <!--fim topo -->
        <!-- corpo -->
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
                        <h1><span>Painel do Administrador</span></h1>
                        <p>Em <strong>Cadastros</strong>, mantenha os usuários, cursos, disciplinas, turmas e módulos. Em <strong>Vínculos</strong>, associe alunos e professores às turmas e disciplinas aos cursos. Em <strong>Relatórios</strong>, consulte as listas em PDF.</p>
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
        <!-- fim corpo -->
        <!-- rodapé -->
        <div id="footer">
            <div id="left_footer">
                &copy; Copyright 2010 <b>S-Control</b>
            </div>
            <div id="right_footer">
                Criado por Danilo e Lore
            </div>
        </div>
        <!-- fim rodapé -->
    </body>
</html>