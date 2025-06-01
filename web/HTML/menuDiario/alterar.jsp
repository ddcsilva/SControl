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
                        <h1><center>Alterar a Frequência e Acessar Conteúdo:</center></h1>

                        <form action="Controller.fwk" method="post" name="frmDiario">
                            <input type="hidden" name="_action" value="cadastro.presenca.ListarAlunos" />
                           
                            <center>
                                <table border=0 cellspacing="2" cellpadding="5">
                                    <tr>
                                        <th>Código</th>
                                        <th>Turma</th>
                                        <th>Módulo</th>
                                        <th>Disciplina</th>
                                        <th>Data</th>
                                    </tr>
                                        <tr>
                                            <td>
                                                <input type="hidden" name="codigoChave" value="${action.chaveHelper.chaveDTO.codigoChave}"/>
                                                <center><c:out value="${action.chaveHelper.chaveDTO.codigoChave}" /></center>
                                            </td>
                                            <td>
                                                <input type="hidden" name="codigoTurma" value="${action.chaveHelper.chaveDTO.turmaDTO.codigoTurma}"/>
                                                <center><c:out value="${action.chaveHelper.chaveDTO.turmaDTO.turma}" /></center>
                                            </td>
                                            <td>
                                                <center><c:out value="${action.chaveHelper.chaveDTO.moduloDTO.modulo}" /></center>
                                            </td>
                                            <td>
                                                <center><c:out value="${action.chaveHelper.chaveDTO.disciplinaDTO.disciplina}" /></center>
                                            </td>
                                            <td>
                                                <center><fmt:formatDate value="${action.chaveHelper.chaveDTO.data}" pattern="dd/MM/yyyy" /></center>
                                            </td>
                                        </tr>
                                    <table align="center">
                                        <tr>
                                            <td>
                                                <input type="button" value="Voltar" onclick="document.frmDiario._action.value='cadastro.chave.ListarMes';document.frmDiario.submit();" />
                                            </td>
                                            <td>
                                                <input type="submit" value="Frequência" />
                                            </td>
                                        </tr>
                                    </table>
                                </table>
                            </center>
                        </form>
                        <form action="Controller.fwk" method="post" name="frmConteudo">
                        <input type="hidden" name="_action" value="cadastro.conteudo.Listar" />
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