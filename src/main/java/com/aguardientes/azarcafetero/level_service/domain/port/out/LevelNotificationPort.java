package com.aguardientes.azarcafetero.level_service.domain.port.out;

import com.aguardientes.azarcafetero.level_service.domain.model.Level;

/**
 * Puerto de salida — Notificaciones.
 * El dominio no sabe que existe WebSocket.
 * Solo sabe que hay algo que notifica.
 */
public interface LevelNotificationPort {
    void notificarNivelDesactivado(Level nivel);
    void notificarNivelActivado(Level nivel);
}
