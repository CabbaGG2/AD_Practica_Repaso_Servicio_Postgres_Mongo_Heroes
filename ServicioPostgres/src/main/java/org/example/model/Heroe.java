package org.example.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "heroes")
public class Heroe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String alias;
    private String superpoder;
    //Este campo se mapea a nivel_poder en la tabla
    //Se coloca esta etiqueta para que el programa conecte el atributo powerLevel con la columna nivel_poder en la base de datos
    @Column(name = "nivel_poder")
    private int powerLevel;

    @ManyToOne
    @JoinColumn(name = "escuadron_id")// FK a escuadrones
    @JsonBackReference
    private Escuadron escuadron;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getSuperpoder() {
        return superpoder;
    }

    public void setSuperpoder(String superpoder) {
        this.superpoder = superpoder;
    }

    public int getPowerLevel() {
        return powerLevel;
    }

    public void setPowerLevel(int nivel_poder) {
        this.powerLevel = nivel_poder;
    }

    public Escuadron getEscuadron() {
        return escuadron;
    }

    public void setEscuadron(Escuadron escuadron) {
        this.escuadron = escuadron;
    }
}
