package com.aguardientes.azarcafetero.level_service.infrastructure.adapter.in.rest.mapper;

import com.aguardientes.azarcafetero.level_service.domain.model.Level;
import com.aguardientes.azarcafetero.level_service.infrastructure.adapter.in.rest.dto.LevelResponseDTO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Convierte Nivel (dominio) → NivelResponseDTO (HTTP).
 */
@Component
public class LevelRestMapper {

    public LevelResponseDTO toDTO(Level level) {
        return new LevelResponseDTO(
                level.getId().toString(),
                level.getNumeroPiso(),
                level.getNombre(),
                level.getNumeroPiso().getJuego(),
                level.getEstado(),
                level.getUltimaActualizacion()
        );
    }

    public List<LevelResponseDTO> toDTOList(List<Level> niveles) {
        return niveles.stream().map(this::toDTO).toList();
    }
}
