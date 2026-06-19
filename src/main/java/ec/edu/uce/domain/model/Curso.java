package ec.edu.uce.domain.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "curso")
public class Curso {

    @Id
    @SequenceGenerator(
        name = "seq_curso_generador",
        sequenceName = "seq_curso",
        allocationSize = 1)
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "seq_curso_generador")
    @Column(name = "curso_id")
    private Integer id;

    @Column(name = "curso_nombre")
    private String nombre;

    @ManyToMany(mappedBy = "cursos")
    private List<Profesor> profesores;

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

    public List<Profesor> getProfesores() {
        return profesores;
    }

    public void setProfesores(List<Profesor> profesores) {
        this.profesores = profesores;
    }
}