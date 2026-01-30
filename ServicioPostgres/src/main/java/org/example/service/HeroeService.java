package org.example.service;

import org.example.model.Heroe;
import org.example.repository.EscuadronRepository;
import org.example.repository.HeroeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HeroeService {

    private final HeroeRepository heroeRepo;

    @Autowired
    public HeroeService(HeroeRepository heroeRepo) {
        this.heroeRepo = heroeRepo;
    }

    public Heroe crearActualizarHeroe(Heroe heroe) {
        return heroeRepo.save(heroe);
    }

    public boolean existe(Long id) {
        return heroeRepo.existsById(id);
    }

    public Optional<Heroe> obtenerHeroePorId(Long id) {
        return heroeRepo.findById(id);
    }

    public List<Heroe> obtenerHeroePorAlias(String alias) {
        return heroeRepo.findByAlias(alias);
    }

    public List<Heroe> obtenerHeroePorPowerLevel(int powerLevel) {
        return heroeRepo.findByPowerLevel(powerLevel);
    }

    public List<Heroe> obtenerTodosHeroes() {
        return heroeRepo.findAll();
    }

    public void eliminarHeroe(Long id) {
        heroeRepo.deleteById(id);
    }
    public void eliminarTodosHeroes() {
        heroeRepo.deleteAll();
    }


}
