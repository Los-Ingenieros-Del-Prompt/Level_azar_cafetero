package com.aguardientes.azarcafetero.level_service.domain.model;

import com.aguardientes.azarcafetero.level_service.domain.exception.LevelActiveException;
import com.aguardientes.azarcafetero.level_service.domain.exception.LevelInactiveException;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entidad de dominio — Nivel (Piso) del Casino.
 *
 * REGLAS DE NEGOCIO (viven aquí, no en el service):
 *  - No se puede desactivar un nivel ya en MANTENIMIENTO.
 *  - No se puede activar un nivel ya ACTIVO.
 *  - Cada cambio de estado registra su timestamp.
 *
 * ⚠️ Sin imports de Spring, JPA ni ninguna librería externa.
 */
public class Level {

    private final LevelId id;
    private final FloorNumber floorNumber;
    private final String nombre;
    private LevelState estado;
    private LocalDateTime ultimaActualizacion;

    public Level(LevelId id, FloorNumber floorNumber, String nombre, LevelState estado) {
        this.id                  = Objects.requireNonNull(id,          "id es obligatorio");
        this.floorNumber = Objects.requireNonNull(floorNumber,  "numeroPiso es obligatorio");
        this.nombre              = Objects.requireNonNull(nombre,      "nombre es obligatorio");
        this.estado              = Objects.requireNonNull(estado,      "estado es obligatorio");
        this.ultimaActualizacion = LocalDateTime.now();
    }

    // ── Comportamientos de negocio ────────────────────────────────────────────

    /**
     * Pone el nivel en MANTENIMIENTO.
     * Criterio de aceptación Task 1: el cambio es inmediato sin reiniciar el servidor.
     */
    public void desactivar() {
        if (this.estado == LevelState.MANTENIMIENTO) {
            throw new LevelInactiveException(this.floorNumber);
        }
        this.estado              = LevelState.MANTENIMIENTO;
        this.ultimaActualizacion = LocalDateTime.now();
    }

    /**
     * Pone el nivel en ACTIVO.
     * Criterio de aceptación Task 1: el cambio es inmediato sin reiniciar el servidor.
     */
    public void activar() {
        if (this.estado == LevelState.ACTIVO) {
            throw new LevelActiveException(this.floorNumber);
        }
        this.estado              = LevelState.ACTIVO;
        this.ultimaActualizacion = LocalDateTime.now();
    }

    public boolean estaActivo()          { return this.estado == LevelState.ACTIVO; }
    public boolean estaEnMantenimiento() { return this.estado == LevelState.MANTENIMIENTO; }

    // ── Getters ───────────────────────────────────────────────────────────────

    public LevelId getId()                  { return id; }
    public FloorNumber getNumeroPiso()           { return floorNumber; }
    public String         getNombre()               { return nombre; }
    public LevelState getEstado()               { return estado; }
    public LocalDateTime  getUltimaActualizacion()  { return ultimaActualizacion; }
}
