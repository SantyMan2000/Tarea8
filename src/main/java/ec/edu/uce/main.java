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

            estudianteService.listarTodosCriteria();

             estudianteService.consultarPorNombreCriteria("santiago");

                estudianteService.consultarDinamicoCriteria("santiago", null);
                estudianteService.consultarDinamicoCriteria(null, "Saltos");
                estudianteService.consultarDinamicoCriteria("santiago", "Saltos");
                estudianteService.consultarDinamicoCriteria(null, null);

                /////////////
                System.out.println("INICIANDO PRUEBA PROFESOR");
                Profesor profesor = new Profesor();

                profesor.setNombre("Juan");
                profesor.setApellido("Perez");
                profesor.setEspecialidad("Programacion");

                profesorService.guardar(profesor);
                profesorService.listarTodos();

            
            return 0;
        }
    }
}

 