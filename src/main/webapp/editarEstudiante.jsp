<%@page import="persistencia.Estudiantes"%>

<%
    Estudiantes est = (Estudiantes) request.getAttribute("est");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Editar Estudiante</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<h2>Editar Estudiante</h2>

<form action="SvEstudiante" method="POST">

    <input type="hidden" name="id" value="<%= est.getIdEstudiante() %>">

    Nombre: <input type="text" name="nombre" value="<%= est.getNombre() %>"><br>
    Correo: <input type="text" name="correo" value="<%= est.getCorreo() %>"><br>
    Programa: <input type="text" name="programa" value="<%= est.getProgramaAcademico() %>"><br>

    <button type="submit">Guardar cambios</button>
    <a href="index.jsp">Volver al menú</a>

</form>

</body>
</html>