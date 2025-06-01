<%@ page session="false" %>
<%@ taglib uri="http://jsptags.com/tags/navigation/pager" prefix="pg" %>
<jsp:useBean id="currentPageNumber" type="java.lang.Integer" scope="request"/>
<link href="include/css/estilo.css" rel="stylesheet" type="text/css">

<pg:index export="totalItems=itemCount">
<pg:page export="firstItem, lastItem">
<div class="p2">
Exibindo resultados <strong><%= firstItem %>-<%= lastItem %></strong> de <strong><%= totalItems %></strong> encontrados
</div>
</pg:page>

<table border=0 cellpadding=0 width=10% cellspacing=0>
<tr><td>&nbsp;</td></tr>
<tr align=center valign=top>
<td valign=bottom class="p2">Página:&nbsp;</td>
<pg:first export="firstPageUrl=pageUrl" unless="current">
  <td class="p2"><a href="<%= firstPageUrl %>">|&lt;</a>&nbsp;</td>
</pg:first>
<pg:prev export="pageUrl" ifnull="<%= true %>">
  <% if (pageUrl != null) { %>
    <td align=right class="p2"><A HREF="<%= pageUrl %>"><b>Anterior</b></A>&nbsp;&nbsp;</td>
  <% } else { %>
    <td></td>
  <% } %>
</pg:prev>
<pg:pages>
  <% if (pageNumber == currentPageNumber) { %>
    <td class="p2"><font color=#A90A08><%= pageNumber %></font>&nbsp;&nbsp;</td>
  <% } else { %>
    <td class="p2"><A HREF="<%= pageUrl %>"><%= pageNumber %></A>&nbsp;&nbsp;</td>
  <% } %>
</pg:pages>
<pg:next export="pageUrl" ifnull="<%= true %>">
  <% if (pageUrl != null) { %>
    <td class="p2">&nbsp;<A HREF="<%= pageUrl %>"><b>Próximo</b></A></td>
  <% } else { %>
    <td></td>
  <% } %> 
</pg:next>
<pg:last export="lastPageUrl=pageUrl" unless="current">
  <td class="p2">&nbsp;<a href="<%= lastPageUrl %>">&gt;|</a><td>
</pg:last>
</tr>
</table>
</pg:index>

