package org.example.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.example.model.Heroe;
import org.example.repository.HeroeRepository;
import org.springframework.stereotype.Service;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.reflect.Type;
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

    public List<Heroe> subirHeroesDesdeJson() {
        Gson gson = new Gson();
        try {
            // Implementación para subir héroes desde un archivo JSON
            FileReader reader = new FileReader("heroes.json");
            Type heroeTipoLista = new TypeToken<List<Heroe>>() {
            }.getType();
            List<Heroe> heroes = gson.fromJson(reader, heroeTipoLista);

            for (Heroe heroe : heroes) {
                heroeRepo.save(heroe);
            }
            return heroes;
        }catch (FileNotFoundException e){
            System.out.println("Fichero no encontrado: " + e.getMessage());
            return null;
        }
    }
}
