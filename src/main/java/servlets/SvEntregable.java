package servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import logica.EntregableService;
import persistencia.Entregables;

@WebServlet(name = "SvEntregable", urlPatterns = {"/SvEntregable"})
public class SvEntregable extends HttpServlet {

    EntregableService control =
            new EntregableService();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        String estado = request.getParameter("estado");
        String fechaSubida =
                request.getParameter("fechaSubida");

        int idActividad =
                Integer.parseInt(
                request.getParameter("idActividad"));

        int idEstudiante =
                Integer.parseInt(
                request.getParameter("idEstudiante"));

        if (id != null && !id.equals("")) {

            control.editar(
                    Integer.parseInt(id),
                    estado,
                    fechaSubida,
                    idActividad,
                    idEstudiante);

        } else {

            control.crear(
                    estado,
                    fechaSubida,
                    idActividad,
                    idEstudiante);
        }

        response.sendRedirect("SvEntregable");
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        String id = request.getParameter("id");

        if ("eliminar".equals(accion)) {

            control.eliminar(Integer.parseInt(id));
            response.sendRedirect("SvEntregable");
            return;
        }

        if ("editar".equals(accion)) {

            request.setAttribute(
                    "entregable",
                    control.buscar(Integer.parseInt(id)));

            request.getRequestDispatcher(
                    "editarEntregable.jsp")
                    .forward(request, response);

            return;
        }

        List<Entregables> lista = control.listar();

        request.setAttribute(
                "listaEntregables", lista);

        request.getRequestDispatcher(
                "verEntregables.jsp")
                .forward(request, response);
    }
}

