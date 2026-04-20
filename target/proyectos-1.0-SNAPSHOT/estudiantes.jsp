<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Registro Estudiante</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<h2>Registrar Estudiante</h2>

<form action="SvEstudiante" method="POST">

Nombre: <input type="text" name="nombre"><br><br>
Correo: <input type="text" name="correo"><br><br>
Programa: <input type="text" name="programa"><br><br>

<button type="submit">Guardar</button>

</form>

<br><br>

<a href="SvEstudiante">Ver estudiantes</a>

<br><br>

<a href="index.jsp">Volver al menú</a>

</body>
</html>