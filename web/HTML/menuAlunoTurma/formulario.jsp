<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Vincular Aluno à Turma</h1>
<form class="cadastro" action="Controller.fwk" method="post">
    <input type="hidden" name="_action" value="cadastro.alunoturma.Gravar"/>
    <input type="hidden" name="codigoUsuario" value="${codigoUsuario}"/>
    <input type="hidden" name="aluno" value="${codigoUsuario}"/>
    <input type="hidden" name="codigoAlunoTurma" value="${action.alunoTurmaHelper.alunoTurmaDTO.codigoAlunoTurma}"/>
    <%@include file="/WEB-INF/erros.jspf" %>
    <table class="campos" align="center">
        <tr><td align="right">Aluno:</td><td><c:out value="${nome}"/></td></tr>
        <tr>
            <td align="right"><label for="turma"><strong>Turma:</strong></label></td>
            <td>
                <select name="turma" id="turma">
                    <option value="-1">Selecione uma turma</option>
                    <c:forEach items="${action.alunoTurmaHelper.opcoesTurma}" var="opcao">
                        <option value="${opcao.value}" ${opcao.value == param.turma ? 'selected="selected"' : ''}><c:out value="${opcao.label}"/></option>
                    </c:forEach>
                </select>
            </td>
        </tr>
    </table>
    <div class="botoes">
        <a class="retorno" href="Controller.fwk?_action=cadastro.alunoturma.Listar&amp;codigoUsuario=${codigoUsuario}">Cancelar</a>
        <input type="submit" value="Gravar"/>
    </div>
</form>
<%@include file="/WEB-INF/rodape.jspf" %>
