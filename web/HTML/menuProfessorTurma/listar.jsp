<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Turmas do Professor</h1>
<p class="orientacao">Professor: <strong><c:out value="${nome}"/></strong></p>
<form action="Controller.fwk" method="post">
    <input type="hidden" name="_action" value="cadastro.professorturma.Inserir"/>
    <input type="hidden" name="codigoUsuario" value="${codigoUsuario}"/>
    <div class="botoes">
        <input type="submit" value="Novo"/>
        <a class="retorno" href="Controller.fwk?_action=cadastro.usuario.ListarProfessor">Voltar</a>
    </div>
    <table class="grade lista">
        <tr><th>Ações</th><th>Turma</th></tr>
        <c:forEach items="${action.listaProfessorTurmas}" var="item">
            <tr class="registro">
                <td>
                    <button type="submit" name="codigoProfessorTurma" value="${item.codigoProfessorTurma}" class="remover"
                            onclick="if (!confirm('Desvincular o professor desta turma?')) return false; this.form._action.value='cadastro.professorturma.Excluir';">
                        <span aria-hidden="true">&times;</span> Desvincular
                    </button>
                </td>
                <td><c:out value="${item.turmaDTO.turma}"/></td>
            </tr>
        </c:forEach>
    </table>
    <c:if test="${empty action.listaProfessorTurmas}"><p class="vazio">Nenhum registro encontrado.</p></c:if>
</form>
<%@include file="/WEB-INF/rodape.jspf" %>
