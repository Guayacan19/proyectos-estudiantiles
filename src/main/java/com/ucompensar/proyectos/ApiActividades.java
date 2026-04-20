package com.ucompensar.proyectos;

import com.google.gson.Gson;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import logica.ActividadService;
import persistencia.Actividades;

@WebServlet(name = "ApiActividades",
urlPatterns = {"/ApiActividades"})
public class ApiActividades extends HttpServlet {

    ActividadService control =
            new ActividadService();

    Gson gson = new Gson();

    // LISTAR
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType(
        "application/json;charset=UTF-8");

        List<Actividades> lista =
                control.listar();

        response.getWriter()
                .write(gson.toJson(lista));
    }

    // CREAR
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombre =
        request.getParameter("nombre");

        String descripcion =
        request.getParameter("descripcion");

        String fechaEntrega =
        request.getParameter("fechaEntrega");

        int idProyecto =
        Integer.parseInt(
        request.getParameter("idProyecto"));

        control.crear(
        nombre, descripcion,
        fechaEntrega, idProyecto);

        response.getWriter()
        .write("{\"mensaje\":\"creado\"}");
    }

    // EDITAR
    @Override
    protected void doPut(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id =
        Integer.parseInt(
        request.getParameter("id"));

        String nombre =
        request.getParameter("nombre");

        String descripcion =
        request.getParameter("descripcion");

        String fechaEntrega =
        request.getParameter("fechaEntrega");

        int idProyecto =
        Integer.parseInt(
        request.getParameter("idProyecto"));

        control.editar(
        id, nombre, descripcion,
        fechaEntrega, idProyecto);

        response.getWriter()
        .write("{\"mensaje\":\"editado\"}");
    }

    // ELIMINAR
    @Override
    protected void doDelete(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id =
        Integer.parseInt(
        request.getParameter("id"));

        control.eliminar(id);

        response.getWriter()
        .write("{\"mensaje\":\"eliminado\"}");
    }
}