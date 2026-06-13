package com.futbol.controller;

import com.futbol.model.Jugador;
import com.futbol.service.JugadorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jugadores")
public class JugadorController {

    @Autowired
    private JugadorService jugadorService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> crearJugador(@Valid @RequestBody Jugador jugador) {
        Jugador nuevoJugador = jugadorService.crearJugador(jugador);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", nuevoJugador);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> listarJugadores() {
        List<Jugador> jugadores = jugadorService.listarTodos();

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("count", jugadores.size());
        response.put("data", jugadores);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> obtenerJugador(@PathVariable String id) {
        return jugadorService.obtenerPorId(id)
            .map(jugador -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("data", jugador);
                return ResponseEntity.ok(response);
            })
            .orElseGet(() -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("error", "Jugador no encontrado");
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            });
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> actualizarJugador(
            @PathVariable String id,
            @Valid @RequestBody Jugador jugador) {
        return jugadorService.actualizarJugador(id, jugador)
            .map(jugadorActualizado -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("message", "Jugador actualizado correctamente");
                response.put("data", jugadorActualizado);
                return ResponseEntity.ok(response);
            })
            .orElseGet(() -> {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("error", "Jugador no encontrado");
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> eliminarJugador(@PathVariable String id) {
        Map<String, Object> response = new HashMap<>();

        if (jugadorService.eliminarJugador(id)) {
            response.put("success", true);
            response.put("message", "Jugador eliminado correctamente");
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("error", "Jugador no encontrado");
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
}
