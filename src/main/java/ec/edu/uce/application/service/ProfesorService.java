package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped

public class ProfesorService {

    @Inject
    ProfesorRepository profesorRepository;

    public void guardar(Profesor profesor){
        profesorRepository.crear(profesor);
    }

    public Profesor buscaPorId(Integer id){
        return profesorRepository.seleccionarPorId(id);
    }

}
