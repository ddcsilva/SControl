<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<div class="caderneta">
    <h1>Diário de Classe</h1>
    <%@include file="/WEB-INF/aula.jspf" %>
    <div class="secao">
        <h2>Conteúdo</h2>
        <c:if test="${editar}"><a href="Controller.fwk?_action=cadastro.conteudo.Inserir${dadosAula}">Cadastrar conteúdo</a></c:if>
    </div>
    <c:if test="${empty conteudos}"><p class="pendente">Conteúdo pendente.</p></c:if>
    <c:if test="${not empty conteudos}">
        <table class="grade conteudos">
            <tr><th>Conteúdo</th><th>Observações</th><c:if test="${editar}"><th>Ações</th></c:if></tr>
            <c:forEach items="${conteudos}" var="c">
                <tr>
                    <td class="texto"><c:out value="${c.conteudo}"/></td>
                    <td class="texto"><c:out value="${c.observacao}"/></td>
                    <c:if test="${editar}">
                        <td class="acoes">
                            <a class="botao" href="Controller.fwk?_action=cadastro.conteudo.Alterar${dadosAula}&amp;codigoConteudo=${c.codigoConteudo}">Editar</a>
                            <form action="Controller.fwk?utf8=1${fn:escapeXml(contexto)}" method="post" onsubmit="return confirm('Excluir este conteúdo da aula?');">
                                <input type="hidden" name="_action" value="cadastro.conteudo.Excluir"/>
                                <input type="hidden" name="codigoChave" value="${aula.codigoChave}"/>
                                <input type="hidden" name="codigoConteudo" value="${c.codigoConteudo}"/>
                                <button type="submit" class="remover"><span aria-hidden="true">&times;</span> Excluir</button>
                            </form>
                        </td>
                    </c:if>
                </tr>
            </c:forEach>
        </table>
    </c:if>
    <div class="secao">
        <h2>Frequência</h2>
        <c:if test="${editar}"><a href="Controller.fwk?_action=cadastro.presenca.ListarAlunos${dadosAula}">${empty frequencias ? 'Lançar' : 'Editar'} frequência</a></c:if>
    </div>
    <c:if test="${empty frequencias}"><p class="pendente">Frequência pendente.</p></c:if>
    <c:if test="${not empty frequencias}">
        <table class="grade">
            <tr><th>Aluno</th><th>Aulas</th><th>Presenças</th><th>Faltas</th></tr>
            <c:forEach items="${frequencias}" var="f">
                <tr><td><c:out value="${f.usuarioDTO.nome}"/></td><td>${f.totalAula}</td><td>${f.presenca}</td><td>${f.totalAula - f.presenca}</td></tr>
            </c:forEach>
        </table>
    </c:if>
    <div class="botoes">
        <a href="${fn:escapeXml(voltar)}">Voltar</a>
        <c:if test="${not editar}"><a class="botao" href="Controller.fwk?_action=cadastro.chave.Alterar${dadosAula}">Editar diário</a></c:if>
    </div>
</div>
<%@include file="/WEB-INF/rodape.jspf" %>
