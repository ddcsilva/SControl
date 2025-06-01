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
                        <h1><center>Frequência Escolar</center></h1>

                        <form action="Controller.fwk" method="post" name="frmConteudo">
                            <input type="hidden" name="_action" value="cadastro.presenca.Gravar" />

                            <table cellspacing="3" cellpadding="0" width="95%" align="CENTER" border="0">
                                <tr align="center">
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

                                        <table width="100%" border="0">
                                            <tr>
                                                <td align="right" width="45%">

                                                </td>
                                                <td width="70%"><input type="hidden" name="codigoConteudo" value='<c:out value='${action.presencaHelper.presencaDTO.codigoPresenca}'/>' /></td>
                                            </tr>
                                            <tr>
                                                <input type="hidden" name="chave_fk" value='<c:out value='${chaveDTO.codigoChave}'/>' />
                                            </tr>
                                            <tr>
                                                <td align="right" width="45%">
                                                    Professor:
                                                </td>
                                                <td width="70%"><c:out value='${usuarioDTO.nome}'/></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="45%">
                                                    Data:
                                                </td>
                                                <td width="70%"><fmt:formatDate value="${chaveDTO.data}" pattern="dd/MM/yyyy" /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Conteúdo:</strong>
                                                </td>
                                                <td width="70%"><input type="text" name="conteudo" maxlength="20" value='<c:out value='${action.conteudoHelper.conteudoDTO.conteudo}'/>' /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Observação:</strong>
                                                </td>
                                                <td width="70%"><input type="text" name="observacao" maxlength="20" value='<c:out value='${action.conteudoHelper.conteudoDTO.observacao}'/>' /></td>
                                            </tr>
                                        </table>

                                    </td>
                                </tr>
                                <tr>
                                    <td align="center">
                                        Após preencher todo o formulário, clique no botão "Gravar"
                                    </td>
                                </tr>

                                <table align="center">
                                    <tr>
                                        <td>
                                            <input type="button" value="Voltar" onclick="document.frmConteudo._action.value='cadastro.chave.Listar';document.frmConteudo.submit();" />
                                        </td>
                                        <td>
                                            <input type="submit" value="Gravar" />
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