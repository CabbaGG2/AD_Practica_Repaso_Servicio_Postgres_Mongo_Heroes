package org.example.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.example.model.Escuadron;
import org.example.model.Heroe;
import org.example.repository.EscuadronRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.List;

@Service
public class EscuadronService {

    private final EscuadronRepository escuadronRepo;

    @Autowired
    public EscuadronService(EscuadronRepository escuadronRepo) {
        this.escuadronRepo = escuadronRepo;
    }

    public void crearActualizarEscuadron(Escuadron escuadron){
        escuadronRepo.save(escuadron);
    }

    public void eliminarEscuadronPorId(Long id){
        escuadronRepo.deleteById(id);
    }

    public void eliminarTodosEscuadrones(){
        escuadronRepo.deleteAll();
    }

    public Escuadron buscarEscuadronPorId(Long id){
        return escuadronRepo.findById(id).orElse(null);
    }

    public List<Escuadron> buscarTodosEscuadrones(){
        return escuadronRepo.findAll();
    }

    public List<Heroe> buscarHeroesDeEscuadron(Long escuadronId) {
        Escuadron escuadron = escuadronRepo.findById(escuadronId).orElse(null);
        if (escuadron != null) {
            return escuadron.getHeroes();
        }
        return List.of();
    }

    public List<Escuadron> guardarEscuadronDesdeJson(){
        Gson gson = new Gson();
        try{
            FileReader reader = new FileReader("ServicioMongoLlamador/src/main/java/org/example/json/escuadrones.json");
            Type escuadronTipoLista = new TypeToken<List<Escuadron>>(){}.getType();
            List<Escuadron> escuadrones = gson.fromJson(reader, escuadronTipoLista);

            for(Escuadron escuadron: escuadrones){
                escuadronRepo.save(escuadron);
            }
            return escuadrones;
        } catch (Exception e){
            System.out.println("Fichero no encontrado: " + e.getMessage());
            return null;
        }
    }

    public void exportarEscuadronesAJson(){
        Gson gson = new Gson();
        List<Escuadron> escuadrones = buscarTodosEscuadrones();
        try{
            FileWriter writer = new FileWriter("ServicioMongoLlamador/src/main/java/org/example/json/escuadrones_exportados.json");
            gson.toJson(escuadrones, writer);
            writer.flush();
            writer.close();
        } catch (Exception e){
            System.out.println("Error al escribir el archivo JSON: " + e.getMessage());
        }

    }

}
