package servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import logica.ProyectoService;
import persistencia.Proyectos;

@WebServlet(name = "SvProyecto", urlPatterns = {"/SvProyecto"})
public class SvProyecto extends HttpServlet {

    ProyectoService control = new ProyectoService();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        String fechaInicio = request.getParameter("fechaInicio");
        String fechaFin = request.getParameter("fechaFin");
        int idDocente =
                Integer.parseInt(request.getParameter("idDocente"));

        if (id != null && !id.equals("")) {

            control.editar(Integer.parseInt(id), nombre,
                    descripcion, fechaInicio,
                    fechaFin, idDocente);

        } else {

            control.crear(nombre, descripcion,
                    fechaInicio, fechaFin, idDocente);
        }

        response.sendRedirect("SvProyecto");
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        String id = request.getParameter("id");

        if ("eliminar".equals(accion)) {

            control.eliminar(Integer.parseInt(id));
            response.sendRedirect("SvProyecto");
            return;
        }

        if ("editar".equals(accion)) {

            request.setAttribute("proyecto",
                    control.buscar(Integer.parseInt(id)));

            request.getRequestDispatcher("editarProyecto.jsp")
                    .forward(request, response);
            return;
        }

        List<Proyectos> lista = control.listar();

        request.setAttribute("listaProyectos", lista);

        request.getRequestDispatcher("verProyectos.jsp")
                .forward(request, response);
    }
}
