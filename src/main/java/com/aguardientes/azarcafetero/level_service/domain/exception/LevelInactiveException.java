package com.aguardientes.azarcafetero.level_service.domain.exception;

import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;

public class LevelInactiveException extends RuntimeException {
    public LevelInactiveException(FloorNumber piso) {
        super("El piso " + piso.name() + " ya está en MANTENIMIENTO.");
    }
}
