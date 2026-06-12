package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Pasaporte;
import ec.edu.uce.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PasaporteService {

    @Inject
    PasaporteRepository pasaporteRepository;

    public void guardar(Pasaporte pasaporte) {
        pasaporteRepository.crear(pasaporte);
    }

    public Pasaporte buscarPorId(Integer id) {
        return pasaporteRepository.seleccionarPorId(id);
    }
}