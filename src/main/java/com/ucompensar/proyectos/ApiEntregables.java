package com.ucompensar.proyectos;

import com.google.gson.Gson;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import logica.EntregableService;
import persistencia.Entregables;

@WebServlet(name = "ApiEntregables",
urlPatterns = {"/ApiEntregables"})
public class ApiEntregables extends HttpServlet {

    EntregableService control =
            new EntregableService();

    Gson gson = new Gson();

    // LISTAR
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType(
        "application/json;charset=UTF-8");

        List<Entregables> lista =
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

        String estado =
        request.getParameter("estado");

        String fechaSubida =
        request.getParameter("fechaSubida");

        int idActividad =
        Integer.parseInt(
        request.getParameter("idActividad"));

        int idEstudiante =
        Integer.parseInt(
        request.getParameter("idEstudiante"));

        control.crear(
        estado, fechaSubida,
        idActividad, idEstudiante);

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

        String estado =
        request.getParameter("estado");

        String fechaSubida =
        request.getParameter("fechaSubida");

        int idActividad =
        Integer.parseInt(
        request.getParameter("idActividad"));

        int idEstudiante =
        Integer.parseInt(
        request.getParameter("idEstudiante"));

        control.editar(
        id, estado, fechaSubida,
        idActividad, idEstudiante);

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