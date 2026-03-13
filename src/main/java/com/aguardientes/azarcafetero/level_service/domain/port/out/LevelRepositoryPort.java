package com.aguardientes.azarcafetero.level_service.domain.port.out;

import com.aguardientes.azarcafetero.level_service.domain.model.Level;
import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de SALIDA — persistencia.
 * El dominio define QUÉ necesita guardar/buscar.
 * La infraestructura (JPA) decide CÓMO hacerlo.
 *
 * Task 1: cubre guardar y consultar niveles.
 * Task 2: no necesita cambios aquí.
 */
public interface LevelRepositoryPort {

    Optional<Level> findByNumeroPiso(FloorNumber piso);

    Level save(Level level);

    List<Level> findAll();
}
