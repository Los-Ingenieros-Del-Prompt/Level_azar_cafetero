package com.aguardientes.azarcafetero.level_service.infrastructure.adapter.out.persistence.repository;

import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;
import com.aguardientes.azarcafetero.level_service.infrastructure.adapter.out.persistence.entity.NivelJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

/**
 * Repositorio Spring Data JPA.
 * Spring genera el SQL automáticamente a partir del nombre del método.
 */
public interface NivelJpaRepository extends JpaRepository<NivelJpaEntity, UUID> {
    Optional<NivelJpaEntity> findByNumeroPiso(FloorNumber floorNumber);
}
