package com.ucompensar.proyectos;

import com.google.gson.Gson;
import java.io.IOException;
import java.io.BufferedReader;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import logica.EstudianteService;
import persistencia.Estudiantes;

@WebServlet(name = "ApiEstudiantes",
        urlPatterns = {"/ApiEstudiantes"})
public class ApiEstudiantes extends HttpServlet {

    EstudianteService control
            = new EstudianteService();

    Gson gson = new Gson();

    // GET = LISTAR
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        List<Estudiantes> lista = control.traerEstudiantes();

        String json = "[";

        for (int i = 0; i < lista.size(); i++) {

            Estudiantes e = lista.get(i);

            json += "{";
            json += "\"idEstudiante\":" + e.getIdEstudiante() + ",";
            json += "\"nombre\":\"" + e.getNombre() + "\",";
            json += "\"correo\":\"" + e.getCorreo() + "\",";
            json += "\"programaAcademico\":\"" + e.getProgramaAcademico() + "\"";
            json += "}";

            if (i < lista.size() - 1) {
                json += ",";
            }
        }

        json += "]";

        response.getWriter().write(json);
    }

    // POST = CREAR
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        String nombre
                = request.getParameter("nombre");

        String correo
                = request.getParameter("correo");

        String programa
                = request.getParameter("programa");

        control.crearEstudiante(
                nombre, correo, programa);

        response.getWriter()
                .write("{\"mensaje\":\"creado\"}");
    }

    // PUT = EDITAR
    @Override
    protected void doPut(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        int id = Integer.parseInt(
                request.getParameter("id"));

        String nombre
                = request.getParameter("nombre");

        String correo
                = request.getParameter("correo");

        String programa
                = request.getParameter("programa");

        control.editarEstudiante(
                id, nombre, correo, programa);

        response.getWriter()
                .write("{\"mensaje\":\"editado\"}");
    }

    // DELETE = ELIMINAR
    @Override
    protected void doDelete(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        int id = Integer.parseInt(
                request.getParameter("id"));

        control.eliminarEstudiante(id);

        response.getWriter()
                .write("{\"mensaje\":\"eliminado\"}");
    }
}
