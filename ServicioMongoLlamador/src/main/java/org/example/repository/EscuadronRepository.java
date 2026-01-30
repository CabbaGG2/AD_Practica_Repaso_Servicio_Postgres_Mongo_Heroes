package org.example.repository;

import org.example.model.Escuadron;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EscuadronRepository extends MongoRepository<Escuadron, Long> {

}
