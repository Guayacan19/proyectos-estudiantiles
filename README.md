Sistema de Gestión de Proyectos Estudiantiles
Descripción :
Aplicación web desarrollada en Java para administrar proyectos estudiantiles.

El sistema permite registrar estudiantes, docentes, proyectos, actividades y entregables, facilitando el seguimiento académico y organizacional.


Tecnologías Utilizadas :
Java
JSP
Servlets
JPA
MySQL
Apache Tomcat
HTML
CSS
JavaScript (Fetch API)
Maven

Funcionalidades Estudiantes:
Registrar estudiantes
Listar estudiantes
Editar estudiantes
Eliminar estudiantes

Docentes :
Registrar docentes
Listar docentes
Editar docentes
Eliminar docentes

Proyectos :
Registrar proyectos
Asignar docente responsable
Editar proyectos
Eliminar proyectos

Actividades :

Registrar actividades por proyecto
Editar actividades
Eliminar actividades

Entregables :

Registrar entregables
Asociar estudiante y actividad
Actualizar estado: Pendiente, En progreso, Entregado

API REST en JSON :

/ApiEstudiantes
/ApiProyectos
/ApiActividades
/ApiEntregables
Métodos: GET, POST, PUT, DELETE

Base de Datos :

Nombre: proyectos_estudiantiles
Tablas:
estudiantes
docentes
proyectos
actividades
entregables

Cómo Ejecutar el Proyecto :

Iniciar MySQL desde XAMPP.
Crear la base de datos proyectos_estudiantiles.
Abrir proyecto en NetBeans.
Verificar persistence.xml.
Ejecutar en Apache Tomcat.
Abrir http://localhost:8080/proyectos/

Arquitectura :

Entidades
Persistencia
Servicios
Servlets
API REST
Vistas JSP

Autor
Fabian Esteban Guayacan Neva
