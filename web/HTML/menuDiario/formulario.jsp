<%@page pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="calendario" value="${true}"/>
<%@include file="/WEB-INF/topo.jspf" %>
<div class="caderneta">
    <h1>Nova Aula</h1>
    <form class="filtros" action="Controller.fwk?utf8=1${fn:escapeXml(contexto)}" method="post">
        <input type="hidden" name="_action" value="cadastro.chave.Gravar2"/>
        <input type="hidden" name="codigoChave" value="-1"/>
        <c:set var="nova" value="${true}"/>
        <%@include file="/WEB-INF/selecao.jspf" %>
        <div class="rodape-filtros">
            <p>Preencha todos os campos. Se já houver uma aula com esses dados, o diário será aberto.</p>
            <div class="botoes">
                <a href="${fn:escapeXml(voltar)}">Cancelar</a>
                <input type="submit" value="Gravar"/>
            </div>
        </div>
    </form>
</div>
<%@include file="/WEB-INF/rodape.jspf" %>
