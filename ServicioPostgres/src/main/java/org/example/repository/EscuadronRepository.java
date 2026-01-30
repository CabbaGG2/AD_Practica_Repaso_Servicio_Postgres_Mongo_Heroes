package org.example.repository;

import org.example.model.Escuadron;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EscuadronRepository extends JpaRepository<Escuadron,Long> {
    List<Escuadron> findByNombreEquipo(String nombreEquipo);
}
