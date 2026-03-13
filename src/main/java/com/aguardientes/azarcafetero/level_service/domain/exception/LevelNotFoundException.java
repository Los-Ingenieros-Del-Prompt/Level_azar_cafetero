package com.aguardientes.azarcafetero.level_service.domain.exception;

import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;

public class LevelNotFoundException extends RuntimeException {
    public LevelNotFoundException(FloorNumber piso) {
        super("No existe un nivel registrado para: " + piso.name());
    }
}
