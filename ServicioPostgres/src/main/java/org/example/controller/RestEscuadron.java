package org.example.controller;

import org.example.model.Escuadron;
import org.example.repository.EscuadronRepository;
import org.example.service.EscuadronService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(RestEscuadron.MAPPING)
public class RestEscuadron {

    public static final String MAPPING = "/postgres/escuadron";

    @Autowired
    EscuadronService escuadronService;

    @Autowired
    EscuadronRepository escuadronRepo;

    @GetMapping("/listarTodos")
    public List<Escuadron> listAll() {
        return escuadronService.obterTodosEscuadrones();
    }

    @GetMapping("/obtenerPorId/{id}")
    public ResponseEntity<Escuadron> obtenerPorId(@PathVariable Long id) {
        return escuadronService.obterEscuadronPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/obtenerPorName/{name}")
    public ResponseEntity<Escuadron> obtenerPorName(@PathVariable String name) {
        List<Escuadron> escuadrones = escuadronService.obtenerEscuadronPorEscuadronName(name);
        if (escuadrones.isEmpty() || escuadrones == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(escuadrones.get(0)); // Devuelve el primer escuadrón encontrado con ese nombre
        }
    }

    @PostMapping("/crearEscuadron")
    public ResponseEntity<Escuadron> crearEscuadron(@RequestBody Escuadron escuadron) {
        Escuadron creado = escuadronService.crearActualizarEscuadron(escuadron);
        return ResponseEntity.ok(creado);
    }

    @PutMapping("/actualizarEscuadron/{id} ")
    public ResponseEntity<Escuadron> actualizarEscuadron(@PathVariable Long id,
                                                         @RequestBody Escuadron datos) {
        var escuadronOpt = escuadronService.obterEscuadronPorId(id);
        if (escuadronOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Escuadron escuadronToUpdate = escuadronOpt.get();
        escuadronToUpdate.setnombreEquipo(datos.getnombreEquipo());
        escuadronToUpdate.setPresupuesto_mensual(datos.getPresupuesto_mensual());
        escuadronToUpdate.setBase_secreta(datos.getBase_secreta());
        Escuadron escuadronActualizado = escuadronService.crearActualizarEscuadron(escuadronToUpdate);
        return ResponseEntity.ok(escuadronActualizado);
    }

    @DeleteMapping("/eliminarEscuadron/{id}")
    public ResponseEntity<Escuadron> eliminarEscuadron(@PathVariable Long id) {
        if(!escuadronService.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        escuadronService.eliminarEscuadron(id);
        return ResponseEntity.noContent().build();
    }


    //ENDPOINT PELIGROSOSISIMO QUE ELIMINA TODOS LOS REGISTROS DE LA TABLA
    @DeleteMapping("/eliminarTodosEscuadrones")
    public ResponseEntity<Escuadron> eliminarTodosEscuadrones() {
        escuadronService.eliminarTodosEscuadrones();
        return ResponseEntity.noContent().build();
    }
}
