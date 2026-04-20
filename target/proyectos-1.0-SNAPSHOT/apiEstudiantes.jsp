<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="css/estilos.css">

<!DOCTYPE html>
<html>
<head>
    <title>API Estudiantes</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

<h2>Lista Estudiantes</h2>

<button onclick="cargarDatos()">Cargar Estudiantes</button>

<br><br>

<table border="1">
    <thead>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Correo</th>
            <th>Programa</th>
        </tr>
    </thead>

    <tbody id="cuerpoTabla">

    </tbody>
</table>

<script>

function cargarDatos() {

fetch("ApiEstudiantes")
.then(res => res.json())
.then(data => {

    console.log(data);

    let cuerpo =
    document.getElementById("cuerpoTabla");

    cuerpo.innerHTML = "";

    for(let i = 0; i < data.length; i++) {

        let fila = "<tr>";

        fila += "<td>" + data[i].idEstudiante + "</td>";
        fila += "<td>" + data[i].nombre + "</td>";
        fila += "<td>" + data[i].correo + "</td>";
        fila += "<td>" + data[i].programaAcademico + "</td>";

        fila += "</tr>";

        cuerpo.innerHTML += fila;
    }

})
.catch(error => console.log(error));

}

</script>

</body>
</html>