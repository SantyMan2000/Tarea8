package uce.edu.pa2.api.deberestudiante.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.pa2.api.deberestudiante.domain.model.Auditoria;
import uce.edu.pa2.api.deberestudiante.domain.repository.IAuditoriaRepository;

@ApplicationScoped
public class AuditoriaServiceImpl implements IAuditoriaService {

    @Inject
    private IAuditoriaRepository auditoriaRepository;

    @Override
    public void guardarAuditoria(Auditoria auditoria) {
        auditoriaRepository.insertar(auditoria);
    }

}