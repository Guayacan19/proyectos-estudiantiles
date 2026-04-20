<%@page import="java.util.List"%>
<%@page import="persistencia.Proyectos"%>

<%
List<Proyectos> lista =
(List<Proyectos>) request.getAttribute("listaProyectos");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Lista Proyectos</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<h2>Lista de Proyectos</h2>

<a href="proyectos.jsp">Nuevo Proyecto</a>
<br><br>
<a href="index.jsp">Menú Principal</a>

<br><br>

<table border="1">

<tr>
<th>ID</th>
<th>Nombre</th>
<th>Descripción</th>
<th>Fecha Inicio</th>
<th>Fecha Fin</th>
<th>Docente</th>
<th>Acciones</th>
</tr>

<% for(Proyectos p : lista){ %>

<tr>

<td><%= p.getIdProyecto()%></td>
<td><%= p.getNombre()%></td>
<td><%= p.getDescripcion()%></td>
<td><%= p.getFechaInicio()%></td>
<td><%= p.getFechaFin()%></td>

<td>
<%= p.getIdDocente().getNombre()%>
</td>

<td>

<a href="SvProyecto?accion=editar&id=<%=p.getIdProyecto()%>">
Editar
</a>

|

<a href="SvProyecto?accion=eliminar&id=<%=p.getIdProyecto()%>">
Eliminar
</a>

</td>

</tr>

<% } %>

</table>

<a href="index.jsp">Volver al menú</a>

</body>
</html>