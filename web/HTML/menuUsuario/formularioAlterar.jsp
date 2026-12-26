<%@page contentType="text/html" pageEncoding="UTF-8"%>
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
        <%@include file="/WEB-INF/estilo.jspf" %>
        <script type="text/javascript" src="javaScript/validaSenha.js?v=2010-3"></script>
    </head>
    <body>
        <!-- topo -->
        <div id="logo"><a href="#">S-Control</a></div>
        <div id="logo_content"><a href="#">Caderneta Escolar Automatizada</a></div>
        <div id="header">
            <div id="left_header"></div>
            <div id="right_header"></div>
        </div>
        <jsp:include page="/WEB-INF/menu.jsp" />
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
                        <h1>Alterar Usuário</h1>
                        <form action="Controller.fwk" method="post" name="frmUsuario" class="cadastro">
                            <input type="hidden" name="_action" value="cadastro.usuario.Gravar" />
                            <input type="hidden" name="cod_usuario" value='<c:out value='${action.usuarioHelper.usuarioDTO.codigoUsuario}'/>' />
                            <input type="hidden" name="usuario" value='<c:out value='${action.usuarioHelper.usuarioDTO.usuario}'/>' />
                            <input type="hidden" name="matricula" value='<c:out value='${action.usuarioHelper.usuarioDTO.matricula}'/>' />
                            <p>Para manter a senha atual, deixe os dois campos de senha em branco.</p>
                            <%@include file="/WEB-INF/erros.jspf" %>
                            <table class="campos" align="center">
                                <tr>
                                    <td align="right">Código:</td>
                                    <td><c:out value='${action.usuarioHelper.usuarioDTO.codigoUsuario}'/></td>
                                </tr>
                                <tr>
                                    <td align="right"><strong>Usuário:</strong></td>
                                    <td><c:out value='${action.usuarioHelper.usuarioDTO.usuario}'/></td>
                                </tr>
                                <%@include file="/WEB-INF/senha.jspf" %>
                                <tr>
                                    <td align="right"><label for="nome"><strong>Nome:</strong></label></td>
                                    <td><input type="text" name="nome" id="nome" maxlength="50" value='<c:out value='${action.usuarioHelper.usuarioDTO.nome}'/>' /></td>
                                </tr>
                                <tr>
                                    <td align="right"><strong>Matrícula:</strong></td>
                                    <td><c:out value='${action.usuarioHelper.usuarioDTO.matricula}'/></td>
                                </tr>
                                <tr>
                                    <td align="right"><label for="tipoUsuario">Tipo de Usuário:</label></td>
                                    <td>
                                        <select name="tipoUsuario" id="tipoUsuario">
                                            <c:if test="${action.usuarioHelper.usuarioDTO.tipoUsuario==1}">
                                                <option value="1" selected>Administrador</option>
                                            </c:if>

                                            <c:if test="${action.usuarioHelper.usuarioDTO.tipoUsuario==3}">
                                                <option value="3" selected>Aluno</option>
                                                <option value="2">Professor</option>
                                            </c:if>
                                            <c:if test="${action.usuarioHelper.usuarioDTO.tipoUsuario==2}">
                                                <option value="3" >Aluno</option>
                                                <option value="2" selected>Professor</option>
                                            </c:if>
                                        </select>
                                    </td>
                                </tr>
                                <c:set var="registro" value="${action.usuarioHelper.usuarioDTO}"/>
                                <c:set var="propriaConta" value="${registro.codigoUsuario == user.codigoUsuario}"/>
                                <%@include file="/WEB-INF/ativo.jspf" %>
                            </table>
                            <div class="botoes">
                                <a class="retorno" href="Controller.fwk?_action=cadastro.usuario.Listar">Cancelar</a>
                                <input type="submit" value="Gravar" />
                            </div>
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