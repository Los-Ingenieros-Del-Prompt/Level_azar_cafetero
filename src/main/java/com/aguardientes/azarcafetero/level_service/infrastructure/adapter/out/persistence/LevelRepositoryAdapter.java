package com.aguardientes.azarcafetero.level_service.infrastructure.adapter.out.persistence;

import com.aguardientes.azarcafetero.level_service.domain.model.Level;
import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;
import com.aguardientes.azarcafetero.level_service.domain.port.out.LevelRepositoryPort;
import com.aguardientes.azarcafetero.level_service.infrastructure.adapter.out.persistence.mapper.NivelPersistenceMapper;
import com.aguardientes.azarcafetero.level_service.infrastructure.adapter.out.persistence.repository.NivelJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador de salida — Persistencia.
 *
 * Implementa NivelRepositoryPort (puerto de dominio)
 * usando Spring Data JPA como mecanismo concreto.
 *
 * El dominio llama al puerto → Spring inyecta este adapter.
 */
@Component
public class LevelRepositoryAdapter implements LevelRepositoryPort {

    private final NivelJpaRepository  jpaRepository;
    private final NivelPersistenceMapper mapper;

    public LevelRepositoryAdapter(NivelJpaRepository jpaRepository,
                                  NivelPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public Optional<Level> findByNumeroPiso(FloorNumber piso) {
        return jpaRepository.findByNumeroPiso(piso)
                            .map(mapper::toDomain);
    }

    @Override
    public Level save(Level level) {
        var entity = mapper.toEntity(level);
        var saved  = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public List<Level> findAll() {
        return jpaRepository.findAll()
                            .stream()
                            .map(mapper::toDomain)
                            .toList();
    }
}
