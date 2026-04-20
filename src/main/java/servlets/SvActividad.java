package servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import logica.ActividadService;
import persistencia.Actividades;

@WebServlet(name = "SvActividad", urlPatterns = {"/SvActividad"})
public class SvActividad extends HttpServlet {

    ActividadService control =
            new ActividadService();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        String nombre = request.getParameter("nombre");
        String descripcion =
                request.getParameter("descripcion");
        String fechaEntrega =
                request.getParameter("fechaEntrega");

        int idProyecto =
                Integer.parseInt(
                request.getParameter("idProyecto"));

        if (id != null && !id.equals("")) {

            control.editar(
                    Integer.parseInt(id),
                    nombre,
                    descripcion,
                    fechaEntrega,
                    idProyecto);

        } else {

            control.crear(
                    nombre,
                    descripcion,
                    fechaEntrega,
                    idProyecto);
        }

        response.sendRedirect("SvActividad");
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        String id = request.getParameter("id");

        if ("eliminar".equals(accion)) {

            control.eliminar(Integer.parseInt(id));
            response.sendRedirect("SvActividad");
            return;
        }

        if ("editar".equals(accion)) {

            request.setAttribute(
                    "actividad",
                    control.buscar(Integer.parseInt(id)));

            request.getRequestDispatcher(
                    "editarActividad.jsp")
                    .forward(request, response);

            return;
        }

        List<Actividades> lista = control.listar();

        request.setAttribute(
                "listaActividades", lista);

        request.getRequestDispatcher(
                "verActividades.jsp")
                .forward(request, response);
    }
}