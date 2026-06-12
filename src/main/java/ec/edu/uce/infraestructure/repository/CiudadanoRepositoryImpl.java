package ec.edu.uce.infraestructure.repository;
 
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.repository.CiudadanoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
 
@ApplicationScoped
@Transactional
public class CiudadanoRepositoryImpl implements CiudadanoRepository {
 
    @Inject
    private EntityManager em;
 
    public void crear(Ciudadano ciudadano) {
        this.em.persist(ciudadano);
 
    }

    @Override
    public Ciudadano seleccionarPorId(Integer id) {
    return this.em.find(Ciudadano.class, id);
    }

    @Override
    public void actualizar(Ciudadano ciudadano) {
    this.em.merge(ciudadano);
    }
 
}