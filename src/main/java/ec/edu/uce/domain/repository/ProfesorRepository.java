package ec.edu.uce.domain.repository;

import java.util.List;
import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {

    public void crear(Profesor profesor);
    public Profesor seleccionarPorId(Integer id);
    public void actualizar(Profesor profesor);
    public void eliminar(Integer id);
    public List<Profesor> seleccionarTodos();
    
    public List<Profesor> seleccionarPorEspecialidad(String especialidad);
    public Long seleccionarContar();

    // Native Queries
    public List<Profesor> seleccionarTodosNative();
    public List<Profesor> seleccionarPorNombreNative(String nombre);
    public List<Profesor> seleccionarPorApellidoNative(String apellido);
    public List<Profesor> seleccionarPorEspecialidadNative(String especialidad);

}