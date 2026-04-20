<%@page import="persistencia.Docentes"%>

<%
Docentes d =
(Docentes) request.getAttribute("docente");
%>

<h2>Editar Docente</h2>
<link rel="stylesheet" href="css/estilos.css">

<form action="SvDocente" method="POST">

<input type="hidden"
name="id"
value="<%=d.getIdDocente()%>">

Nombre:<br>
<input type="text"
name="nombre"
value="<%=d.getNombre()%>"><br><br>

Correo:<br>
<input type="text"
name="correo"
value="<%=d.getCorreo()%>"><br><br>

Área:<br>
<input type="text"
name="area"
value="<%=d.getArea()%>"><br><br>

<button type="submit">Actualizar</button>
<a href="index.jsp">Volver al menú</a>

</form>