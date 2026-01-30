package org.example.service;

import org.example.model.Escuadron;
import org.example.repository.EscuadronRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EscuadronService {

    private final EscuadronRepository escuadronRepo;

    @Autowired
    public EscuadronService(EscuadronRepository escuadronRepo) {
        this.escuadronRepo = escuadronRepo;
    }

    public Escuadron crearActualizarEscuadron(Escuadron escuadron) {
        return escuadronRepo.save(escuadron);
    }

    public Optional<Escuadron> obterEscuadronPorId(Long id) {
        return escuadronRepo.findById(id);
    }

    public List<Escuadron> obtenerEscuadronPorEscuadronName(String name) {
        return escuadronRepo.findByNombreEquipo(name);
    }

    public List<Escuadron> obterTodosEscuadrones() {
        return escuadronRepo.findAll();
    }

    public boolean existe(Long id) {
        return escuadronRepo.existsById(id);
    }

    public void eliminarEscuadron(Long id) {
        escuadronRepo.deleteById(id);
    }

    public void eliminarTodosEscuadrones() {
        escuadronRepo.deleteAll();
    }


}
