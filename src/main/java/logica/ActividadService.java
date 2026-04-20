package logica;

import java.text.SimpleDateFormat;
import java.util.List;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import persistencia.Actividades;
import persistencia.ActividadesJpaController;
import persistencia.Proyectos;
import persistencia.ProyectosJpaController;

public class ActividadService {

    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("proyectoPU");

    ActividadesJpaController actividadJpa =
            new ActividadesJpaController(emf);

    ProyectosJpaController proyectoJpa =
            new ProyectosJpaController(emf);

    public void crear(String nombre, String descripcion,
            String fechaEntrega, int idProyecto) {

        try {

            Actividades act = new Actividades();

            act.setNombre(nombre);
            act.setDescripcion(descripcion);

            SimpleDateFormat formato =
                    new SimpleDateFormat("yyyy-MM-dd");

            act.setFechaEntrega(formato.parse(fechaEntrega));

            Proyectos pro =
                    proyectoJpa.findProyectos(idProyecto);

            act.setIdProyecto(pro);

            actividadJpa.create(act);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Actividades> listar() {
        return actividadJpa.findActividadesEntities();
    }

    public Actividades buscar(int id) {
        return actividadJpa.findActividades(id);
    }

    public void eliminar(int id) {
        try {
            actividadJpa.destroy(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editar(int id, String nombre,
            String descripcion, String fechaEntrega,
            int idProyecto) {

        try {

            Actividades act =
                    actividadJpa.findActividades(id);

            act.setNombre(nombre);
            act.setDescripcion(descripcion);

            SimpleDateFormat formato =
                    new SimpleDateFormat("yyyy-MM-dd");

            act.setFechaEntrega(
                    formato.parse(fechaEntrega));

            Proyectos pro =
                    proyectoJpa.findProyectos(idProyecto);

            act.setIdProyecto(pro);

            actividadJpa.edit(act);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}