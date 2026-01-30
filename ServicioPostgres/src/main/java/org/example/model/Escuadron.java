package org.example.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "escuadrones")
public class Escuadron {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_equipo")
    private String nombreEquipo;
    private float presupuesto_mensual;
    private String base_secreta;

    @OneToMany(mappedBy = "escuadron", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<Heroe> heroes;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getnombreEquipo() {
        return nombreEquipo;
    }

    public void setnombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public float getPresupuesto_mensual() {
        return presupuesto_mensual;
    }

    public void setPresupuesto_mensual(float presupuesto_mensual) {
        this.presupuesto_mensual = presupuesto_mensual;
    }

    public String getBase_secreta() {
        return base_secreta;
    }

    public void setBase_secreta(String base_secreta) {
        this.base_secreta = base_secreta;
    }

    public List<Heroe> getHeroes() {
        return heroes;
    }

    public void setHeroes(List<Heroe> heroes) {
        this.heroes = heroes;
    }
}
