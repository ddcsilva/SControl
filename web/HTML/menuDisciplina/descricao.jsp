<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Detalhes da Disciplina</h1>
<c:set var="entidade" value="disciplina"/>
<c:set var="chave" value="codigoDisciplina"/>
<c:set var="codigo" value="${disciplinaDTO.codigoDisciplina}"/>
<c:set var="ativo" value="${disciplinaDTO.ativo}"/>
<table class="grade ficha">
    <tr><th scope="row">Código</th><td>${codigo}</td></tr>
    <tr><th scope="row">Disciplina</th><td><c:out value="${disciplinaDTO.disciplina}"/></td></tr>
    <tr><th scope="row">Sigla</th><td><c:out value="${disciplinaDTO.siglaDisciplina}"/></td></tr>
    <tr><th scope="row">Situação</th><td class="${ativo ? 'lancada' : 'pendente'}">${ativo ? 'Ativo' : 'Inativo'}</td></tr>
</table>
<%@include file="/WEB-INF/acoesCadastro.jspf" %>
<%@include file="/WEB-INF/rodape.jspf" %>
