package uce.edu.pa2.api.deberestudiante.infraestructure.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import uce.edu.pa2.api.deberestudiante.domain.model.Auditoria;
import uce.edu.pa2.api.deberestudiante.domain.repository.IAuditoriaRepository;

@ApplicationScoped
public class AuditoriaRepositoryImpl implements IAuditoriaRepository {

    @Inject
    EntityManager entityManager;

    @Override
    @Transactional
    public void insertar(Auditoria auditoria) {
        entityManager.persist(auditoria);
    }

}