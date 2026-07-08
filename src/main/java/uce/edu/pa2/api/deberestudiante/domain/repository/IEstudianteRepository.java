package uce.edu.pa2.api.deberestudiante.domain.repository;

import java.util.List;

import uce.edu.pa2.api.deberestudiante.domain.model.Estudiante;

public interface IEstudianteRepository {

    void insertar(Estudiante estudiante);

    void actualizar(Estudiante estudiante);

    void eliminar(Integer id);

     List<Estudiante> listar();

}