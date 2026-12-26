<%@page pageEncoding="UTF-8" %>
<%@include file="/WEB-INF/topo.jspf" %>
<c:set var="entidade" value="curso"/>
<c:set var="vinculos" value="${rotaMenu == 'cadastro.cursodisciplina.ListarCurso'}"/>
<c:set var="listagem" value="${vinculos ? 'cursodisciplina.ListarCurso' : 'curso.Listar'}"/>
<h1>${vinculos ? 'Escolha um curso' : 'Lista de Cursos'}</h1>
<%@include file="/WEB-INF/listaCadastro.jspf" %>
<table class="grade lista">
    <tr><c:if test="${not vinculos}"><th>Ações</th></c:if><th class="acoes">Vínculos</th><th>Curso</th></tr>
    <c:forEach items="${action.listaCursos}" var="item">
        <tr class="registro">
            <c:if test="${not vinculos}">
            <td>
                <a class="botao" href="Controller.fwk?_action=cadastro.curso.Alterar&amp;codigoCurso=${item.codigoCurso}">Editar</a>
                <a class="botao detalhes" href="Controller.fwk?_action=cadastro.curso.Selecionar&amp;codigoCurso=${item.codigoCurso}">Detalhes</a>
            </td>
            </c:if>
            <td class="acoes"><a class="botao vinculo" href="Controller.fwk?_action=cadastro.cursodisciplina.Listar&amp;codigoCurso=${item.codigoCurso}${vinculos ? '' : '&amp;origem=cadastros'}">Disciplinas</a></td>
            <td><c:out value="${item.curso}"/></td>
        </tr>
    </c:forEach>
</table>
<c:if test="${empty action.listaCursos}"><p class="vazio">Nenhum registro encontrado.</p></c:if>
<%@include file="/WEB-INF/rodape.jspf" %>
