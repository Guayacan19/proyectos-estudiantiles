package servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import logica.DocenteService;
import persistencia.Docentes;

@WebServlet(name = "SvDocente", urlPatterns = {"/SvDocente"})
public class SvDocente extends HttpServlet {

    DocenteService control = new DocenteService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String area = request.getParameter("area");

        if (id != null && !id.equals("")) {

            int idDoc = Integer.parseInt(id);
            control.editarDocente(idDoc, nombre, correo, area);

        } else {

            control.crearDocente(nombre, correo, area);
        }

        response.sendRedirect("SvDocente");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        String id = request.getParameter("id");

        if ("eliminar".equals(accion)) {

            control.eliminarDocente(Integer.parseInt(id));
            response.sendRedirect("SvDocente");
            return;
        }

        if ("editar".equals(accion)) {

            Docentes doc = control.buscar(Integer.parseInt(id));

            request.setAttribute("docente", doc);
            request.getRequestDispatcher("editarDocente.jsp")
                   .forward(request, response);
            return;
        }

        List<Docentes> lista = control.listar();

        request.setAttribute("listaDocentes", lista);
        request.getRequestDispatcher("verDocentes.jsp")
               .forward(request, response);
    }
}