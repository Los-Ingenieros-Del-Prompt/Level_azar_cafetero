package com.aguardientes.azarcafetero.level_service.domain.model;

import java.util.Objects;
import java.util.UUID;

/**
 * Value Object que identifica unívocamente un Nivel.
 * Evita usar UUID sueltos por el código.
 */
public record LevelId(UUID valor) {

    public LevelId {
        Objects.requireNonNull(valor, "El ID del nivel no puede ser nulo");
    }

    public static LevelId nuevo() {
        return new LevelId(UUID.randomUUID());
    }

    public static LevelId de(String valor) {
        return new LevelId(UUID.fromString(valor));
    }

    @Override
    public String toString() {
        return valor.toString();
    }
}
