<%@page import="java.util.List"%>
<%@page import="persistencia.Entregables"%>

<%
List<Entregables> lista =
(List<Entregables>)request.getAttribute("listaEntregables");
%>

<h2>Lista Entregables</h2>
<link rel="stylesheet" href="css/estilos.css">
<a href="entregables.jsp">Nuevo Entregable</a>

<table border="1">

<tr>
<th>ID</th>
<th>Estado</th>
<th>Fecha</th>
<th>Actividad</th>
<th>Estudiante</th>
<th>Acciones</th>
</tr>

<% for(Entregables e : lista){ %>

<tr>

<td><%=e.getIdEntregable()%></td>
<td><%=e.getEstado()%></td>
<td><%=e.getFechaSubida()%></td>

<td><%= e.getIdActividad() != null ? e.getIdActividad().getNombre() : "Sin actividad" %></td>

<td><%= e.getIdEstudiante() != null ? e.getIdEstudiante().getNombre() : "Sin estudiante" %></td>

<td>
<a href="SvEntregable?accion=editar&id=<%=e.getIdEntregable()%>">Editar</a>
<a href="SvEntregable?accion=eliminar&id=<%=e.getIdEntregable()%>">Eliminar</a>
</td>

</tr>

<% } %>

</table>

<a href="index.jsp">Volver al menú</a>