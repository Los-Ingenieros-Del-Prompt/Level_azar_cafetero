package com.aguardientes.azarcafetero.level_service.domain.model;

/**
 * Los dos únicos estados posibles de un piso del casino.
 * ACTIVO       → el piso es navegable por los jugadores.
 * MANTENIMIENTO → el piso está bloqueado por el administrador.
 */
public enum LevelState {
    ACTIVO,
    MANTENIMIENTO
}
