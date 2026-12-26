<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<c:set var="entidade" value="usuario"/>
<c:set var="vinculos" value="${true}"/>
<c:set var="listagem" value="usuario.ListarAluno"/>
<h1>Escolha um aluno</h1>
<%@include file="/WEB-INF/listaCadastro.jspf" %>
<table class="grade lista">
    <tr><th class="acoes">Vínculos</th><th>Aluno</th></tr>
    <c:forEach items="${action.listaAlunos}" var="item">
        <tr class="registro">
            <td class="acoes"><a class="botao vinculo" href="Controller.fwk?_action=cadastro.alunoturma.Listar&amp;codigoUsuario=${item.codigoUsuario}">Turmas</a></td>
            <td><c:out value="${item.nome}"/></td>
        </tr>
    </c:forEach>
</table>
<c:if test="${empty action.listaAlunos}"><p class="vazio">Nenhum registro encontrado.</p></c:if>
<%@include file="/WEB-INF/rodape.jspf" %>
