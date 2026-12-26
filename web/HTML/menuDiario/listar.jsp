<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<div class="caderneta">
    <h1>Diários encontrados</h1>
    <%@include file="/WEB-INF/aulas.jspf" %>
    <div class="botoes"><a href="${fn:escapeXml(voltar)}">Voltar</a></div>
</div>
<%@include file="/WEB-INF/rodape.jspf" %>
