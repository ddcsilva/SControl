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
    </head>
        <script language="JavaScript">
        function validaForm(){
            d = document.frm;
            if (d.tamanho.value == ""){
                alert("O campo " + d.tamanho.name + " deve ser preenchido!");
                d.tamanho.focus();
                return false;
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
                        <h1><center>Cadastro de Notas:</center></h1>
                        <form action="Controller.fwk" method="post" name="frmListar">
                            <input type="hidden" name="_action" value="cadastro.nota.Inserir" />
                            <center>
                                <table border=0 cellspacing="2" cellpadding="5">
                                    <tr>
                                        <th>Matrícula</th>
                                        <th>Aluno</th>
                                        <th>Nota</th>
                                    </tr>
                                    <input type="hidden" name="curso" value="${curso}" />
                                    <input type="hidden" name="turma" value="${turma}" />
                                    <input type="hidden" name="disciplina" value="${disciplina}" />
                                    <input type="hidden" name="tamanho" value="${tamanho}" />

                                    <c:forEach var="alunoDTO" items="${action.listaAluno}" varStatus="item">
                                        <tr>
                                            <td>
                                                <input type="hidden" name="codigoAluno${item.index}" value="${alunoDTO.codigoUsuario}"/>
                                                <center><c:out value="${alunoDTO.matricula}" /></center>
                                            </td>
                                            <td>
                                                <center><c:out value="${alunoDTO.nome}" /></center>
                                            </td>
                                            <td>
                                                <center><input type="text" name="nota${item.index}" maxlength="2" size="1"/></center>
                                            </td>

                                        </tr>
                                        </c:forEach>
                                    <table align="center">
                                    <tr>
                                        <td>
                                            <input type="button" value="Voltar" onclick='document.frmListar._action.value="cadastro.nota.InserirNotas";document.frmListar.submit();' />
                                        </td>
                                        <td>
                                            <input type="submit" value="Gravar" />
                                        </td>
                                    </tr>
                                </table>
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