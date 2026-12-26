<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Disciplinas do Curso</h1>
<p class="orientacao">Curso: <strong><c:out value="${curso}"/></strong></p>
<form action="Controller.fwk" method="post">
    <input type="hidden" name="_action" value="cadastro.cursodisciplina.Inserir"/>
    <input type="hidden" name="codigoCurso" value="${codigoCurso}"/>
    <c:if test="${param.origem == 'cadastros'}"><input type="hidden" name="origem" value="cadastros"/></c:if>
    <div class="botoes">
        <input type="submit" value="Novo"/>
        <a class="retorno" href="Controller.fwk?_action=cadastro.${param.origem == 'cadastros' ? 'curso.Listar' : 'cursodisciplina.ListarCurso'}">Voltar</a>
    </div>
    <table class="grade lista">
        <tr><th>Ações</th><th>Disciplina</th></tr>
        <c:forEach items="${action.listaCursoDisciplinas}" var="item">
            <tr class="registro">
                <td>
                    <button type="submit" name="codigoCursoDisciplina" value="${item.codigoCursoDisciplina}" class="remover"
                            onclick="if (!confirm('Desvincular a disciplina deste curso?')) return false; this.form._action.value='cadastro.cursodisciplina.Excluir';">
                        <span aria-hidden="true">&times;</span> Desvincular
                    </button>
                </td>
                <td><c:out value="${item.disciplinaDTO.disciplina}"/></td>
            </tr>
        </c:forEach>
    </table>
    <c:if test="${empty action.listaCursoDisciplinas}"><p class="vazio">Nenhum registro encontrado.</p></c:if>
</form>
<%@include file="/WEB-INF/rodape.jspf" %>
