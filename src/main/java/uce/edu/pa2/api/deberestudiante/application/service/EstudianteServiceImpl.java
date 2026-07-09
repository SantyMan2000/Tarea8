package uce.edu.pa2.api.deberestudiante.application.service;


import java.util.List;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;


import uce.edu.pa2.api.deberestudiante.domain.model.Estudiante;
import uce.edu.pa2.api.deberestudiante.domain.repository.IEstudianteRepository;
import uce.edu.pa2.api.deberestudiante.interceptor.Archivo;
import uce.edu.pa2.api.deberestudiante.interceptor.AuditoriaIntercept;



@ApplicationScoped
public class EstudianteServiceImpl implements IEstudianteService {



    @Inject
    private IEstudianteRepository estudianteRepository;



    @Override
    @Transactional
    @Archivo
    public void guardar(Estudiante estudiante) {

        estudianteRepository.insertar(estudiante);

    }




    @Override
    @Transactional
    
    public void actualizar(Estudiante estudiante) {

        estudianteRepository.actualizar(estudiante);

    }




    @Override
    @Transactional
    
    public void eliminar(Integer id) {

        estudianteRepository.eliminar(id);

    }




    @Override
    public List<Estudiante> listar() {

        return estudianteRepository.listar();

    }


}