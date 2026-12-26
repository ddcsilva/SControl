<%@page pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="calendario" value="${true}"/>
<%@include file="/WEB-INF/topo.jspf" %>
<div class="caderneta">
    <h1>${relatorio ? 'Relatório de Frequência' : 'Diário de Classe'}</h1>
    <form class="filtros" action="Controller.fwk" method="get">
        <input type="hidden" name="_action" value="${relatorio ? 'cadastro.relatorio.ConsultaRelatorio' : 'cadastro.chave.Listar'}"/>
        <%@include file="/WEB-INF/selecao.jspf" %>
        <div class="rodape-filtros">
            <p>Selecione a turma. Para consultar todo o período, deixe as datas em branco.</p>
            <div class="botoes">
                <input type="submit" value="Consultar"/>
                <a href="Controller.fwk?_action=${relatorio ? 'cadastro.relatorio.ListarModulos' : 'cadastro.chave.ListarMes'}">Limpar</a>
                <c:if test="${not relatorio}">
                    <a class="botao" href="Controller.fwk?_action=cadastro.chave.Inserir${fn:escapeXml(contexto)}">Nova Aula</a>
                </c:if>
            </div>
        </div>
    </form>
    <c:if test="${not empty filtro}">
        <c:choose>
            <c:when test="${relatorio}"><%@include file="/WEB-INF/relatorio.jspf" %></c:when>
            <c:otherwise><%@include file="/WEB-INF/aulas.jspf" %></c:otherwise>
        </c:choose>
    </c:if>
</div>
<%@include file="/WEB-INF/rodape.jspf" %>
