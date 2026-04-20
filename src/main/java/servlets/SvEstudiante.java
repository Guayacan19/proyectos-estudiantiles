package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import logica.Controladora;
import java.util.List;
import logica.EstudianteService;
import persistencia.Estudiantes;

@WebServlet(name = "SvEstudiante", urlPatterns = {"/SvEstudiante"})
public class SvEstudiante extends HttpServlet {

    EstudianteService control = new EstudianteService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String programa = request.getParameter("programa");

        if (id != null && !id.isEmpty()) {

            int idEst = Integer.parseInt(id);
            control.editarEstudiante(idEst, nombre, correo, programa);

        } else {

            control.crearEstudiante(nombre, correo, programa);
        }

        response.sendRedirect("SvEstudiante");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idEliminar = request.getParameter("idEliminar");

        if (idEliminar != null) {
            int id = Integer.parseInt(idEliminar);
            control.eliminarEstudiante(id);

            response.sendRedirect("SvEstudiante");
            return;
        }
        String idEditar = request.getParameter("idEditar");

        if (idEditar != null) {
            int id = Integer.parseInt(idEditar);

            Estudiantes est = control.traerEstudiante(id);

            request.setAttribute("est", est);

            request.getRequestDispatcher("editarEstudiante.jsp").forward(request, response);
            return;
        }

        List<Estudiantes> lista = control.traerEstudiantes();
        request.setAttribute("lista", lista);

        request.getRequestDispatcher("verEstudiantes.jsp").forward(request, response);
    }
}
