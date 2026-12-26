<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Detalhes do Curso</h1>
<c:set var="entidade" value="curso"/>
<c:set var="chave" value="codigoCurso"/>
<c:set var="codigo" value="${cursoDTO.codigoCurso}"/>
<c:set var="ativo" value="${cursoDTO.ativo}"/>
<table class="grade ficha">
    <tr><th scope="row">Código</th><td>${codigo}</td></tr>
    <tr><th scope="row">Curso</th><td><c:out value="${cursoDTO.curso}"/></td></tr>
    <tr><th scope="row">Duração</th><td><c:out value="${cursoDTO.duracaoCurso}"/></td></tr>
    <tr><th scope="row">Modalidade</th><td><c:out value="${cursoDTO.modalidadeCurso}"/></td></tr>
    <tr><th scope="row">Situação</th><td class="${ativo ? 'lancada' : 'pendente'}">${ativo ? 'Ativo' : 'Inativo'}</td></tr>
</table>
<%@include file="/WEB-INF/acoesCadastro.jspf" %>
<%@include file="/WEB-INF/rodape.jspf" %>
