package ec.edu.uce.infraestructure.repository;

import ec.edu.uce.domain.model.Facultad;
import ec.edu.uce.domain.repository.FacultadRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacultadRepositoryImpl implements FacultadRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Facultad facultad) {
        this.em.persist(facultad);
    }

    @Override
    public Facultad seleccionarPorId(Integer id) {
        return this.em.find(Facultad.class, id);
    }
}