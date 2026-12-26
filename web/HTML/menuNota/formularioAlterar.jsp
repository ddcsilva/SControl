<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<h1>Alterar Nota</h1>
<c:set var="n" value="${action.notaHelper.notaDTO}"/>
<form class="cadastro" action="Controller.fwk" method="post">
    <input type="hidden" name="_action" value="cadastro.nota.AlterarNota"/>
    <input type="hidden" name="codigoNota" value="${n.codigoNota}"/>
    <input type="hidden" name="turma" value="${n.turmaDTO.codigoTurma}"/>
    <input type="hidden" name="curso" value="${n.cursoDTO.codigoCurso}"/>
    <input type="hidden" name="disciplina" value="${n.disciplinaDTO.codigoDisciplina}"/>
    <table class="grade ficha">
        <tr><th scope="row">Aluno</th><td><c:out value="${n.usuarioDTO.nome}"/></td></tr>
        <tr><th scope="row">Curso</th><td><c:out value="${n.cursoDTO.curso}"/></td></tr>
        <tr><th scope="row">Turma</th><td><c:out value="${n.turmaDTO.turma}"/></td></tr>
        <tr><th scope="row">Disciplina</th><td><c:out value="${n.disciplinaDTO.disciplina}"/></td></tr>
        <tr><th scope="row"><label for="nota">Nota</label></th>
            <td><input type="text" name="nota" id="nota" required="required" maxlength="2" size="2" pattern="[0-9]|10" title="Informe uma nota inteira de 0 a 10" value="${fn:escapeXml(n.nota)}"/></td></tr>
    </table>
    <div class="botoes">
        <a class="retorno" href="Controller.fwk?_action=cadastro.nota.Listar&amp;curso=${n.cursoDTO.codigoCurso}&amp;turma=${n.turmaDTO.codigoTurma}&amp;disciplina=${n.disciplinaDTO.codigoDisciplina}">Cancelar</a>
        <input type="submit" value="Gravar"/>
    </div>
</form>
<%@include file="/WEB-INF/rodape.jspf" %>
