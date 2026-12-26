<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<c:set var="entidade" value="disciplina"/>
<c:set var="vinculos" value="${false}"/>
<c:set var="listagem" value="disciplina.Listar"/>
<h1>Lista de Disciplinas</h1>
<%@include file="/WEB-INF/listaCadastro.jspf" %>
<table class="grade lista">
    <tr><th>Ações</th><th>Disciplina</th></tr>
    <c:forEach items="${action.listaDisciplinas}" var="item">
        <tr class="registro">
            <td>
                <a class="botao" href="Controller.fwk?_action=cadastro.disciplina.Alterar&amp;codigoDisciplina=${item.codigoDisciplina}">Editar</a>
                <a class="botao detalhes" href="Controller.fwk?_action=cadastro.disciplina.Selecionar&amp;codigoDisciplina=${item.codigoDisciplina}">Detalhes</a>
            </td>
            <td><c:out value="${item.disciplina}"/></td>
        </tr>
    </c:forEach>
</table>
<c:if test="${empty action.listaDisciplinas}"><p class="vazio">Nenhum registro encontrado.</p></c:if>
<%@include file="/WEB-INF/rodape.jspf" %>
