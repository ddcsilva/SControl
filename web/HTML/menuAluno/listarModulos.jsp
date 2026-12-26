<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Minhas Faltas</h1>
<c:set var="modulos" value="${action.chaveHelper.opcoesListarModulo}"/>
<form class="cadastro" method="post" action="Controller.fwk">
    <input type="hidden" name="_action" value="cadastro.alunofalta.ConsultaFalta"/>
    <c:choose>
        <c:when test="${empty modulos}"><p class="vazio">Nenhum módulo disponível.</p></c:when>
        <c:otherwise>
            <p>Escolha o módulo para consultar as faltas por disciplina.</p>
            <table class="campos" align="center">
                <tr>
                    <td align="right"><label for="modulo"><strong>Módulo:</strong></label></td>
                    <td>
                        <select id="modulo" name="modulo">
                            <c:forEach items="${modulos}" var="op">
                                <option value="${op.value}" ${op.value == param.modulo ? 'selected="selected"' : ''}><c:out value="${op.label}"/></option>
                            </c:forEach>
                        </select>
                    </td>
                </tr>
            </table>
        </c:otherwise>
    </c:choose>
    <div class="botoes">
        <a href="Controller.fwk?_action=HTML/menuAluno/aluno.jsp">Voltar</a>
        <c:if test="${not empty modulos}"><input type="submit" value="Consultar"/></c:if>
    </div>
</form>
<%@include file="/WEB-INF/rodape.jspf" %>
