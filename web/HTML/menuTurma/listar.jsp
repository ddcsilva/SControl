<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<c:set var="entidade" value="turma"/>
<c:set var="vinculos" value="${false}"/>
<c:set var="listagem" value="turma.Listar"/>
<h1>Lista de Turmas</h1>
<%@include file="/WEB-INF/listaCadastro.jspf" %>
<table class="grade lista">
    <tr><th>Ações</th><th>Turma</th></tr>
    <c:forEach items="${action.listaTurmas}" var="item">
        <tr class="registro">
            <td>
                <a class="botao" href="Controller.fwk?_action=cadastro.turma.Alterar&amp;codigoTurma=${item.codigoTurma}">Editar</a>
                <a class="botao detalhes" href="Controller.fwk?_action=cadastro.turma.Selecionar&amp;codigoTurma=${item.codigoTurma}">Detalhes</a>
            </td>
            <td><c:out value="${item.turma}"/></td>
        </tr>
    </c:forEach>
</table>
<c:if test="${empty action.listaTurmas}"><p class="vazio">Nenhum registro encontrado.</p></c:if>
<%@include file="/WEB-INF/rodape.jspf" %>
