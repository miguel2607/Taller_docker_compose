package com.futbol.repository;

import com.futbol.model.Jugador;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JugadorRepository extends MongoRepository<Jugador, String> {
    List<Jugador> findByEquipo(String equipo);
    List<Jugador> findByPosicion(String posicion);
}
