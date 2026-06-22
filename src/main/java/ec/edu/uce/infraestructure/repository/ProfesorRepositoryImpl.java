package ec.edu.uce.infraestructure.repository;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository{

    @Inject
    EntityManager em;

    @Override
    public void crear(Profesor profesor) {
       em.persist(profesor);
    }

    @Override
    public Profesor seleccionarPorId(Integer id) {
        return  em.find(Profesor.class, id);
    }

}
