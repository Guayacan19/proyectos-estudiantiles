package logica;

import java.text.SimpleDateFormat;
import java.util.List;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import persistencia.*;

public class EntregableService {

    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("proyectoPU");

    EntregablesJpaController entregableJpa =
            new EntregablesJpaController(emf);

    ActividadesJpaController actividadJpa =
            new ActividadesJpaController(emf);

    EstudiantesJpaController estudianteJpa =
            new EstudiantesJpaController(emf);

    public void crear(String estado, String fechaSubida,
            int idActividad, int idEstudiante) {

        try {

            Entregables ent = new Entregables();

            ent.setEstado(estado);

            SimpleDateFormat formato =
                    new SimpleDateFormat("yyyy-MM-dd");

            ent.setFechaSubida(
                    formato.parse(fechaSubida));

            Actividades act =
                    actividadJpa.findActividades(idActividad);

            Estudiantes est =
                    estudianteJpa.findEstudiantes(idEstudiante);

            ent.setIdActividad(act);
            ent.setIdEstudiante(est);

            entregableJpa.create(ent);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Entregables> listar() {
        return entregableJpa.findEntregablesEntities();
    }

    public Entregables buscar(int id) {
        return entregableJpa.findEntregables(id);
    }

    public void eliminar(int id) {
        try {
            entregableJpa.destroy(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editar(int id, String estado,
            String fechaSubida,
            int idActividad,
            int idEstudiante) {

        try {

            Entregables ent =
                    entregableJpa.findEntregables(id);

            ent.setEstado(estado);

            SimpleDateFormat formato =
                    new SimpleDateFormat("yyyy-MM-dd");

            ent.setFechaSubida(
                    formato.parse(fechaSubida));

            ent.setIdActividad(
                    actividadJpa.findActividades(idActividad));

            ent.setIdEstudiante(
                    estudianteJpa.findEstudiantes(idEstudiante));

            entregableJpa.edit(ent);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}