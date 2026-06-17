package ec.edu.uce.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pasaporte")
public class Pasaporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "numero")
    private String numero;

    @Column(name = "pais_emision")
    private String paisEmision;

    

    @OneToOne
    @JoinColumn(name = "ciudadano_id")
    private Ciudadano ciudadano;

    // GET Y SET
    public Integer getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getPaisEmision() {
        return paisEmision;
    }

    public void setPaisEmision(String paisEmision) {
        this.paisEmision = paisEmision;
    }

    public Ciudadano getCiudadano() {
        return ciudadano;
    }

    public void setCiudadano(Ciudadano ciudadano) {
        this.ciudadano = ciudadano;
    }

    @Override
    public String toString() {
        return "Pasaporte [id=" + id + ", numero=" + numero + ", paisEmision=" + paisEmision + "]";
    }
}