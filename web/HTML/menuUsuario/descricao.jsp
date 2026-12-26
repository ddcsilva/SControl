<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Detalhes do Usuário</h1>
<c:set var="entidade" value="usuario"/>
<c:set var="chave" value="codigoUsuario"/>
<c:set var="codigo" value="${usuarioDTO.codigoUsuario}"/>
<c:set var="ativo" value="${usuarioDTO.ativo}"/>
<c:set var="propriaConta" value="${codigo == user.codigoUsuario}"/>
<table class="grade ficha">
    <tr><th scope="row">Código</th><td>${codigo}</td></tr>
    <tr><th scope="row">Usuário</th><td><c:out value="${usuarioDTO.usuario}"/></td></tr>
    <tr><th scope="row">Nome</th><td><c:out value="${usuarioDTO.nome}"/></td></tr>
    <tr><th scope="row">Matrícula</th><td><c:out value="${usuarioDTO.matricula}"/></td></tr>
    <tr><th scope="row">Perfil</th><td>${usuarioDTO.tipoUsuario == 1 ? 'Administrador' : usuarioDTO.tipoUsuario == 2 ? 'Professor' : 'Aluno'}</td></tr>
    <tr><th scope="row">Situação</th><td class="${ativo ? 'lancada' : 'pendente'}">${ativo ? 'Ativo' : 'Inativo'}</td></tr>
</table>
<%@include file="/WEB-INF/acoesCadastro.jspf" %>
<%@include file="/WEB-INF/rodape.jspf" %>
