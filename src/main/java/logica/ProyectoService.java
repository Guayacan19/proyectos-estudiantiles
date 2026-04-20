package logica;

import java.text.SimpleDateFormat;
import java.util.List;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import persistencia.Docentes;
import persistencia.DocentesJpaController;
import persistencia.Proyectos;
import persistencia.ProyectosJpaController;

public class ProyectoService {

    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("proyectoPU");

    ProyectosJpaController proyectoJpa =
            new ProyectosJpaController(emf);

    DocentesJpaController docenteJpa =
            new DocentesJpaController(emf);

    public void crear(String nombre, String descripcion,
            String fechaInicio, String fechaFin, int idDocente) {

        try {

            Proyectos pro = new Proyectos();

            pro.setNombre(nombre);
            pro.setDescripcion(descripcion);

            SimpleDateFormat formato =
                    new SimpleDateFormat("yyyy-MM-dd");

            pro.setFechaInicio(formato.parse(fechaInicio));
            pro.setFechaFin(formato.parse(fechaFin));

            Docentes doc = docenteJpa.findDocentes(idDocente);

            pro.setIdDocente(doc);

            proyectoJpa.create(pro);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Proyectos> listar() {
        return proyectoJpa.findProyectosEntities();
    }

    public Proyectos buscar(int id) {
        return proyectoJpa.findProyectos(id);
    }

    public void eliminar(int id) {
        try {
            proyectoJpa.destroy(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editar(int id, String nombre, String descripcion,
            String fechaInicio, String fechaFin, int idDocente) {

        try {

            Proyectos pro = proyectoJpa.findProyectos(id);

            pro.setNombre(nombre);
            pro.setDescripcion(descripcion);

            SimpleDateFormat formato =
                    new SimpleDateFormat("yyyy-MM-dd");

            pro.setFechaInicio(formato.parse(fechaInicio));
            pro.setFechaFin(formato.parse(fechaFin));

            Docentes doc = docenteJpa.findDocentes(idDocente);

            pro.setIdDocente(doc);

            proyectoJpa.edit(pro);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}