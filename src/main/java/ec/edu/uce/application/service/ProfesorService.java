package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {

    @Inject
    private ProfesorRepository profesorRepository;

    public void guardar(Profesor profesor) {
        profesorRepository.crear(profesor);
    }

    public void listarTodos() {

        for (Profesor p : profesorRepository.seleccionarTodos()) {

            System.out.println(
                    p.getId() + " "
                    + p.getNombre() + " "
                    + p.getApellido());
        }
    }
}