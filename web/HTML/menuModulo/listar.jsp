<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<c:set var="entidade" value="modulo"/>
<c:set var="vinculos" value="${false}"/>
<c:set var="listagem" value="modulo.Listar"/>
<h1>Lista de Módulos</h1>
<%@include file="/WEB-INF/listaCadastro.jspf" %>
<table class="grade lista">
    <tr><th>Ações</th><th>Módulo</th></tr>
    <c:forEach items="${action.listaModulo}" var="item">
        <tr class="registro">
            <td>
                <a class="botao" href="Controller.fwk?_action=cadastro.modulo.Alterar&amp;codigoModulo=${item.codigoModulo}">Editar</a>
                <a class="botao detalhes" href="Controller.fwk?_action=cadastro.modulo.Selecionar&amp;codigoModulo=${item.codigoModulo}">Detalhes</a>
            </td>
            <td><c:out value="${item.modulo}"/></td>
        </tr>
    </c:forEach>
</table>
<c:if test="${empty action.listaModulo}"><p class="vazio">Nenhum registro encontrado.</p></c:if>
<%@include file="/WEB-INF/rodape.jspf" %>
