package logica;

import java.util.List;
import persistencia.Estudiantes;

public class Prueba {

    public static void main(String[] args) {

        System.out.println("INICIANDO...");

        Controladora control = new Controladora();

        System.out.println("CREANDO ESTUDIANTE...");

        control.crearEstudiante("Liliana", "lili@gmail.com", "Ingeniería");

        System.out.println("CONSULTANDO...");

        List<Estudiantes> lista = control.traerEstudiantes();

        System.out.println("TAMAÑO LISTA: " + lista.size());

        for (Estudiantes e : lista) {
            System.out.println(e.getNombre());
        }

        System.out.println("FIN");
    }
}