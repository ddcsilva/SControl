<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<div class="caderneta">
    <h1>Frequência</h1>
    <%@include file="/WEB-INF/aula.jspf" %>
    <c:if test="${empty action.alunos}"><p class="vazio">Nenhum aluno vinculado à turma.</p></c:if>
    <form action="Controller.fwk?utf8=1${fn:escapeXml(contexto)}" method="post">
        <input type="hidden" name="_action" value="cadastro.presenca.Inserir"/>
        <input type="hidden" name="codigoChave" value="${aula.codigoChave}"/>
        <input type="hidden" name="tamanho" value="${action.tamanho}"/>
        <c:if test="${not empty action.alunos}">
            <p>Marque as presenças. O diário guarda apenas o total de cada aluno nas quatro aulas.</p>
            <table class="grade">
                <tr><th>Aluno</th><th>1ª aula</th><th>2ª aula</th><th>3ª aula</th><th>4ª aula</th></tr>
                <c:forEach items="${action.alunos}" var="aluno" varStatus="pos">
                    <tr>
                        <td><input type="hidden" name="codigoUsuario${pos.index}" value="${aluno.usuarioDTO.codigoUsuario}"/>
                            <c:out value="${aluno.usuarioDTO.nome}"/></td>
                        <c:forEach items="primeira,segunda,terceira,quarta" var="ordem" varStatus="periodo">
                            <td><input type="checkbox" name="${ordem}aula${pos.index}" aria-label="${fn:escapeXml(aluno.usuarioDTO.nome)}, ${ordem} aula"
                                       ${action.presencas[pos.index] ge periodo.count ? 'checked="checked"' : ''}/></td>
                        </c:forEach>
                    </tr>
                </c:forEach>
            </table>
        </c:if>
        <div class="botoes">
            <a href="Controller.fwk?_action=cadastro.chave.Alterar${dadosAula}">Cancelar</a>
            <c:if test="${not empty action.alunos}"><input type="submit" value="Gravar"/></c:if>
        </div>
    </form>
</div>
<%@include file="/WEB-INF/rodape.jspf" %>
