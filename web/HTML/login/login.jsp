<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN"
    "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">

<html xmlns="http://www.w3.org/1999/xhtml">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
        <title>.:: S-Control ::.</title>
        <link href="CSS/styleLogin.css" rel="stylesheet" type="text/css" />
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
        <!--fim do topo -->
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
                    <div id="text_body" align="center">
                        <h1>Tela de Login</h1>
                        <c:if test="${action != null && action.errorsSize>0}">
                            <font face="Verdana" size="2" color="#FF4500">
                                <strong>
                                    <c:forEach items="${action.errors}" var="erro">
                                        <c:out value="${erro}" default="" />
                                    </c:forEach>
                                </strong>
                            </font>
                        </c:if>
                        <br />
                        <form action="Controller.fwk" method="post" name="frmLogin">
                            <input type='hidden' name='_action' value="login.ValidarLogin" />
                            <table width="180" border="0" align="center" cellspacing="1" cellpadding="0">
                                <tr>
                                    <td>
                                        <b>Usuário:</b>
                                    </td>
                                    <td>
                                        <input type="text" name="usuario" alt="Usuário" maxlength="20" size="15" value="<c:out value='${action.usuarioDTO.usuario}' default=''/>" />
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <b>Senha:</b>
                                    </td>
                                    <td>
                                        <input type="password" name="senha" alt="Senha" maxlength="20" size="15" value="<c:out value='${action.usuarioDTO.senha}' default=''/>" />
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="2">
                                        <div align="center">
                                            <input type="submit" name="btnEnvia" alt="Enviar" value="Enviar" />
                                        </div>
                                    </td>
                                </tr>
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
        <!-- fim do corpo -->
        <!-- rodapé -->
        <div id="footer">
            <div id="left_footer">
                &copy; Copyright 2010 <b>S-Control</b>
            </div>
            <div id="right_footer">
                Desenvolvido por Danilo e Lore
            </div>
        </div>
        <!-- fim do rodapé -->
    </body>
</html>
