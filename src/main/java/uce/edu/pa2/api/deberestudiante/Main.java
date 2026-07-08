package uce.edu.pa2.api.deberestudiante;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.pa2.api.deberestudiante.application.service.IEstudianteService;
import uce.edu.pa2.api.deberestudiante.domain.model.Estudiante;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    IEstudianteService estudianteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("=== INICIO ===");

        Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Santiago");
        estudiante.setApellido("Saltos");

        estudianteService.guardar(estudiante);

        estudiante.setId(1);
        estudiante.setNombre("Santiago Actualizado");

        estudianteService.actualizar(estudiante);

        estudianteService.eliminar(1);

        System.out.println("=== FIN ===");

        Quarkus.asyncExit();
        return 0;
    }
}