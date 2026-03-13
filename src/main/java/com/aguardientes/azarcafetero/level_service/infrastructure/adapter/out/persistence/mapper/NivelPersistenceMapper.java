package com.aguardientes.azarcafetero.level_service.infrastructure.adapter.out.persistence.mapper;

import com.aguardientes.azarcafetero.level_service.domain.model.Level;
import com.aguardientes.azarcafetero.level_service.domain.model.LevelId;
import com.aguardientes.azarcafetero.level_service.infrastructure.adapter.out.persistence.entity.NivelJpaEntity;
import org.springframework.stereotype.Component;

/**
 * Convierte entre la entidad de dominio Nivel
 * y la entidad JPA NivelJpaEntity.
 *
 * Mantiene el dominio limpio: ninguna de las dos clases
 * conoce a la otra directamente.
 */
@Component
public class NivelPersistenceMapper {

    /** JPA → Dominio */
    public Level toDomain(NivelJpaEntity entity) {
        return new Level(
                new LevelId(entity.getId()),
                entity.getFloorNumber(),
                entity.getNombre(),
                entity.getEstado()
        );
    }

    /** Dominio → JPA */
    public NivelJpaEntity toEntity(Level level) {
        return new NivelJpaEntity(
                level.getId().valor(),
                level.getNumeroPiso(),
                level.getNombre(),
                level.getEstado(),
                level.getUltimaActualizacion()
        );
    }
}
