package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Facultad;
import ec.edu.uce.domain.repository.FacultadRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FacultadService {

    @Inject
    private FacultadRepository facultadRepository;

    public void guardar(Facultad facultad) {
        this.facultadRepository.crear(facultad);
    }

    public Facultad buscarPorId(Integer id) {
        return this.facultadRepository.seleccionarPorId(id);
    }

}
