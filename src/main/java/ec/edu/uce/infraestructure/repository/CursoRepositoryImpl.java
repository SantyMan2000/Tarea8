package ec.edu.uce.infraestructure.repository;

import org.w3c.dom.Entity;

import ec.edu.uce.domain.model.Curso;
import ec.edu.uce.domain.repository.CursoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class CursoRepositoryImpl implements CursoRepository{

    @Inject
    EntityManager em;

    @Override
    public void crear(Curso curso) {
       em.persist(curso);
    }

    @Override
    public Curso seleccionarPorId(Integer id) {
       return em.find(Curso.class,id);
    }

}
