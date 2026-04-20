<%@page import="java.util.List"%>
<%@page import="persistencia.Docentes"%>

<%
List<Docentes> lista =
(List<Docentes>) request.getAttribute("listaDocentes");
%>

<h2>Lista de Docentes</h2>
<link rel="stylesheet" href="css/estilos.css">

<a href="docentes.jsp">Nuevo docente</a>

<br><br>

<table border="1">

<tr>
<th>ID</th>
<th>Nombre</th>
<th>Correo</th>
<th>Área</th>
<th>Acciones</th>
</tr>

<% for(Docentes d : lista){ %>

<tr>
<td><%= d.getIdDocente()%></td>
<td><%= d.getNombre()%></td>
<td><%= d.getCorreo()%></td>
<td><%= d.getArea()%></td>

<td>
<a href="SvDocente?accion=editar&id=<%=d.getIdDocente()%>">
Editar
</a>

<a href="SvDocente?accion=eliminar&id=<%=d.getIdDocente()%>">
Eliminar
</a>
</td>

</tr>

<% } %>

</table>

<a href="index.jsp">Volver al menú</a>