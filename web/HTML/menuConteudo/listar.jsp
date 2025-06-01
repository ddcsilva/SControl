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

         function mostraConfirmaExclusao() {
                if (window.confirm("Confirma EXCLUIR o Conteúdo? \n ATENÇÃO: Caso este Conteúdo esteja vinculado em outro registro, não será deletado. \n Apague primeiro no outro registro e então retorne aqui.")) {
                   window.location='Controller.fwk?_action=cadastro.conteudo.Excluir&codigoConteudo=<c:out value="${conteudoDTO.codigoConteudo}" />'
                }
            }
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
                        <h1><center>Lista de Conteúdos</center></h1>
                        <form action="Controller.fwk" method="post" name="frmListar">
                            <input type="hidden" name="_action" value="cadastro.conteudo.Inserir" />
                            <center>
                                <table>
                                    <tr>
                                        <td><input TYPE="submit" VALUE="Novo" /></td>
                                        <td><input TYPE="button" VALUE="Diário" onclick='document.frmDiario._action.value="cadastro.chave.Inserir";document.frmDiario.submit();' /></td>
                                    </tr>
                                </table>

                                <table  width="70%" border=0 cellspacing="2" cellpadding="5">
                                    <tr>
                                        <th>Ações</th>
                                        <th>Excluir</th>
                                        <th>Conteúdo</th>
                                        <th>Observação</th>
                                    </tr>
                                    <c:forEach items="${action.listaConteudos}" var="conteudoDTO">
                                        <tr>
                                            <td>
                                                <b><a class="acaoClicada" HREF='Controller.fwk?_action=cadastro.conteudo.Alterar&codigoConteudo=<c:out value="${conteudoDTO.codigoConteudo}" />'>
                                                        <img alt="Editar" SRC="imagens/editar.gif" border="0"/>
                                                    </a></b>
                                               
                                            </td>
                                                        <td>
                                                &nbsp;
                                                <b><a class="acaoClicada" HREF='Controller.fwk?_action=cadastro.conteudo.Excluir&codigoConteudo=<c:out value="${conteudoDTO.codigoConteudo}" />'>
                                                        <img alt="Excluir" SRC="imagens/excluir.gif" border="0" />
                                                    </a></b>
                                            </td>
                                            <td>
                                                <center><c:out value="${conteudoDTO.conteudo}" /></center>
                                            </td>
                                            <td>
                                                <center><c:out value="${conteudoDTO.observacao}" /></center>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </table>
                            </center>
                        </form>
<form action="Controller.fwk" method="post" name="frmDiario">
    <input type="hidden" name="_action" value="cadastro.chave.Listar" /></form>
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