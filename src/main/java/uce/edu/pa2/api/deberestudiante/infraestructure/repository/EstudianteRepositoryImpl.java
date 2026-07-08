package uce.edu.pa2.api.deberestudiante.infraestructure.repository;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import uce.edu.pa2.api.deberestudiante.domain.model.Estudiante;
import uce.edu.pa2.api.deberestudiante.domain.repository.IEstudianteRepository;

@ApplicationScoped
public class EstudianteRepositoryImpl implements IEstudianteRepository {

    @Inject
    EntityManager entityManager;

    @Override
    @Transactional
    public void insertar(Estudiante estudiante) {
        entityManager.persist(estudiante);
    }

    @Override
    @Transactional
    public void actualizar(Estudiante estudiante) {
        entityManager.merge(estudiante);
    }

    @Override
    @Transactional
    public void eliminar(Integer id) {

        Estudiante estudiante =
                entityManager.find(Estudiante.class, id);

        if (estudiante != null) {
            entityManager.remove(estudiante);
        }

    }

    @Override
    public List<Estudiante> listar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listar'");
    }
}