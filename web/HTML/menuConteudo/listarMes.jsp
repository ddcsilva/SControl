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
                if (window.confirm("Confirma EXCLUIR o Conteúdo?")) {
                   window.location='Controller.fwk?_action=cadastro.conteudo.Excluir'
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
                        <h1><center>Escolha o Mês</center></h1>
                        <form action="Controller.fwk" method="post" name="frmListar">
                            <input type="hidden" name="_action" value="cadastro.conteudo.Listar" />
                            <center>
                                
                                 <table width="100%" border="0">
                                                        <tr>
                                                            <td align="right" width="45%">
                                                                <strong>Data:</strong>
                                                            </td>
                                                            <td width="70%">
                                                                <select name="mesEscolhido">
                                                                    <option selected="selected" value="#">Escolha o Mês</option>
                                                                    <option value="01">Janeiro</option>
                                                                    <option value="02">Fevereiro</option>
                                                                    <option value="03">Março</option>
                                                                    <option value="04">Abril</option>
                                                                    <option value="05">Maio</option>
                                                                    <option value="06">Junho</option>
                                                                    <option value="07">Julho</option>
                                                                    <option value="08">Agosto</option>
                                                                    <option value="09">Setembro</option>
                                                                    <option value="10">Outubro</option>
                                                                    <option value="11">Novembro</option>
                                                                    <option value="12">Dezembro</option>
                                                                </select>
                                                            </td>
                                                        </tr>
                                                    </table>

                                <tr>
                                    <td align="center">
                                        Após selecionar, clique no botão "Consultar"
                                        <br>

                                        </br>
                                    </td>
                                </tr>

                                <table align="center">
                                    <tr>
                                        <td>
                                            <input type="button" value="Menu" onclick="document.frmDiario._action.value='HTML/menuProfessor/professor.jsp';document.frmDiario.submit();" />
                                        </td>
                                        <td>
                                            <input type="submit" value="Consultar" />
                                        </td>
                                    </tr>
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