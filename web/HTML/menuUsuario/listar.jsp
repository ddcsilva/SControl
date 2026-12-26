<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<c:set var="entidade" value="usuario"/>
<c:set var="vinculos" value="${false}"/>
<c:set var="listagem" value="usuario.Listar"/>
<h1>Lista de Usuários</h1>
<%@include file="/WEB-INF/listaCadastro.jspf" %>
<table class="grade lista">
    <tr><th>Ações</th><th>Usuário</th><th>Nome</th><th>Perfil</th></tr>
    <c:forEach items="${action.listaUsuarios}" var="item">
        <tr class="registro">
            <td>
                <a class="botao" href="Controller.fwk?_action=cadastro.usuario.Alterar&amp;codigoUsuario=${item.codigoUsuario}">Editar</a>
                <a class="botao detalhes" href="Controller.fwk?_action=cadastro.usuario.Selecionar&amp;codigoUsuario=${item.codigoUsuario}">Detalhes</a>
            </td>
            <td><c:out value="${item.usuario}"/></td>
            <td><c:out value="${item.nome}"/></td>
            <td>${item.tipoUsuario == 1 ? 'Administrador' : item.tipoUsuario == 2 ? 'Professor' : 'Aluno'}</td>
        </tr>
    </c:forEach>
</table>
<c:if test="${empty action.listaUsuarios}"><p class="vazio">Nenhum registro encontrado.</p></c:if>
<%@include file="/WEB-INF/rodape.jspf" %>
