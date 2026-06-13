package com.futbol.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Document(collection = "jugadores")
public class Jugador {

    @Id
    private String id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "La posición es obligatoria")
    private String posicion;

    @NotNull(message = "La edad es obligatoria")
    @Min(value = 15, message = "La edad mínima es 15 años")
    @Max(value = 45, message = "La edad máxima es 45 años")
    private Integer edad;

    @NotBlank(message = "El equipo es obligatorio")
    private String equipo;

    @Min(value = 1, message = "El número mínimo es 1")
    @Max(value = 99, message = "El número máximo es 99")
    private Integer numero;

    private String nacionalidad;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructor vacío
    public Jugador() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Constructor con parámetros
    public Jugador(String nombre, String posicion, Integer edad, String equipo, Integer numero, String nacionalidad) {
        this.nombre = nombre;
        this.posicion = posicion;
        this.edad = edad;
        this.equipo = equipo;
        this.numero = numero;
        this.nacionalidad = nacionalidad;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
        this.updatedAt = LocalDateTime.now();
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
        this.updatedAt = LocalDateTime.now();
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
        this.updatedAt = LocalDateTime.now();
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
        this.updatedAt = LocalDateTime.now();
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
        this.updatedAt = LocalDateTime.now();
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
