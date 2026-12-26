<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Lançar Notas</h1>
<p class="orientacao"><strong><c:out value="${turmaSelecionada.turma}"/></strong> · <c:out value="${cursoSelecionado.curso}"/> · <c:out value="${disciplinaSelecionada.disciplina}"/></p>
<form method="post" action="Controller.fwk">
    <input type="hidden" name="_action" value="cadastro.nota.Inserir"/>
    <input type="hidden" name="curso" value="${cursoSelecionado.codigoCurso}"/>
    <input type="hidden" name="turma" value="${turmaSelecionada.codigoTurma}"/>
    <input type="hidden" name="disciplina" value="${disciplinaSelecionada.codigoDisciplina}"/>
    <input type="hidden" name="tamanho" value="${fn:length(action.listaAluno)}"/>
    <c:choose>
        <c:when test="${empty action.listaAluno}"><p class="vazio">Nenhum aluno vinculado à turma.</p></c:when>
        <c:otherwise>
            <p class="orientacao">Informe notas inteiras de 0 a 10. Deixe o campo em branco para manter a nota anterior.</p>
            <table class="grade lista escolar lancamento">
                <tr><th>Matrícula</th><th>Aluno</th><th>Nota</th></tr>
                <c:forEach items="${action.listaAluno}" var="aluno" varStatus="i">
                    <tr>
                        <td><input type="hidden" name="codigoAluno${i.index}" value="${aluno.codigoUsuario}"/><c:out value="${aluno.matricula}"/></td>
                        <td><label for="nota${i.index}"><c:out value="${aluno.nome}"/></label></td>
                        <td><input type="text" id="nota${i.index}" name="nota${i.index}" maxlength="2" size="2" pattern="[0-9]|10" title="Informe uma nota inteira de 0 a 10"/></td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
    <div class="botoes">
        <a href="Controller.fwk?_action=cadastro.nota.InserirNotas&amp;turma=${turmaSelecionada.codigoTurma}&amp;curso=${cursoSelecionado.codigoCurso}&amp;disciplina=${disciplinaSelecionada.codigoDisciplina}">Cancelar</a>
        <c:if test="${not empty action.listaAluno}"><input type="submit" value="Gravar"/></c:if>
    </div>
</form>
<%@include file="/WEB-INF/rodape.jspf" %>
