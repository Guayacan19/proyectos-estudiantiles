package logica;

import java.util.List;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import persistencia.Docentes;
import persistencia.DocentesJpaController;

public class DocenteService {
    
    

    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("proyectoPU");

    DocentesJpaController docenteJpa =
            new DocentesJpaController(emf);

    public void crearDocente (String nombre, String correo, String area) {

        Docentes doc = new Docentes();

        doc.setNombre(nombre);
        doc.setCorreo(correo);
        doc.setArea(area);

        docenteJpa.create(doc);
    }

    public List<Docentes> listar() {
        return docenteJpa.findDocentesEntities();
    }

    public Docentes buscar(int id) {
        return docenteJpa.findDocentes(id);
    }

    public void eliminarDocente(int id) {
        try {
            docenteJpa.destroy(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editarDocente(int id, String nombre, String correo, String area) {

        try {
            Docentes doc = docenteJpa.findDocentes(id);

            doc.setNombre(nombre);
            doc.setCorreo(correo);
            doc.setArea(area);

            docenteJpa.edit(doc);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}