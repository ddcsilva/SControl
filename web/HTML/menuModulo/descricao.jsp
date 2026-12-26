<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Detalhes do Módulo</h1>
<c:set var="entidade" value="modulo"/>
<c:set var="chave" value="codigoModulo"/>
<c:set var="codigo" value="${moduloDTO.codigoModulo}"/>
<c:set var="ativo" value="${moduloDTO.ativo}"/>
<table class="grade ficha">
    <tr><th scope="row">Código</th><td>${codigo}</td></tr>
    <tr><th scope="row">Módulo</th><td><c:out value="${moduloDTO.modulo}"/></td></tr>
    <tr><th scope="row">Situação</th><td class="${ativo ? 'lancada' : 'pendente'}">${ativo ? 'Ativo' : 'Inativo'}</td></tr>
</table>
<%@include file="/WEB-INF/acoesCadastro.jspf" %>
<%@include file="/WEB-INF/rodape.jspf" %>
