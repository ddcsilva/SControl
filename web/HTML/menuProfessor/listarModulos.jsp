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
        <script language="javascript" src="javaScript/formatadado.js" type="text/javascript"></script>
        <link href="styles.css" rel="stylesheet" type="text/css" media="screen" />
        <!-- calendar stylesheet -->
        <link rel="stylesheet" type="text/css" media="all" href="include/jscalendar-0.9.3/calendar-win2k-cold-1.css" title="win2k-cold-1" />
        <!-- main calendar program -->
        <script type="text/javascript" src="include/jscalendar-0.9.3/calendar.js"></script>

        <!-- language for the calendar -->
        <script type="text/javascript" src="include/jscalendar-0.9.3/lang/calendar-br.js"></script>

        <!-- the following script defines the Calendar.setup helper function, which makes
       adding a calendar a matter of 1 or 2 lines of code. -->
        <script type="text/javascript" src="include/jscalendar-0.9.3/calendar-setup.js"></script>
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
                        <h1><center>Consultar Relatório</center></h1>

                        <form action="Controller.fwk" method="post" name="frmDiario">
                            <input type="hidden" name="_action" value="cadastro.relatorio.ConsultaRelatorio" />

                            <table cellspacing="3" cellpadding="0" width="95%" align="CENTER" border="0">
                                <tr>
                                    <td><center>
                                            Esta área será utilizada para ver o
                                            <strong> relatório da frequência nas aulas dadas na instituição de ensino</strong>.
                                            <br />
                                        </center>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <c:if test="${action != null && action.errorsSize>0}">
                                            <center>
                                                <ul>
                                                    <c:forEach items="${action.errors}" var="erro">
                                                        <font color="red"><center><b> <li class='erroLI'><c:out value="${erro}" default="" /></li></b></center></font>
                                                    </c:forEach>
                                                </ul>
                                            </center>
                                        </c:if>
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="2">

                                        <table width="100%" border="0">
                                            <tr>
                                                <td align="right" width="50%">
                                                    <strong>Selecione um Módulo:</strong>
                                                </td>
                                                <td width="70%">
                                                    <select name='modulo'>
                                                        <c:forEach items='${action.chaveHelper.opcoesListarModulo}' var='opcao'>
                                                            <option value='<c:out value="${opcao.value}"/>'
                                                                    <c:if test='${opcao.selected}'>selected</c:if>
                                                                    ><c:out value="${opcao.label}"/></option>
                                                        </c:forEach>
                                                    </select>
                                                </td>
                                            </tr>

                                            <tr>
                                                <td align="right" width="50%">
                                                    <strong>Selecione uma Turma:</strong>
                                                </td>
                                                <td width="70%">
                                                    <select name='turma'>
                                                        <c:forEach items='${action.chaveHelper.opcoesListarTurma}' var='opcao'>
                                                            <option value='<c:out value="${opcao.value}"/>'
                                                                    <c:if test='${opcao.selected}'>selected</c:if>
                                                                    ><c:out value="${opcao.label}"/></option>
                                                        </c:forEach>
                                                    </select>
                                                </td>
                                            </tr>

                                            <tr>
                                                <td align="right" width="50%">
                                                    <strong>Selecione uma Disciplina:</strong>
                                                </td>
                                                <td width="70%">
                                                    <select name='disciplina'>
                                                        <c:forEach items='${action.chaveHelper.opcoesListarDisciplina}' var='opcao'>
                                                            <option value='<c:out value="${opcao.value}"/>'
                                                                    <c:if test='${opcao.selected}'>selected</c:if>
                                                                    ><c:out value="${opcao.label}"/></option>
                                                        </c:forEach>
                                                    </select>
                                                </td>
                                            </tr>

                                            <tr>
                                                <td align="right" width="50%">
                                                    <strong>Data:</strong>
                                                </td>
                                                <td width="70%">
                                                    <input type="text" name="data" id="f_date_c" readonly="1" maxlength="20" value='<c:out value='${action.chaveHelper.chaveDTO.data}'/>' onKeyPress="javascript: return fdata(event);" />
                                                   <!-- <input type="hidden" name="codigoModificacao" value='<c :out value='0'/>' /> -->
                                                    <img alt="calendario" src="include/jscalendar-0.9.3/img.gif" id="f_trigger_c" style="cursor: pointer; border: 1px solid red;" title="Date selector"
                                                         onmouseover="this.style.background='red';" onmouseout="this.style.background=''" />
                                                </td>
                                            </tr> 
                                        </table>

                                        <script type="text/javascript">
                                            Calendar.setup({
                                                inputField     :    "f_date_c",     // id of the input field
                                                ifFormat       :   "dd/mm/y",       // format of the input field
                                                button         :    "f_trigger_c",  // trigger for the calendar (button ID)
                                                align          :    "Tl",           // alignment (defaults to "Bl")
                                                singleClick    :    true
                                            });
                                            </script>



                                         <!--   <tr>
                                                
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
                                              
                                            </tr>

                                            <tr>
                                                
                                                        <tr>
                                                            <td align="right" width="45%">
                                                                <strong>Ano</strong>
                                                            </td>
                                                            <td width="70%">
                                                                <select name="anoEscolhido">
                                                                    <option selected="selected" value="#">Escolha o Ano</option>
                                                                    <option value="2010">2010</option>
                                                                    <option value="2011">2011</option>
                                                                    <option value="2012">2012</option>
                                                                    <option value="2013">2013</option>
                                                                    <option value="2014">2014</option>
                                                                    <option value="2015">2015</option>
                                                                    <option value="2016">2016</option>
                                                                    <option value="2017">2017</option>
                                                                    <option value="2018">2018</option>
                                                                    <option value="2019">2019</option>
                                                                    <option value="2020">2020</option>
                                                                </select>
                                                            </td>
                                                        </tr> 
                                            </tr>
                                        </table>-->

                                    </td>
                                </tr>
                                <tr>
                                    <td align="center">
                                        Após selecionar, clique no botão "Consultar"
                                    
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