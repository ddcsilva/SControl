<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Minhas Notas</h1>
<c:choose>
    <c:when test="${empty action.notas}"><p class="vazio">Nenhuma nota lançada.</p></c:when>
    <c:otherwise>
        <table class="grade lista escolar">
            <tr><th>Curso</th><th>Turma</th><th>Disciplina</th><th>Nota</th></tr>
            <c:forEach items="${action.notas}" var="n">
                <tr class="registro">
                    <td><c:out value="${n.cursoDTO.curso}"/></td>
                    <td><c:out value="${n.turmaDTO.turma}"/></td>
                    <td><c:out value="${n.disciplinaDTO.disciplina}"/></td>
                    <td><c:out value="${n.nota}"/></td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>
<div class="botoes"><a href="Controller.fwk?_action=HTML/menuAluno/aluno.jsp">Voltar</a></div>
<%@include file="/WEB-INF/rodape.jspf" %>
