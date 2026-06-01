package ec.edu.uce.infraestructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Profesor profesor) {
        this.em.persist(profesor);
    }

    @Override
    public Profesor seleccionarPorId(Integer id) {
        return this.em.find(Profesor.class, id);
    }

    @Override
    public void actualizar(Profesor profesor) {
        this.em.merge(profesor);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.seleccionarPorId(id));
    }

    @Override
    public List<Profesor> seleccionarTodos() {
        TypedQuery<Profesor> miQuery = this.em.createQuery("SELECT p FROM Profesor p", Profesor.class);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorEspecialidad(String especialidad) {
        TypedQuery<Profesor> myQuery = this.em.createNamedQuery("Profesor.buscarPorEspecialidad", Profesor.class);
        myQuery.setParameter("especialidad", especialidad);
        return myQuery.getResultList();
    }

    @Override
    public Long seleccionarContar() {
        TypedQuery<Long> myQuery = this.em.createNamedQuery("Profesor.contar", Long.class);
        return myQuery.getSingleResult();
    }

    // --- NATIVE QUERIES ---

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarTodosNative() {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor", Profesor.class);
        return myQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarPorNombreNative(String nombre) {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_nombre = :nombre", Profesor.class);
        myQuery.setParameter("nombre", nombre);
        return myQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarPorApellidoNative(String apellido) {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_apellido = :apellido", Profesor.class);
        myQuery.setParameter("apellido", apellido);
        return myQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarPorEspecialidadNative(String especialidad) {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_especialidad = :especialidad", Profesor.class);
        myQuery.setParameter("especialidad", especialidad);
        return myQuery.getResultList();
    }
}
