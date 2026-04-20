<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="css/estilos.css">
<h2>Registrar Docente</h2>

<form action="SvDocente" method="POST">

Nombre:<br>
<input type="text" name="nombre"><br><br>

Correo:<br>
<input type="text" name="correo"><br><br>

Área:<br>
<input type="text" name="area"><br><br>

<button type="submit">Guardar</button>

</form>

<br>
<a href="SvDocente">Ver docentes</a>
<a href="index.jsp">Volver al menú</a>