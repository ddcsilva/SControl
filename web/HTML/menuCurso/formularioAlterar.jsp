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
                        <h1><center>Atualização de Cursos</center></h1>

                        <form action="Controller.fwk" method="post" name="frmCurso">
                            <input type="hidden" name="_action" value="cadastro.curso.Gravar" />

                            <table cellspacing="3" cellpadding="0" width="50%" align="CENTER" border="0">
                                <tr>
                                    <td>
                                        Esta área será utilizada para atualizar os
                                        <strong> cursos já cadastrados na instituição de ensino</strong>.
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
                                                    Código:
                                                </td>
                                                <td width="70%"><c:out value='${action.cursoHelper.cursoDTO.codigoCurso}'/></td>
                                                <td width="70%"><input type="hidden" name="codigoCurso" value='<c:out value='${action.cursoHelper.cursoDTO.codigoCurso}'/>' /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    <strong>Curso:</strong>
                                                </td>
                                                <td width="70%"><input type="text" name="curso" maxlength="20" value='<c:out value='${action.cursoHelper.cursoDTO.curso}'/>' /></td>
                                                <td width="70%"><input type="hidden" name="codigoModificacao" value='<c:out value='1'/>' /></td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    Modalidade:
                                                </td>
                                                <td width="70%">
                                                    <c:forEach items="${action.cursoHelper.opcoesModalidade}" var='opcao'>
                                                        <input name="modalidadeCurso" type="radio" value="<c:out value="${opcao.value}"/>"
                                                               <c:if test="${opcao.selected}"> checked </c:if> />
                                                        <c:out value="${opcao.label}"/>
                                                    </c:forEach>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td align="right" width="30%">
                                                    Duração:
                                                </td>
                                                <td width="70%">
                                                    <select name="duracaoCurso">
                                                        <c:if test="${action.cursoHelper.cursoDTO.duracaoCurso=='2 Semestres'}">
                                                            <option selected="selected" value="2 Semestres">2 Semestres</option>
                                                            <option value="4 Semestres">4 Semestres</option>
                                                            <option value="5 Semestres">5 Semestres</option>
                                                            <option value="6 Semestres">6 Semestres</option>
                                                            <option value="8 Semestres">8 Semestres</option>
                                                            <option value="10 Semestres">10 Semestres</option>
                                                        </c:if>
                                                        <c:if test="${action.cursoHelper.cursoDTO.duracaoCurso=='4 Semestres'}">
                                                            <option value="2 Semestres">2 Semestres</option>
                                                            <option selected="selected" value="4 Semestres">4 Semestres</option>
                                                            <option value="5 Semestres">5 Semestres</option>
                                                            <option value="6 Semestres">6 Semestres</option>
                                                            <option value="8 Semestres">8 Semestres</option>
                                                            <option value="10 Semestres">10 Semestres</option>
                                                        </c:if>
                                                        <c:if test="${action.cursoHelper.cursoDTO.duracaoCurso=='5 Semestres'}">
                                                            <option value="2 Semestres">2 Semestres</option>
                                                            <option value="4 Semestres">4 Semestres</option>
                                                            <option selected="selected" value="5 Semestres">5 Semestres</option>
                                                            <option value="6 Semestres">6 Semestres</option>
                                                            <option value="8 Semestres">8 Semestres</option>
                                                            <option value="10 Semestres">10 Semestres</option>
                                                        </c:if>
                                                        <c:if test="${action.cursoHelper.cursoDTO.duracaoCurso=='6 Semestres'}">
                                                            <option value="2 Semestres">2 Semestres</option>
                                                            <option value="4 Semestres">4 Semestres</option>
                                                            <option value="5 Semestres">5 Semestres</option>
                                                            <option selected="selected" value="6 Semestres">6 Semestres</option>
                                                            <option value="8 Semestres">8 Semestres</option>
                                                            <option value="10 Semestres">10 Semestres</option>
                                                        </c:if>
                                                        <c:if test="${action.cursoHelper.cursoDTO.duracaoCurso=='8 Semestres'}">
                                                            <option value="2 Semestres">2 Semestres</option>
                                                            <option value="4 Semestres">4 Semestres</option>
                                                            <option value="5 Semestres">5 Semestres</option>
                                                            <option value="6 Semestres">6 Semestres</option>
                                                            <option selected="selected" value="8 Semestres">8 Semestres</option>
                                                            <option value="10 Semestres">10 Semestres</option>
                                                        </c:if>
                                                        <c:if test="${action.cursoHelper.cursoDTO.duracaoCurso=='10 Semestres'}">
                                                            <option value="2 Semestres">2 Semestres</option>
                                                            <option value="4 Semestres">4 Semestres</option>
                                                            <option value="5 Semestres">5 Semestres</option>
                                                            <option value="6 Semestres">6 Semestres</option>
                                                            <option value="8 Semestres">8 Semestres</option>
                                                            <option selected="selected" value="10 Semestres">10 Semestres</option>
                                                        </c:if>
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
                                            <input type="button" value="Voltar" onclick="document.frmCurso._action.value='cadastro.curso.Listar';document.frmCurso.submit();" />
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