package logica;

import java.util.List;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import persistencia.Estudiantes;
import persistencia.EstudiantesJpaController;

public class Controladora {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyectoPU");
    EstudiantesJpaController estudianteJpa = new EstudiantesJpaController(emf);

    // CREAR
    public void crearEstudiante(String nombre, String correo, String programa) {

        Estudiantes est = new Estudiantes();

        est.setNombre(nombre);
        est.setCorreo(correo);
        est.setProgramaAcademico(programa);

        estudianteJpa.create(est);
    }

    // LISTAR
    public List<Estudiantes> traerEstudiantes() {
        return estudianteJpa.findEstudiantesEntities();
    }

    // ELIMINAR
    public void eliminarEstudiante(int id) {
        try {
            estudianteJpa.destroy(id);
        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }

    // BUSCAR
    public Estudiantes buscarEstudiante(int id) {
        return estudianteJpa.findEstudiantes(id);
    }
    
    public Estudiantes traerEstudiante(int id) {
    return estudianteJpa.findEstudiantes(id);
}
    
    //ELIMINAR
    
    public void editarEstudiante(int id, String nombre, String correo, String programa) {

    Estudiantes est = estudianteJpa.findEstudiantes(id);

    est.setNombre(nombre);
    est.setCorreo(correo);
    est.setProgramaAcademico(programa);

    try {
        estudianteJpa.edit(est);
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    
    

}




