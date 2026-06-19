package ec.edu.uce.domain.repository;


import ec.edu.uce.domain.model.Facultad;

public interface FacultadRepository {

    public void crear(Facultad facultad);

     Facultad seleccionarPorId(Integer id);

}
