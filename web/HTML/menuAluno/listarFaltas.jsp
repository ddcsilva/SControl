<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Minhas Faltas</h1>
<p class="orientacao">Módulo: <strong><c:out value="${periodo.modulo}"/></strong></p>
<c:choose>
    <c:when test="${empty action.listaFaltas}"><p class="vazio">Nenhuma frequência lançada para este módulo.</p></c:when>
    <c:otherwise>
        <table class="grade lista escolar faltas">
            <tr><th>Disciplina</th><th>Aulas</th><th>Presenças</th><th>Faltas</th></tr>
            <c:forEach items="${action.listaFaltas}" var="f">
                <tr class="registro">
                    <td><c:out value="${f.disciplina.disciplina}"/></td>
                    <td>${f.numeroAula}</td><td>${f.numeroAula - f.faltas}</td><td>${f.faltas}</td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>
<div class="botoes"><a href="Controller.fwk?_action=cadastro.alunofalta.ListarModulos&amp;modulo=${periodo.codigoModulo}">Voltar</a></div>
<%@include file="/WEB-INF/rodape.jspf" %>
