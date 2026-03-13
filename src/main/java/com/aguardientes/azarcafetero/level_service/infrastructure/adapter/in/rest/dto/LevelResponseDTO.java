package com.aguardientes.azarcafetero.level_service.infrastructure.adapter.in.rest.dto;

import com.aguardientes.azarcafetero.level_service.domain.model.LevelState;
import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;

import java.time.LocalDateTime;

/**
 * Lo que el cliente recibe en cada respuesta HTTP.
 * El dominio NUNCA sale crudo al exterior.
 */
public record LevelResponseDTO(
        String        id,
        FloorNumber floorNumber,
        String        nombre,
        String        juego,               // "Parques" | "Brisca"
        LevelState estado,
        LocalDateTime ultimaActualizacion
) {}
