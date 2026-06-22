package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Curso;

public interface CursoRepository {

    public void crear(Curso curso);
    Curso seleccionarPorId(Integer id);

}
