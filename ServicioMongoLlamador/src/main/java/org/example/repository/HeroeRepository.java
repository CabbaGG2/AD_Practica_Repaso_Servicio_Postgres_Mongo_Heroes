package org.example.repository;

import org.example.model.Heroe;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HeroeRepository extends MongoRepository<Heroe, Long> {
}
