package org.example.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "escuadrones")
public class Escuadron {

    @Id
    private String id;

    private String nombreEquipo;
    private String presupuesto_mensual;
    private String base_secreta;

    private List<Heroe> heroes;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public String getPresupuesto_mensual() {
        return presupuesto_mensual;
    }

    public void setPresupuesto_mensual(String presupuesto_mensual) {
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
