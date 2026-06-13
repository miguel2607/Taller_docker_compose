package com.futbol.controller;

import com.futbol.model.Jugador;
import com.futbol.service.JugadorService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(JugadorController.class)
public class JugadorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private JugadorService jugadorService;

    private Jugador jugador1;
    private Jugador jugador2;

    @BeforeEach
    void setUp() {
        jugador1 = new Jugador("Lionel Messi", "Delantero", 36, "Inter Miami", 10, "Argentina");
        jugador1.setId("1");

        jugador2 = new Jugador("Cristiano Ronaldo", "Delantero", 38, "Al Nassr", 7, "Portugal");
        jugador2.setId("2");
    }

    @Test
    void testCrearJugador() throws Exception {
        when(jugadorService.crearJugador(any(Jugador.class))).thenReturn(jugador1);

        mockMvc.perform(post("/api/jugadores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jugador1)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.nombre").value("Lionel Messi"))
                .andExpect(jsonPath("$.data.posicion").value("Delantero"))
                .andExpect(jsonPath("$.data.edad").value(36));
    }

    @Test
    void testListarJugadores() throws Exception {
        List<Jugador> jugadores = Arrays.asList(jugador1, jugador2);
        when(jugadorService.listarTodos()).thenReturn(jugadores);

        mockMvc.perform(get("/api/jugadores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.count").value(2))
                .andExpect(jsonPath("$.data[0].nombre").value("Lionel Messi"))
                .andExpect(jsonPath("$.data[1].nombre").value("Cristiano Ronaldo"));
    }

    @Test
    void testEliminarJugador() throws Exception {
        when(jugadorService.eliminarJugador(anyString())).thenReturn(true);

        mockMvc.perform(delete("/api/jugadores/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Jugador eliminado correctamente"));
    }

    @Test
    void testObtenerJugadorPorId() throws Exception {
        when(jugadorService.obtenerPorId("1")).thenReturn(Optional.of(jugador1));

        mockMvc.perform(get("/api/jugadores/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.nombre").value("Lionel Messi"));
    }

    @Test
    void testObtenerJugadorNoEncontrado() throws Exception {
        when(jugadorService.obtenerPorId("999")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/jugadores/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.error").value("Jugador no encontrado"));
    }

    @Test
    void testActualizarJugador() throws Exception {
        Jugador jugadorActualizado = new Jugador("Lionel Messi", "Delantero", 37, "Inter Miami", 10, "Argentina");
        jugadorActualizado.setId("1");

        when(jugadorService.actualizarJugador(anyString(), any(Jugador.class)))
                .thenReturn(Optional.of(jugadorActualizado));

        mockMvc.perform(put("/api/jugadores/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jugadorActualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Jugador actualizado correctamente"))
                .andExpect(jsonPath("$.data.edad").value(37));
    }

    @Test
    void testActualizarJugadorNoEncontrado() throws Exception {
        Jugador jugadorActualizado = new Jugador("Jugador Test", "Delantero", 25, "Test FC", 99, "Test");

        when(jugadorService.actualizarJugador(anyString(), any(Jugador.class)))
                .thenReturn(Optional.empty());

        mockMvc.perform(put("/api/jugadores/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jugadorActualizado)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.error").value("Jugador no encontrado"));
    }
}
