package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.FacultadService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Curso;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Facultad;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import ec.edu.uce.domain.model.Pasaporte;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.application.service.PasaporteService;
import ec.edu.uce.application.service.ProfesorService;

@QuarkusMain
public class main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private EstudianteService estudianteService;

        @Inject
        private CiudadanoService ciudadanoService;

        @Inject
        private PasaporteService pasaporteService;

        @Inject
        private FacultadService facultadService;

        @Inject
        private ProfesorService profesorService;

        @Override
        public int run(String... args) {

            /*
             * System.out.println("--- Iniciando Pruebas de Estudiantes ---");
             * // Listar Estudiante
             * estudianteService.listarTodos();
             * // Buscar por nombre
             * estudianteService.consultarPorNombre("santiago");
             * // Buscar por cedula
             * // estudianteService.consultarPorCedula("1234567890");
             * 
             * estudianteService.consultarPorGenero("M");
             * estudianteService.consultarPorGeneroTyped("F");
             * 
             * estudianteService.consultarPorRangoFecha(LocalDate.of(2010, 1, 1),
             * LocalDate.of(2020, 12, 31));
             * 
             * estudianteService.contarEstudiantes();
             * 
             * estudianteService.listarTodosNative();
             * 
             * estudianteService.listarTodosCriteria();
             * 
             * estudianteService.consultarPorNombreCriteria("santiago");
             * 
             * estudianteService.consultarDinamicoCriteria("santiago", null);
             * estudianteService.consultarDinamicoCriteria(null, "Saltos");
             * estudianteService.consultarDinamicoCriteria("santiago", "Saltos");
             * estudianteService.consultarDinamicoCriteria(null, null);
             * 
             * System.out.println("--- Pruebas de Ciudadanos ---");
             * 
             * Ciudadano c1 = new Ciudadano();
             * c1.setNombre("Santiago");
             * c1.setFechaNacimiento(LocalDateTime.of(2000, 5, 10, 0, 0));
             * 
             * ciudadanoService.guardar(c1);
             * 
             * System.out.println(c1);
             * 
             * System.out.println("\n--- PRUEBA ONE TO ONE (PASAPORTE) ---");
             * 
             * // Crear ciudadano
             * Ciudadano c = new Ciudadano();
             * c.setNombre("Carlos Ramirez");
             * c.setFechaNacimiento(LocalDateTime.of(1998, 3, 10, 0, 0));
             * 
             * //ciudadanoService.guardar(c);
             * 
             * // Crear pasaporte
             * Pasaporte p = new Pasaporte();
             * p.setNumero("ECU-998877");
             * p.setPaisEmision("Ecuador");
             * 
             * // RELACIÓN
             * p.setCiudadano(c);
             * 
             * // guardar pasaporte
             * pasaporteService.guardar(p);
             * 
             * System.out.println("Pasaporte guardado:");
             * System.out.println(p);
             * System.out.println("Ciudadano asociado:");
             * System.out.println(c);
             */

            /*
             * System.out.println("ONETOMANY");
             * 
             * Facultad facultad = new Facultad();
             * facultad.setNombre("Ingenieria en Sistemas");
             * 
             * facultadService.guardar(facultad);
             * 
             * Estudiante estudiante = new Estudiante();
             * estudiante.setNombre("Santiago");
             * estudiante.setApellido("Saltos");
             * estudiante.setGenero("M");
             * estudiante.setFechaNacimiento(LocalDate.of(2000, 5, 10));
             * 
             * estudiante.setFacultad(facultad);
             * 
             * estudianteService.guardar(estudiante);
             * 
             * System.out.println("Facultad guardada:");
             * System.out.println(facultad);
             * 
             * System.out.println("Estudiante guardado:");
             * System.out.println(estudiante.getNombre()+ " - "+
             * estudiante.getFacultad().getNombre());
             */
            System.out.println("MANY TO MANY");

            Curso c1 = new Curso();
            c1.setNombre("Programacion Avanzada");

            Curso c2 = new Curso();
            c2.setNombre("Base de Datos");

            // Crear profesor
            Profesor p1 = new Profesor();
            p1.setNombre("Juan Perez");

            // Asociar cursos al profesor
            p1.setCursos(List.of(c1, c2));

            // Guardar profesor
            profesorService.guardar(p1);

            System.out.println("Profesor guardado:");
            System.out.println(p1.getNombre());

            for (Curso c : p1.getCursos()) {
                System.out.println("Curso: " + c.getNombre());
            }

            return 0;
        }
    }
}
