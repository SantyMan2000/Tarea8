package ec.edu.uce;
 
import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
 
@QuarkusMain
public class main {
 
    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }
 
    public static class App implements QuarkusApplication {
 
        @Inject
        private EstudianteService estudianteService;

        @Inject
        private ProfesorService profesorService;
 
        @Override
        public int run(String... args) {
 
            System.out.println("--- Iniciando Pruebas de Estudiantes ---");
            // Listar Estudiante
            estudianteService.listarTodos();
            // Buscar por nombre
            estudianteService.consultarPorNombre("santiago");
            // Buscar por cedula
           // estudianteService.consultarPorCedula("1234567890");

            estudianteService.consultarPorGenero("M");
            estudianteService.consultarPorGeneroTyped("F");

            estudianteService.consultarPorRangoFecha(LocalDate.of(2010, 1, 1), LocalDate.of(2020, 12, 31));

            estudianteService.contarEstudiantes();

            estudianteService.listarTodosNative();


            System.out.println("\n--- Iniciando Pruebas de Profesores ---");
            
            // 1. Guardamos un profesor de prueba para que las consultas tengan resultados
            Profesor p1 = new Profesor();
            p1.setNombre("Carlos");
            p1.setApellido("Mena");
            p1.setEspecialidad("Matematicas");
            profesorService.guardar(p1);

            // 2. Pruebas de Named Queries
            System.out.println("\n>> Pruebas Named Queries:");
            profesorService.consultarPorEspecialidad("Matematicas");
            profesorService.contarProfesores();

            // 3. Pruebas de NATIVE QUERIES
            System.out.println("\n>> Pruebas Native Queries:");
            profesorService.listarTodosNative();
            profesorService.consultarPorNombreNative("Carlos");
            profesorService.consultarPorApellidoNative("Mena");
            profesorService.consultarPorEspecialidadNative("Matematicas");
            
            return 0;
        }
    }
}

 