<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Vincular Disciplina ao Curso</h1>
<form class="cadastro" action="Controller.fwk" method="post">
    <input type="hidden" name="_action" value="cadastro.cursodisciplina.Gravar"/>
    <input type="hidden" name="codigoCurso" value="${codigoCurso}"/>
    <c:if test="${param.origem == 'cadastros'}"><input type="hidden" name="origem" value="cadastros"/></c:if>
    <input type="hidden" name="curso" value="${codigoCurso}"/>
    <input type="hidden" name="codigoCursoDisciplina" value="${action.cursoDisciplinaHelper.cursoDisciplinaDTO.codigoCursoDisciplina}"/>
    <%@include file="/WEB-INF/erros.jspf" %>
    <table class="campos" align="center">
        <tr><td align="right">Curso:</td><td><c:out value="${curso}"/></td></tr>
        <tr>
            <td align="right"><label for="disciplina"><strong>Disciplina:</strong></label></td>
            <td>
                <select name="disciplina" id="disciplina">
                    <option value="-1">Selecione uma disciplina</option>
                    <c:forEach items="${action.cursoDisciplinaHelper.opcoesDisciplina}" var="opcao">
                        <option value="${opcao.value}" ${opcao.value == param.disciplina ? 'selected="selected"' : ''}><c:out value="${opcao.label}"/></option>
                    </c:forEach>
                </select>
            </td>
        </tr>
    </table>
    <div class="botoes">
        <a class="retorno" href="Controller.fwk?_action=cadastro.cursodisciplina.Listar&amp;codigoCurso=${codigoCurso}${param.origem == 'cadastros' ? '&amp;origem=cadastros' : ''}">Cancelar</a>
        <input type="submit" value="Gravar"/>
    </div>
</form>
<%@include file="/WEB-INF/rodape.jspf" %>
