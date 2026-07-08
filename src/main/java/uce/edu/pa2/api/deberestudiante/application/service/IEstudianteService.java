package uce.edu.pa2.api.deberestudiante.application.service;

import java.util.List;

import uce.edu.pa2.api.deberestudiante.domain.model.Estudiante;

public interface IEstudianteService {

    void guardar(Estudiante estudiante);

    void actualizar(Estudiante estudiante);

    void eliminar(Integer id);

    List<Estudiante> listar();

}