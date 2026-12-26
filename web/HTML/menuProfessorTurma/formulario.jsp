<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Vincular Professor à Turma</h1>
<form class="cadastro" action="Controller.fwk" method="post">
    <input type="hidden" name="_action" value="cadastro.professorturma.Gravar"/>
    <input type="hidden" name="codigoUsuario" value="${codigoUsuario}"/>
    <input type="hidden" name="professor" value="${codigoUsuario}"/>
    <input type="hidden" name="codigoProfessorTurma" value="${action.professorTurmaHelper.professorTurmaDTO.codigoProfessorTurma}"/>
    <%@include file="/WEB-INF/erros.jspf" %>
    <table class="campos" align="center">
        <tr><td align="right">Professor:</td><td><c:out value="${nome}"/></td></tr>
        <tr>
            <td align="right"><label for="turma"><strong>Turma:</strong></label></td>
            <td>
                <select name="turma" id="turma">
                    <option value="-1">Selecione uma turma</option>
                    <c:forEach items="${action.professorTurmaHelper.opcoesTurma}" var="opcao">
                        <option value="${opcao.value}" ${opcao.value == param.turma ? 'selected="selected"' : ''}><c:out value="${opcao.label}"/></option>
                    </c:forEach>
                </select>
            </td>
        </tr>
    </table>
    <div class="botoes">
        <a class="retorno" href="Controller.fwk?_action=cadastro.professorturma.Listar&amp;codigoUsuario=${codigoUsuario}">Cancelar</a>
        <input type="submit" value="Gravar"/>
    </div>
</form>
<%@include file="/WEB-INF/rodape.jspf" %>
