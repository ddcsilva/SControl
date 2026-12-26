<%@page pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="rota" value="${requestScope.rotaMenu}"/>
<c:set var="perfil" value="${user.tipoUsuario == 1 ? 'Administrador' : user.tipoUsuario == 2 ? 'Professor' : 'Aluno'}"/>
<c:choose>
    <c:when test="${fn:contains(rota,'vinculos') || fn:contains(rota,'alunoturma.') ||
                    fn:contains(rota,'professorturma.') || fn:contains(rota,'cursodisciplina') ||
                    fn:contains(rota,'usuario.ListarAluno') || fn:contains(rota,'usuario.ListarProfessor')}">
        <c:set var="secao" value="vinculos"/>
    </c:when>
    <c:when test="${fn:contains(rota,'relatorio')}"><c:set var="secao" value="relatorios"/></c:when>
    <c:when test="${fn:contains(rota,'nota.') || fn:contains(rota,'menuNota')}"><c:set var="secao" value="notas"/></c:when>
    <c:when test="${fn:contains(rota,'falta.')}"><c:set var="secao" value="faltas"/></c:when>
    <c:when test="${user.tipoUsuario == 3 and fn:contains(rota,'suporte')}"><c:set var="secao" value="suporte"/></c:when>
    <c:when test="${fn:contains(rota,'cadastro')}">
        <c:set var="secao" value="${user.tipoUsuario == 1 ? 'cadastros' : 'diario'}"/>
    </c:when>
    <c:otherwise><c:set var="secao" value="principal"/></c:otherwise>
</c:choose>
<div id="menu" role="navigation" aria-label="Menu principal" data-letra="${param.letra}" data-pagina="${param.paginaLista}">
    <ul>
        <c:choose>
            <c:when test="${user.tipoUsuario == 1}">
                <li><a href="Controller.fwk?_action=HTML/menuAdministrador/administrador.jsp" ${secao == 'principal' ? 'aria-current="page"' : ''}>Principal</a></li>
                <li><a href="Controller.fwk?_action=HTML/menuAdministrador/cadastros.jsp" ${secao == 'cadastros' ? 'aria-current="page"' : ''}>Cadastros</a></li>
                <li><a href="Controller.fwk?_action=HTML/menuAdministrador/vinculos.jsp" ${secao == 'vinculos' ? 'aria-current="page"' : ''}>Vínculos</a></li>
                <li><a href="Controller.fwk?_action=HTML/menuAdministrador/relatorios.jsp" ${secao == 'relatorios' ? 'aria-current="page"' : ''}>Relatórios</a></li>
            </c:when>
            <c:when test="${user.tipoUsuario == 2}">
                <li><a href="Controller.fwk?_action=HTML/menuProfessor/professor.jsp" ${secao == 'principal' ? 'aria-current="page"' : ''}>Principal</a></li>
                <li><a href="Controller.fwk?_action=cadastro.chave.ListarMes" ${secao == 'diario' ? 'aria-current="page"' : ''}>Diário de Classe</a></li>
                <li><a href="Controller.fwk?_action=HTML/menuNota/selecao.jsp" ${secao == 'notas' ? 'aria-current="page"' : ''}>Notas</a></li>
                <li><a href="Controller.fwk?_action=cadastro.relatorio.ListarModulos" ${secao == 'relatorios' ? 'aria-current="page"' : ''}>Relatórios</a></li>
            </c:when>
            <c:otherwise>
                <li><a href="Controller.fwk?_action=HTML/menuAluno/aluno.jsp" ${secao == 'principal' ? 'aria-current="page"' : ''}>Principal</a></li>
                <li><a href="Controller.fwk?_action=cadastro.alunonota.ConsultarNota" ${secao == 'notas' ? 'aria-current="page"' : ''}>Minhas Notas</a></li>
                <li><a href="Controller.fwk?_action=cadastro.alunofalta.ListarModulos" ${secao == 'faltas' ? 'aria-current="page"' : ''}>Minhas Faltas</a></li>
                <li><a href="Controller.fwk?_action=HTML/menuAluno/suporte.jsp" ${secao == 'suporte' ? 'aria-current="page"' : ''}>Suporte</a></li>
            </c:otherwise>
        </c:choose>
        <li><a href="Controller.fwk?_action=login.Logoff">Sair</a></li>
    </ul>
    <span class="usuario">
        <img src="imagens/perfil.gif" width="16" height="16" alt="" />
        <strong><c:out value="${user.nome}"/></strong><c:if test="${user.nome != perfil}"> (${perfil})</c:if>
    </span>
</div>
<c:if test="${not empty requestScope.mensagem}"><div class="mensagem" role="status"><c:out value="${mensagem}"/></div></c:if>
<c:if test="${not empty requestScope.aviso}"><div class="aviso" role="status"><c:out value="${aviso}"/></div></c:if>
<c:if test="${not empty requestScope.erro}"><div class="aviso" role="alert"><c:out value="${erro}"/></div></c:if>
<script type="text/javascript" src="javaScript/listas.js?v=2010-5"></script>
