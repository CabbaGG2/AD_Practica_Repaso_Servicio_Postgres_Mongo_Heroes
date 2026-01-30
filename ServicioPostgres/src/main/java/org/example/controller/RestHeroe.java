package org.example.controller;


import org.example.model.Escuadron;
import org.example.model.Heroe;
import org.example.service.EscuadronService;
import org.example.service.HeroeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(RestHeroe.MAPPING)
public class RestHeroe {

    public static final String MAPPING = "/postgres/heroe";

    @Autowired
    private HeroeService heroeService;

    @Autowired
    private EscuadronService escuadronService;

    @GetMapping("/listarTodos")
    public List<Heroe> listAll() {
        return heroeService.obtenerTodosHeroes();
    }

    @GetMapping("/obtenerPorId/{id}")
    public ResponseEntity<Heroe> obtenerPorId(@PathVariable Long id) {
        return heroeService.obtenerHeroePorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/obtenerPorAlias/{alias}")
    public ResponseEntity<Heroe> obtenerPorAlias(@PathVariable String alias) {
        List<Heroe> heroes = heroeService.obtenerHeroePorAlias(alias);
        if (heroes.isEmpty() || heroes == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(heroes.get(0)); // Devuelve el primer héroe encontrado con ese alias
        }
    }

    @GetMapping("/obtenerPorPowerLevel/{powerLevel}")
    public ResponseEntity<List<Heroe>> obtenerPorPowerLevel(@PathVariable int powerLevel) {
        List<Heroe> heroes = heroeService.obtenerHeroePorPowerLevel(powerLevel);
        if (heroes.isEmpty() || heroes == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(heroes);
        }
    }

    @PostMapping("/crearHeroe")
    public ResponseEntity<Heroe> crearHeroe(@RequestBody Heroe heroe) {
        Heroe creado = heroeService.crearActualizarHeroe(heroe);
        return ResponseEntity.ok(creado);
    }

    @PutMapping("/actualizarHeroe/{id} ")
    public ResponseEntity<Heroe> actualizarHeroe(@PathVariable Long id,
                                                @RequestBody Heroe datos) {
        var heroeOpt = heroeService.obtenerHeroePorId(id);
        if (heroeOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Heroe heroeToUpdate = heroeOpt.get();
        heroeToUpdate.setAlias(datos.getAlias());
        heroeToUpdate.setSuperpoder(datos.getSuperpoder());
        heroeToUpdate.setPowerLevel(datos.getPowerLevel());
        // Actualizamos el escuadrón si se proporciona uno en los datos
        // Con esto evaluamos si el escuadron no es nulo y tiene id
        // si no se cumple no actualizamos el escuadron
        if (datos.getEscuadron() != null && datos.getEscuadron().getId() != null) {
            Escuadron escuadron = escuadronService.obterEscuadronPorId(datos.getEscuadron().getId())
                    .orElse(null);
            heroeToUpdate.setEscuadron(escuadron);
        }
        Heroe heroeActualizado = heroeService.crearActualizarHeroe(heroeToUpdate);
        return ResponseEntity.ok(heroeActualizado);
    }

    @DeleteMapping("/eliminarHeroe/{id}")
    public ResponseEntity<Heroe> eliminarHeroe(@PathVariable Long id) {
        if (!heroeService.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        heroeService.eliminarHeroe(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/eliminarTodos")
    public ResponseEntity<Void> eliminarTodos() {
        heroeService.eliminarTodosHeroes();
        return ResponseEntity.noContent().build();
    }
}
