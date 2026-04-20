<%@page import="persistencia.Proyectos"%>

<%
Proyectos p =
(Proyectos) request.getAttribute("proyecto");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Editar Proyecto</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<h2>Editar Proyecto</h2>

<form action="SvProyecto" method="POST">

<input type="hidden"
name="id"
value="<%=p.getIdProyecto()%>">

Nombre:<br>
<input type="text"
name="nombre"
value="<%=p.getNombre()%>">
<br><br>

Descripción:<br>
<input type="text"
name="descripcion"
value="<%=p.getDescripcion()%>">
<br><br>

Fecha Inicio:<br>
<input type="date"
name="fechaInicio">
<br><br>

Fecha Fin:<br>
<input type="date"
name="fechaFin">
<br><br>

ID Docente:<br>
<input type="number"
name="idDocente"
value="<%=p.getIdDocente().getIdDocente()%>">
<br><br>

<button type="submit">Actualizar</button>

</form>

<br>
<a href="SvProyecto">Volver</a>
<a href="index.jsp">Volver al menú</a>

</body>
</html>