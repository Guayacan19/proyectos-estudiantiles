<h2>Registrar Entregable</h2>
<link rel="stylesheet" href="css/estilos.css">

<form action="SvEntregable" method="POST">
    <link rel="stylesheet" href="css/estilos.css">

Estado:<br>
<select name="estado">
<option>Pendiente</option>
<option>En progreso</option>
<option>Entregado</option>
</select><br><br>

Fecha subida:<br>
<input type="date" name="fechaSubida"><br><br>

ID Actividad:<br>
<input type="number" name="idActividad"><br><br>

ID Estudiante:<br>
<input type="number" name="idEstudiante"><br><br>

<button type="submit">Guardar</button>

</form>

<br>
<a href="SvEntregable">Ver entregables</a>
<a href="index.jsp">Volver al menú</a>