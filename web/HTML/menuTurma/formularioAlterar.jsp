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
        <%@include file="/WEB-INF/estilo.jspf" %></head>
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
                        <h1>Alterar Turma</h1>
                        <form action="Controller.fwk" method="post" name="frmTurma" class="cadastro">
                            <input type="hidden" name="_action" value="cadastro.turma.Gravar" />
                            <input type="hidden" name="codigoTurma" value='<c:out value='${action.turmaHelper.turmaDTO.codigoTurma}'/>' />
                            <p>Os campos em <strong>negrito</strong> são obrigatórios.</p>
                            <%@include file="/WEB-INF/erros.jspf" %>
                            <table class="campos" align="center">
                                <tr>
                                    <td align="right">Código:</td>
                                    <td><c:out value='${action.turmaHelper.turmaDTO.codigoTurma}'/></td>
                                </tr>
                                <tr>
                                    <td align="right"><label for="turma"><strong>Turma:</strong></label></td>
                                    <td><input type="text" name="turma" id="turma" maxlength="50" value='<c:out value='${action.turmaHelper.turmaDTO.turma}'/>' /></td>
                                </tr>
                                <tr>
                                    <td align="right"><label for="siglaTurma"><strong>Sigla:</strong></label></td>
                                    <td><input type="text" name="siglaTurma" id="siglaTurma" maxlength="10" value='<c:out value='${action.turmaHelper.turmaDTO.siglaTurma}'/>' /></td>
                                </tr>
                                <c:set var="registro" value="${action.turmaHelper.turmaDTO}"/>
                                <%@include file="/WEB-INF/ativo.jspf" %>
                            </table>
                            <div class="botoes">
                                <a class="retorno" href="Controller.fwk?_action=cadastro.turma.Listar">Cancelar</a>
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

                <!-- Please do not change or delete this link. Read the license! Thanks. :-) -->
                Criado por Danilo e Lore

            </div>
        </div>
        <!-- end footer -->
    </body>
</html>