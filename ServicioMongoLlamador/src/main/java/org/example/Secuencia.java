package org.example;

import org.example.model.Escuadron;
import org.example.model.Heroe;
import org.example.service.ConexionService;
import org.example.service.EscuadronService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Secuencia {

    private final ConexionService conexionService;

    private final EscuadronService escuadronService;

    @Autowired
    public Secuencia(ConexionService conexionService, EscuadronService escuadronService) {
        this.conexionService = conexionService;
        this.escuadronService = escuadronService;
    }

    public void executar(){

        List<Heroe> heroes = new ArrayList<>();

        Heroe hero1 = new Heroe();
        hero1.setAlias("Pedro Parking");
        hero1.setSuperPoder("Aparcar en sitios imposibles");
        hero1.setPowerLevel(49);

        Heroe hero2 = new Heroe();
        hero2.setAlias("Señor Limpio");
        hero2.setSuperPoder("Limpiar cualquier suciedad");
        hero2.setPowerLevel(75);

        Heroe hero3 = new Heroe();
        hero3.setAlias("Capitana Reciclaje");
        hero3.setSuperPoder("Reciclar todo tipo de materiales");
        hero3.setPowerLevel(68);

        heroes.add(hero1);
        heroes.add(hero2);
        heroes.add(hero3);

        Escuadron escuadron1 = new Escuadron();

        escuadron1.setNombreEquipo("Los EcoHéroes");
        escuadron1.setPresupuesto_mensual(5000);
        escuadron1.setBase_secreta("Ciudad Verde");
        escuadron1.setHeroes(heroes);

        List<Heroe> heroes2 = new ArrayList<>();

        Heroe hero4 = new Heroe();
        hero4.setAlias("Capitan Siesta");
        hero4.setSuperPoder("Duerme a los villano del aburrimiento");
        hero4.setPowerLevel(55);

        Heroe hero5 = new Heroe();
        hero5.setAlias("Bat Manitas");
        hero5.setSuperPoder("Repara cualquier cosa con cinta adhesiva");
        hero5.setPowerLevel(60);

        heroes2.add(hero4);
        heroes2.add(hero5);

        Escuadron escuadron2 = new Escuadron();

        escuadron2.setNombreEquipo("Liga de los Improvisados");
        escuadron2.setPresupuesto_mensual(3000);
        escuadron2.setBase_secreta("Taller Oculto");
        escuadron2.setHeroes(heroes2);

        List<Heroe> heroes3 = new ArrayList<>();

        Heroe hero6 = new Heroe();
        hero6.setAlias("Doctor Risa");
        hero6.setSuperPoder("Curar con la risa");
        hero6.setPowerLevel(80);

        heroes3.add(hero6);

        Escuadron escuadron3 = new Escuadron();

        escuadron3.setNombreEquipo("Los Y-Men");
        escuadron3.setPresupuesto_mensual(4000);
        escuadron3.setBase_secreta("Parque Publico");
        escuadron3.setHeroes(heroes3);

        System.out.println(">>> Guardando escuadrones en Postgres...");
        escuadron1 = conexionService.crearEscuadron(escuadron1);

        System.out.println(">>> Escuadron 1 creado con ID: " + (escuadron1 != null ? escuadron1.getId() : "NULL"));
        escuadron2 = conexionService.crearEscuadron(escuadron2);
        System.out.println(">>> Escuadron 2 creado con ID: " + (escuadron2 != null ? escuadron2.getId() : "NULL"));

        escuadron3 = conexionService.crearEscuadron(escuadron3);
        System.out.println(">>> Escuadron 3 creado con ID: " + (escuadron3 != null ? escuadron3.getId() : "NULL"));

        System.out.println(">>> Recuperando todos los escuadrones desde Postgres...");
        Escuadron escuadronRecuperado1 = conexionService.getEscuadronById(escuadron1.getId());
        System.out.println(">>> Escuadron recuperado 1: " + (escuadronRecuperado1 != null ? escuadronRecuperado1.getNombreEquipo() : "NULL"));

        List<Escuadron> escuadronRecuperado2 = conexionService.getEscuadronByName("Liga de los Improvisados");
        System.out.println(">>> Escuadron recuperado 2: " + (escuadronRecuperado2 != null ? escuadronRecuperado2.get(0).getNombreEquipo() : "NULL"));

        System.out.println(">>> GAURDANDO escuadrones en MongoDB...");
        escuadronService.crearActualizarEscuadron(escuadronRecuperado1);
        escuadronService.crearActualizarEscuadron(escuadronRecuperado2.get(0));

        System.out.println(">>> GUARDANDO escuadrones a un JSON...");
        escuadronService.exportarEscuadronesAJson();

    }
}
