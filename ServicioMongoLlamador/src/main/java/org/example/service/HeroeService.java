package org.example.service;

import org.example.model.Heroe;
import org.example.repository.HeroeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HeroeService {

    private final HeroeRepository heroeRepo;

    public HeroeService(HeroeRepository heroeRepo) {
        this.heroeRepo = heroeRepo;
    }

    public void crearActualizarHeroe(Heroe heroe) {
        heroeRepo.save(heroe);
    }

    public void eliminarHeroe(Long id) {
        heroeRepo.deleteById(id);
    }

    public void eliminarTodosEscuadrones() {
        heroeRepo.deleteAll();
    }

    public Heroe buscarHeroePorId(Long id) {
        return heroeRepo.findById(id).orElse(null);
    }

    public List<Heroe> buscarTodosHeroes() {
        return heroeRepo.findAll();
    }


}
