<%@page contentType="text/html" pageEncoding="ISO-8859-1"%>
<%@page import="java.util.List"%>
<%@page import="br.scontrol.model.dto.UsuarioDTO"%>
<%@page import="br.scontrol.util.Utilitario"%>
<%@taglib uri="http://jsptags.com/tags/navigation/pager" prefix="pg"%>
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
                        <h1><center>Lista de Usuários</center></h1>
                        <form action="Controller.fwk" method="post" name="frmListar">
                            <input type="hidden" name="_action" value="cadastro.usuario.Inserir" />
                            <center>
                                <table>
                                    <tr>
                                        <td><input TYPE="submit" VALUE="Novo" /></td>
                                        <td><input TYPE="button" VALUE="Menu" onclick='document.frmListar._action.value="HTML/menuAdministrador/cadastros.jsp";document.frmListar.submit();' /></td>
                                    </tr>
                                </table>

                                <table border=0 cellspacing="2" cellpadding="5">
                                    <tr>
                                        <hr />
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar">#</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=A">A</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=B">B</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=C">C</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=D">D</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=E">E</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=F">F</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=G">G</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=H">H</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=I">I</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=J">J</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=K">K</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=L">L</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=M">M</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=N">N</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=O">O</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=P">P</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=Q">Q</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=R">R</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=S">S</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=T">T</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=U">U</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=V">V</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=W">W</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=X">X</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=Y">Y</a>&nbsp;
                                        <a href="Controller.fwk?_action=cadastro.usuario.Listar&letra=Z">Z</a>&nbsp;
                                        <hr />
                                    </tr>
                                    <tr>
                                        <th>Ações</th>
                                        <th>Usuário</th>
                                    </tr>
                                    <c:forEach items="${action.listaUsuarios}" var="usuarioDTO">
                                        <tr>
                                            <td>
                                                <b><a HREF='Controller.fwk?_action=cadastro.usuario.Alterar&codigoUsuario=<c:out value="${usuarioDTO.codigoUsuario}" />&codigoModificacao=1'>
                                                        <img alt="Editar" SRC="imagens/editar.gif" border="0" />
                                                    </a></b>
                                                &nbsp;
                                                <b><a HREF='Controller.fwk?_action=cadastro.usuario.Selecionar&codigoUsuario=<c:out value="${usuarioDTO.codigoUsuario}" />'>
                                                        <img alt="Detalhes" SRC="imagens/perfil.gif" border="0" />
                                                    </a></b>
                                            </td>
                                            <td>
                                                <center><c:out value="${usuarioDTO.usuario}" /></center>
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