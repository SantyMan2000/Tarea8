package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {

@Inject
private ProfesorRepository profesorRepository;

public void guardar(Profesor profesor) {
this.profesorRepository.crear(profesor);
 }

 public Profesor buscarPorId(Integer id) {
 Profesor p = this.profesorRepository.seleccionarPorId(id);
 if (p != null) {
 System.out.println("Profesor Encontrado: " + p.getNombre() + " " + p.getApellido());
 } else {
System.out.println("No se encontro ningun profesor con el ID " + id);
}
 return p;
}

 public void actualizar(Integer id, String nuevaEspecialidad) {
Profesor p = this.profesorRepository.seleccionarPorId(id);
if (p != null) {
 p.setEspecialidad(nuevaEspecialidad);
 this.profesorRepository.actualizar(p);
}
}
public void eliminar(Integer id) {
this.profesorRepository.eliminar(id);
}

public void listarTodos() {
for (Profesor p : this.profesorRepository.seleccionarTodos()) {
 System.out.println(p.getId() + ": " + p.getNombre() + " " + p.getApellido());
}
}

    // Métodos que consumen las NamedQueries
    public void consultarPorEspecialidad(String especialidad) {
        for (Profesor p : this.profesorRepository.seleccionarPorEspecialidad(especialidad)) {
            System.out.println("Profesor (NamedQuery): " + p.getNombre() + " " + p.getApellido() + " - " + p.getEspecialidad());
        }
    }

    public void contarProfesores() {
        Long total = this.profesorRepository.seleccionarContar();
        System.out.println("Total de profesores: " + total);
    }
}