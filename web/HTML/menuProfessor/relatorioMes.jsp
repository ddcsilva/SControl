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
        <center><img alt="Detalhes" SRC="/SControl/imagens/logo_faetec.png" border="0"/></center>
    </head>
    <script language="JavaScript" type="text/javascript">
        function click() {
            if (event.button==2) {
                alert('Botão desativado!')
            }
        }
        document.onmousedown=click
    </script>


    <body>

        <h3><center>Diário de Frequência</center></h3>
        <form action="Controller.fwk" method="post" name="frmListar">
            <input type="hidden" name="_action" />
            <center>
                <table>
                    <tr><td>
                        <img alt="Imrpimir" SRC="/SControl/imagens/print.gif" border="0"  onclick="window.print();" />
                        </td>
                    </tr>
                </table>
                &nbsp;&nbsp;&nbsp;
                <table border=1 cellspacing="2" cellpadding="3">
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

    </body>
</html>