package org.example.repository;

import org.example.model.Escuadron;
import org.example.model.Heroe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HeroeRepository extends JpaRepository<Heroe,Long> {
    List<Heroe> findByAlias(String alias);
    List<Heroe> findByPowerLevel(int powerLevel);
}
