<%@page import="java.util.List"%>
<%@page import="persistencia.Estudiantes"%>

<%
List<Estudiantes> lista =
(List<Estudiantes>) request.getAttribute("lista");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Lista Estudiantes</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<h2>Lista de Estudiantes</h2>

<a href="estudiantes.jsp">Nuevo Estudiante</a>

<table border="1">

<tr>
    <th>ID</th>
    <th>Nombre</th>
    <th>Correo</th>
    <th>Programa</th>
    <th>Acciones</th>
</tr>

<% if(lista != null){ %>
<% for(Estudiantes e : lista){ %>

<tr>

<td><%= e.getIdEstudiante() %></td>
<td><%= e.getNombre() %></td>
<td><%= e.getCorreo() %></td>
<td><%= e.getProgramaAcademico() %></td>

<td>
    <a href="SvEstudiante?idEditar=<%=e.getIdEstudiante()%>">
        Editar
    </a>

    <a href="SvEstudiante?idEliminar=<%=e.getIdEstudiante()%>">
        Eliminar
    </a>
</td>

</tr>

<% } %>
<% } %>

</table>

<br>
<a href="index.jsp">Volver al menú</a>

</body>
</html>