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
        <script language="javascript" src="javaScript/validaSenha.js" type="text/javascript"></script>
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
                        <h1><center>Cadastro de Usuário</center></h1>

                        <form action="Controller.fwk" method="post" name="frmUsuario">
                            <input type="hidden" name="_action" value="cadastro.usuario.Gravar" />

                            <table cellspacing="3" cellpadding="0" width="95%" align="CENTER" border="0">
                                <tr align="center">
                                    <td>
                                        Esta área será utilizada para cadastrar os
                                        <strong> usuários disponíveis na instituição de ensino </strong>.
                                        <br />
                                        <strong> Atenção: </strong> os campos em
                                        <strong> NEGRITO </strong> são de preenchimento obrigatório
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <c:if test="${action != null && action.errorsSize>0}">
                                            <center>
                                                <c:forEach items="${action.errors}" var="erro">
                                                    <font color="#FF4500"><center><b>
                                                                <c:out value="${erro}" default="" />
                                                            </b></center></font>
                                                        </c:forEach>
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
                                                <input type="hidden" name="cod_usuario" value='<c:out value='${action.usuarioHelper.usuarioDTO.codigoUsuario}'/>' />
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Usuário:</strong>
                                                </td>
                                                <td width="70%"><input type="text" name="usuario" maxlength="20" value='<c:out value='${action.usuarioHelper.usuarioDTO.usuario}'/>' /></td>
                                                <td width="70%"><input type="hidden" name="codigoModificacao" value='<c:out value='0'/>' /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Senha:</strong>
                                                </td>
                                                <td width="70%"><input type="password" name="senha" id="senha" maxlength="20" value='<c:out value='${action.usuarioHelper.usuarioDTO.senha}'/>' onkeyup="checa_seguranca('senha', 'pass');" /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Complexidade:</strong>
                                                </td>
                                                <td width="70%" id="pass"></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Confirma Senha:</strong>
                                                </td>
                                                <td width="70%"><input type="password" name="confirmaSenha" maxlength="20" value='<c:out value='${action.usuarioHelper.usuarioDTO.senha}'/>' /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Nome:</strong>
                                                </td>
                                                <td width="70%"><input type="text" name="nome" maxlength="50" value='<c:out value='${action.usuarioHelper.usuarioDTO.nome}'/>' /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Matrícula:</strong>
                                                </td>
                                                <td width="70%"><input type="text" name="matricula" maxlength="10" onKeyPress="javascript: return AceitaNumero(event);" value='<c:out value='${action.usuarioHelper.usuarioDTO.matricula}'/>' /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    Tipo de Usuário:
                                                </td>
                                                <td width="70%">
                                                    <select name="tipoUsuario">
                                                        <option selected="selected" value="3">Aluno</option>
                                                        <option value="2">Professor</option>
                                                    </select>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    Ativo:
                                                </td>
                                                <td width="70%"><input type=checkbox name="ativo" value='1' <c:if test='${action.usuarioHelper.usuarioDTO.ativo}'>checked</c:if> /></td>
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
                                            <input type="button" value="Voltar" onclick="document.frmUsuario._action.value='cadastro.usuario.Listar';document.frmUsuario.submit();" />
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