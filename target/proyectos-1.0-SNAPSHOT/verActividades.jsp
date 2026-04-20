<%@page import="java.util.List"%>
<%@page import="persistencia.Actividades"%>

<%
List<Actividades> lista =
(List<Actividades>)request.getAttribute("listaActividades");
%>

<h2>Lista Actividades</h2>

<link rel="stylesheet" href="css/estilos.css">

<a href="actividades.jsp">Nueva Actividad</a>

<table border="1">

<tr>
<th>ID</th>
<th>Nombre</th>
<th>Descripción</th>
<th>Fecha</th>
<th>Proyecto</th>
<th>Acciones</th>
</tr>

<% for(Actividades a : lista){ %>

<tr>
<td><%=a.getIdActividad()%></td>
<td><%=a.getNombre()%></td>
<td><%=a.getDescripcion()%></td>
<td><%=a.getFechaEntrega()%></td>
<td><%=a.getIdProyecto().getNombre()%></td>

<td>
<a href="SvActividad?accion=editar&id=<%=a.getIdActividad()%>">Editar</a>
<a href="SvActividad?accion=eliminar&id=<%=a.getIdActividad()%>">Eliminar</a>
</td>

</tr>

<% } %>

</table>
<a href="index.jsp">Volver al menú</a>