package com.aguardientes.azarcafetero.level_service.domain.model;

/**
 * Identifica cada piso del casino y su juego asociado.
 * PISO_1 → Parques
 * PISO_2 → Brisca
 */
public enum FloorNumber {
    PISO_1("Parques"),
    PISO_2("Brisca");

    private final String juego;

    FloorNumber(String juego) {
        this.juego = juego;
    }

    public String getJuego() {
        return juego;
    }
}
