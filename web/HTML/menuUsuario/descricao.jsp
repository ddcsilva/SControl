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
        <script language="JavaScript" type="text/javascript">
            function mostraConfirma() {
                if (window.confirm("Confirma DESATIVAR o Usuário?")) {
                    window.location='Controller.fwk?_action=cadastro.usuario.AtivarDesativar';
                }
            }
            function mostraConfirmaAtivar() {
                if (window.confirm("Confirma ATIVAR o Usuário?")) {
                   window.location='Controller.fwk?_action=cadastro.usuario.AtivarDesativar'
                }
            }

            function mostraConfirmaExclusao() {
                if (window.confirm("Confirma EXCLUIR o Usuário? \n ATENÇÃO: Caso este Usuário esteja vinculada em outro registro, não será deletado. \n Apague primeiro no outro registro e então retorne aqui.")) {
                    window.location='Controller.fwk?_action=cadastro.usuario.Excluir'
                }
            }
        </script>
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
                            <input type="hidden" name="_action" value="cadastro.usuario.Excluir" />

                            <table cellspacing="3" cellpadding="0" width="95%" align="CENTER" border="0">
                                <tr>
                                    <td colspan="2">

                                        <table width="100%" border="0">
                                            <tr>
                                                <td align="right" width="45%">
                                                    <strong>Código:</strong>
                                                </td>
                                                <td width="70%"><c:out value='${usuarioDTO.codigoUsuario}'/></td>
                                                <td width="70%"><input type="hidden" name="codigoUsuario" value='<c:out value='${usuarioDTO.codigoUsuario}'/>' /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Usuário:</strong>
                                                </td>
                                                <td width="70%"><c:out value='${usuarioDTO.usuario}'/></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Nome:</strong>
                                                </td>
                                                <td width="70%"><c:out value='${usuarioDTO.nome}'/></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Matrícula:</strong>
                                                </td>
                                                <td width="70%"><c:out value='${usuarioDTO.matricula}'/></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Tipo de Usuário:</strong>
                                                </td>
                                                <c:if test="${usuarioDTO.tipoUsuario == 2}">
                                                    <td width="70%">Professor</td>
                                                </c:if>
                                                <c:if test="${usuarioDTO.tipoUsuario == 3}">
                                                    <td width="70%">Aluno</td>
                                                </c:if>
                                            </tr>
                                            <tr>
                                                <td>
                                                    <c:if test="${usuarioDTO.ativo == false}">
                                                        <tr>
                                                            <td align="right" width="30%">O usuário está <b><font size="4" color="#FF4500">desativado</font></b>!</td>
                                                            <td width="70%">Se desejar poderá ativá-lo utilizando o botão abaixo.</td>
                                                        </tr>
                                                    </c:if>
                                                    <c:if test="${usuarioDTO.ativo == true}">
                                                        <tr>
                                                            <td align="right" width="30%">O usuário está <b><font size="4" color="#FF4500">ativo</font></b>!</td>
                                                            <td width="70%">Se desejar poderá desativá-lo utilizando o botão abaixo.</td>
                                                        </tr>
                                                    </c:if>
                                                </td>
                                            </tr>
                                        </table>

                                    </td>
                                </tr>

                                <table align="center">
                                    <tr>
                                        <td>
                                            <input type="button" value="Voltar" onclick="document.frmUsuario._action.value='cadastro.usuario.Listar';document.frmUsuario.submit();" />
                                        </td>
                                        <td>
                                            <c:if test="${usuarioDTO.ativo == true}">
                                                <td>
                                                    <div align="left">
                                                        <input type="button" value="Desativar" name="botaoAtivarDesativar" onClick="javascript: return mostraConfirma();"/>
                                                    </div>
                                                </td>
                                            </c:if>
                                            <c:if test="${usuarioDTO.ativo == false}">
                                                <td>
                                                    <div align="left">
                                                        <input type="button" value="Ativar" name="botaoAtivarDesativar"  onClick="javascript: return mostraConfirmaAtivar();" />
                                                    </div>
                                                </td>
                                            </c:if>
                                        </td>
                                        <td>
                                            <input type="button" value="Excluir" name="botaoExcluir" onClick="javascript: return mostraConfirmaExclusao();" />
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