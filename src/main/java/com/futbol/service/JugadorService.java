package com.futbol.service;

import com.futbol.model.Jugador;
import com.futbol.repository.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class JugadorService {

    @Autowired
    private JugadorRepository jugadorRepository;

    public Jugador crearJugador(Jugador jugador) {
        return jugadorRepository.save(jugador);
    }

    public List<Jugador> listarTodos() {
        return jugadorRepository.findAll();
    }

    public Optional<Jugador> obtenerPorId(String id) {
        return jugadorRepository.findById(id);
    }

    public Optional<Jugador> actualizarJugador(String id, Jugador jugadorActualizado) {
        return jugadorRepository.findById(id)
            .map(jugador -> {
                jugador.setNombre(jugadorActualizado.getNombre());
                jugador.setPosicion(jugadorActualizado.getPosicion());
                jugador.setEdad(jugadorActualizado.getEdad());
                jugador.setEquipo(jugadorActualizado.getEquipo());
                jugador.setNumero(jugadorActualizado.getNumero());
                jugador.setNacionalidad(jugadorActualizado.getNacionalidad());
                return jugadorRepository.save(jugador);
            });
    }

    public boolean eliminarJugador(String id) {
        if (jugadorRepository.existsById(id)) {
            jugadorRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Jugador> buscarPorEquipo(String equipo) {
        return jugadorRepository.findByEquipo(equipo);
    }

    public List<Jugador> buscarPorPosicion(String posicion) {
        return jugadorRepository.findByPosicion(posicion);
    }
}
