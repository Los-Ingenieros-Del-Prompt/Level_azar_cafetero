package com.aguardientes.azarcafetero.level_service.domain.exception;

import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;

public class LevelActiveException extends RuntimeException {
    public LevelActiveException(FloorNumber piso) {
        super("El piso " + piso.name() + " ya está ACTIVO.");
    }
}
