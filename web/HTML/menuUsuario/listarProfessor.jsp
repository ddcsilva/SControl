<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<c:set var="entidade" value="usuario"/>
<c:set var="vinculos" value="${true}"/>
<c:set var="listagem" value="usuario.ListarProfessor"/>
<h1>Escolha um professor</h1>
<%@include file="/WEB-INF/listaCadastro.jspf" %>
<table class="grade lista">
    <tr><th class="acoes">Vínculos</th><th>Professor</th></tr>
    <c:forEach items="${action.listaProfessores}" var="item">
        <tr class="registro">
            <td class="acoes"><a class="botao vinculo" href="Controller.fwk?_action=cadastro.professorturma.Listar&amp;codigoUsuario=${item.codigoUsuario}">Turmas</a></td>
            <td><c:out value="${item.nome}"/></td>
        </tr>
    </c:forEach>
</table>
<c:if test="${empty action.listaProfessores}"><p class="vazio">Nenhum registro encontrado.</p></c:if>
<%@include file="/WEB-INF/rodape.jspf" %>
