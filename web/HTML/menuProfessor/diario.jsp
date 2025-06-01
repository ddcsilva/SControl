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
                        <h1><center>Diário de Classe</center></h1>

                        <form action="Controller.fwk" method="post" name="frmDiario">
                            <input type="hidden" name="_action" value="cadastro.chave.Gravar" />

                            <table cellspacing="3" cellpadding="0" width="95%" align="CENTER" border="0">
                                <tr>
                                    <td>
                                        Esta área será utilizada para cadastrar o
                                        <strong>diário de classe</strong>.
                                        <br />
                                        <strong> Atenção: </strong> os campos em
                                        <strong> NEGRITO </strong> são de preenchimento obrigatório
                                    </td>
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
                                                    Código:
                                                </td>
                                                <td width="70%"><c:out value='${action.chaveHelper.chaveDTO.codigoChave}'/></td>
                                                <td width="70%"><input type="hidden" name="codigoAlunoTurma" value='<c:out value='${action.chaveHelper.chaveDTO.codigoChave}'/>' /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Turmas:</strong>
                                                </td>
                                                <td width="70%">
                                                    <select name='turma'>
                                                        <option value='-1'>Selecione uma turma</option>
                                                        <c:forEach items='${action.chaveHelper.opcoesTurma}' var='opcao'>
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
                                        Após preencher todo o formulário, clique no botão "Gravar"
                                    </td>
                                </tr>

                                <table align="center">
                                    <tr>
                                        <td>
                                            <input type="button" value="Voltar" onclick="document.frmDiario._action.value='cadastro.alunoturma.Listar';document.frmDiario.submit();" />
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