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
    <script language="JavaScript" type="text/javascript">
        function click() {
            if (event.button==2) {
                alert('Botão desativado!')
            }
        }
        document.onmousedown=click
    </script>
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
                        <h1><center>Diário de Frequência</center></h1>
                        <form action="Controller.fwk" method="post" name="frmListar">
                            <input type="hidden" name="_action" />
                            <center>
                                <table>
                                    <tr>
                                        <td><input TYPE="button" VALUE="Menu" onclick='document.frmListar._action.value="HTML/menuProfessor/professor.jsp";document.frmListar.submit();' /></td>
                                        <td><input class="button space" type="button" value="Versão para Impressão" onclick="window.open('HTML/menuProfessor/relatorioMes.jsp','_blank');" /></td>
                                    </tr>
                                </table>
                                <table border=0 cellspacing="2" cellpadding="5">
                                    <tr>
                                        <th>Disciplina</th>
                                        <th>Data</th>
                                        <th>Emissão</th>
                                        <th>Turma</th>
                                        <th>Módulo</th>
                                        <th>Professor</th>
                                    </tr>
                                    <tr>
                                        <c:forEach begin="1" end="1" items="${action.lista}" var="chaveDTO">
                                            <td>
                                                <center><c:out value="${chaveDTO.disciplina}" /></center>
                                            </td>
                                            <td>
                                                <center><fmt:formatDate value="${chaveDTO.data}" pattern="dd/MM/yyyy" /></center>
                                            </td> 
                                            <td><center><%String dataAtual = new java.text.SimpleDateFormat("dd/MM/yyyy").format(new java.util.Date());%><%= dataAtual%></center></td>
                                            <td>
                                                <center><c:out value="${chaveDTO.turma}" /></center>
                                            </td>
                                            <td>
                                                <center><c:out value="${chaveDTO.modulo}" /></center>
                                            </td>
                                            <td>
                                                <center><c:out value="${usuarioDTO.nome}" /></center>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    <tr>
                                        <th>Nome do Aluno</th>
                                        <th>Matrícula</th>
                                        <th>Total de Presenças</th>
                                        <th>Total de Faltas</th>
                                        <th>Total de Aulas</th>
                                        <th>Média de Presença (%)</th>
                                    </tr>
                                    <c:forEach items="${action.lista}" var="relatorio">
                                        <tr>
                                            <td>
                                                <c:out value="${relatorio.usuario.nome}" />
                                            </td>
                                            <td>
                                                <center><c:out value="${relatorio.usuario.matricula}" /></center>
                                            </td>
                                            <td>
                                                <center><c:out value="${relatorio.presenca}" /></center>
                                            </td>
                                            <td>
                                                <center><c:out value="${relatorio.faltas}" /></center>
                                            </td>
                                            <td>
                                                <center><c:out value="${relatorio.totalAula}" /></center>
                                            </td>
                                            <td>
                                                <center><c:out value="${relatorio.mediaFaltas}" /></center>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </table>
                            </center>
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

                <!-- Please do not change or delete this link. Read the license! Thanks. :-) -->
                Criado por Danilo e Lore

            </div>
        </div>
        <!-- end footer -->
    </body>
</html>