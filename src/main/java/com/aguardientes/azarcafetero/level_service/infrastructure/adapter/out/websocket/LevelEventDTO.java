package com.aguardientes.azarcafetero.level_service.infrastructure.adapter.out.websocket;

import com.aguardientes.azarcafetero.level_service.domain.model.LevelState;
import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;

import java.time.LocalDateTime;

/**
 * Mensaje que recibe el frontend por WebSocket.
 * El campo "accion" le dice al frontend qué hacer.
 */
public record LevelEventDTO(
        String        tipo,       // "NIVEL_DESACTIVADO" | "NIVEL_ACTIVADO"
        FloorNumber    numeroPiso,
        String        nombre,
        LevelState   estado,
        String        mensaje,    // texto legible para mostrar al jugador
        String        accion,     // "REDIRIGIR_LOBBY" | "NIVEL_DISPONIBLE"
        LocalDateTime timestamp
) {
    public static LevelEventDTO desactivado(FloorNumber piso, String nombre) {
        return new LevelEventDTO(
                "NIVEL_DESACTIVADO",
                piso,
                nombre,
                LevelState.MANTENIMIENTO,
                "El piso " + nombre + " está en mantenimiento. Serás redirigido al lobby.",
                "REDIRIGIR_LOBBY",
                LocalDateTime.now()
        );
    }

    public static LevelEventDTO activado(FloorNumber piso, String nombre) {
        return new LevelEventDTO(
                "NIVEL_ACTIVADO",
                piso,
                nombre,
                LevelState.ACTIVO,
                "El piso " + nombre + " volvió a estar disponible.",
                "NIVEL_DISPONIBLE",
                LocalDateTime.now()
        );
    }
}
