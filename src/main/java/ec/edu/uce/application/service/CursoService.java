package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Curso;
import ec.edu.uce.domain.repository.CursoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped

public class CursoService {

    @Inject
    private CursoRepository cursoRepository;

    public void guardar(Curso curso){
        cursoRepository.crear(curso);
    }

    public Curso buscarPorId(Integer id){
        return cursoRepository.seleccionarPorId(id);
    }
    

}
