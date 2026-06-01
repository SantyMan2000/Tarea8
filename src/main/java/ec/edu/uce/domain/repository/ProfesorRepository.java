package ec.edu.uce.domain.repository;

import java.util.List;
import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {

public void crear(Profesor profesor);
public Profesor seleccionarPorId(Integer id);
public void actualizar(Profesor profesor);
public void eliminar(Integer id);
 public List<Profesor> seleccionarTodos();
    
    // Nuevos métodos usando NamedQuery
    public List<Profesor> seleccionarPorEspecialidad(String especialidad);
    public Long seleccionarContar();
 
}
