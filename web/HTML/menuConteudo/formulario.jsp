<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<div class="caderneta">
    <h1>${item.codigoConteudo == -1 ? 'Cadastrar' : 'Editar'} conteúdo</h1>
    <%@include file="/WEB-INF/aula.jspf" %>
    <form class="editor" action="Controller.fwk?utf8=1${fn:escapeXml(contexto)}" method="post">
        <input type="hidden" name="_action" value="cadastro.conteudo.${item.codigoConteudo == -1 ? 'Gravar' : 'GravarAlteracao'}"/>
        <input type="hidden" name="codigoChave" value="${aula.codigoChave}"/>
        <input type="hidden" name="codigoConteudo" value="${item.codigoConteudo}"/>
        <label><span>Conteúdo da aula</span><textarea name="conteudo" required="required" maxlength="255" rows="4" cols="60"><c:out value="${item.conteudo}"/></textarea></label>
        <label><span>Observações</span><textarea name="observacao" maxlength="255" rows="3" cols="60"><c:out value="${item.observacao}"/></textarea></label>
        <div class="botoes"><a href="Controller.fwk?_action=cadastro.chave.Alterar${dadosAula}">Cancelar</a> <input type="submit" value="Gravar"/></div>
    </form>
</div>
<%@include file="/WEB-INF/rodape.jspf" %>
