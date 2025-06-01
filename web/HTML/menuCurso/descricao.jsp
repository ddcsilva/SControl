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
                if (window.confirm("Confirma DESATIVAR o Curso?")) {
                    window.location='Controller.fwk?_action=cadastro.curso.AtivarDesativar';
                }
            }
            function mostraConfirmaAtivar() {
                if (window.confirm("Confirma ATIVAR o Curso?")) {
                   window.location='Controller.fwk?_action=cadastro.curso.AtivarDesativar'
                }
            }

            function mostraConfirmaExclusao() {
                if (window.confirm("Confirma EXCLUIR o Curso? \n ATENÇÃO: Caso este Curso esteja vinculado em outro registro, não será deletado. \n Apague primeiro no outro registro e então retorne aqui.")) {
                   window.location='Controller.fwk?_action=cadastro.curso.Excluir'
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
                        <h1><center>Cadastro de Cursos</center></h1>

                        <form action="Controller.fwk" method="post" name="frmCurso">
                            <input type="hidden" name="_action" value="cadastro.curso.Excluir" />

                            <table cellspacing="3" cellpadding="0" width="95%" align="CENTER" border="0">
                                <tr>
                                    <td colspan="2">

                                        <table width="100%" border="0">
                                            <tr>
                                                <td align="right" width="45%">
                                                    <strong>Código:</strong>
                                                </td>
                                                <td width="70%"><c:out value='${action.cursoHelper.cursoDTO.codigoCurso}'/></td>
                                                <td width="70%"><input type="hidden" name="codigoCurso" value='<c:out value="${action.cursoHelper.cursoDTO.codigoCurso}" />' /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Curso:</strong>
                                                </td>
                                                <td width="70%"><c:out value='${action.cursoHelper.cursoDTO.curso}'/></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Duração do Curso:</strong>
                                                </td>
                                                <td width="70%"><c:out value='${action.cursoHelper.cursoDTO.duracaoCurso}'/></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Modalidade:</strong>
                                                </td>
                                                <td width="70%"><c:out value='${action.cursoHelper.cursoDTO.modalidadeCurso}'/></td>
                                            </tr>
                                            <tr>
                                                <td>
                                                    <c:if test="${action.cursoHelper.cursoDTO.ativo == false}">
                                                        <tr>
                                                            <td align="right" width="30%">O curso está <b><font size="4" color="#FF4500">desativado</font></b>!</td>
                                                            <td width="70%">Se desejar poderá ativá-lo utilizando o botão abaixo.</td>
                                                        </tr>
                                                    </c:if>
                                                    <c:if test="${action.cursoHelper.cursoDTO.ativo == true}">
                                                        <tr>
                                                            <td align="right" width="30%">O curso está <b><font size="4" color="#FF4500">ativo</font></b>!</td>
                                                            <td width="70%">Se desejar poderá ativá-lo utilizando o botão abaixo.</td>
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
                                            <input type="button" value="Voltar" onclick="document.frmCurso._action.value='cadastro.curso.Listar';document.frmCurso.submit();" />
                                        </td>
                                        <td>
                                            <c:if test="${action.cursoHelper.cursoDTO.ativo == true}">
                                                <td>
                                                    <div align="left">
                                                        <input type="button" value="Desativar" name="botaoAtivarDesativar" onClick="javascript: return mostraConfirma();"/>
                                                    </div>
                                                </td>
                                            </c:if>
                                            <c:if test="${action.cursoHelper.cursoDTO.ativo == false}">
                                                <td>
                                                    <div align="left">
                                                        <input type="button" value="Ativar" name="botaoAtivarDesativar" onClick="javascript: return mostraConfirmaAtivar();" />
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