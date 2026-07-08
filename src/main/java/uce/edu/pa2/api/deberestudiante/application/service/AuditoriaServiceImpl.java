package uce.edu.pa2.api.deberestudiante.application.service;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import uce.edu.pa2.api.deberestudiante.domain.model.Auditoria;



@ApplicationScoped
public class AuditoriaServiceImpl implements IAuditoriaService {



    @Inject
    EntityManager em;



    @Override
    @Transactional
    public void guardarAuditoria(Auditoria auditoria) {

        em.persist(auditoria);

    }


}