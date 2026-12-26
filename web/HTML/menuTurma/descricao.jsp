<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Detalhes da Turma</h1>
<c:set var="entidade" value="turma"/>
<c:set var="chave" value="codigoTurma"/>
<c:set var="codigo" value="${turmaDTO.codigoTurma}"/>
<c:set var="ativo" value="${turmaDTO.ativo}"/>
<table class="grade ficha">
    <tr><th scope="row">Código</th><td>${codigo}</td></tr>
    <tr><th scope="row">Turma</th><td><c:out value="${turmaDTO.turma}"/></td></tr>
    <tr><th scope="row">Sigla</th><td><c:out value="${turmaDTO.siglaTurma}"/></td></tr>
    <tr><th scope="row">Situação</th><td class="${ativo ? 'lancada' : 'pendente'}">${ativo ? 'Ativo' : 'Inativo'}</td></tr>
</table>
<%@include file="/WEB-INF/acoesCadastro.jspf" %>
<%@include file="/WEB-INF/rodape.jspf" %>
