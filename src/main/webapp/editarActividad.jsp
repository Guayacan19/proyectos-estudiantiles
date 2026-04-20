<%@page import="persistencia.Actividades"%>

<%
Actividades a =
(Actividades)request.getAttribute("actividad");
%>

<h2>Editar Actividad</h2>
<link rel="stylesheet" href="css/estilos.css">
<form action="SvActividad" method="POST">

<input type="hidden"
name="id"
value="<%=a.getIdActividad()%>">

Nombre:<br>
<input type="text"
name="nombre"
value="<%=a.getNombre()%>"><br><br>

Descripción:<br>
<input type="text"
name="descripcion"
value="<%=a.getDescripcion()%>"><br><br>

Fecha Entrega:<br>
<input type="date"
name="fechaEntrega"><br><br>

ID Proyecto:<br>
<input type="number"
name="idProyecto"
value="<%=a.getIdProyecto().getIdProyecto()%>"><br><br>

<button type="submit">Actualizar</button>
<a href="index.jsp">Volver al menú</a>

</form>