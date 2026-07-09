package uce.edu.pa2.api.deberestudiante.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "estudiante")
public class Estudiante {

@Override
public String toString() {
    return "Id: " + id +
           ", Nombre: " + nombre +
           ", Apellido: " + apellido;
}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

}