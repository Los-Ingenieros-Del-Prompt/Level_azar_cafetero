package com.aguardientes.azarcafetero.level_service.infrastructure.adapter.out.websocket;

import com.aguardientes.azarcafetero.level_service.domain.model.Level;
import com.aguardientes.azarcafetero.level_service.domain.port.out.LevelNotificationPort;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

/**
 * Adaptador de salida — implementa NivelNotificacionPort con STOMP.
 *
 * Canales:
 *   /topic/niveles/{PISO_1|PISO_2}  → jugadores dentro de ese piso
 *   /topic/niveles                   → lobby general (todos)
 */
@Component
public class LevelWebSocketAdapter implements LevelNotificationPort {

    private static final String TOPIC_PISO  = "/topic/niveles/";
    private static final String TOPIC_TODOS = "/topic/niveles";

    private final SimpMessagingTemplate messagingTemplate;

    public LevelWebSocketAdapter(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void notificarNivelDesactivado(Level nivel) {
        LevelEventDTO evento = LevelEventDTO.desactivado(
                nivel.getNumeroPiso(), nivel.getNombre());

        // Notifica a jugadores dentro del piso → frontend los redirige al lobby
        messagingTemplate.convertAndSend(
                TOPIC_PISO + nivel.getNumeroPiso().name(), evento);

        // Notifica al lobby general → actualiza el ícono del piso para todos
        messagingTemplate.convertAndSend(TOPIC_TODOS, evento);
    }

    @Override
    public void notificarNivelActivado(Level nivel) {
        LevelEventDTO evento = LevelEventDTO.activado(
                nivel.getNumeroPiso(), nivel.getNombre());

        messagingTemplate.convertAndSend(
                TOPIC_PISO + nivel.getNumeroPiso().name(), evento);

        messagingTemplate.convertAndSend(TOPIC_TODOS, evento);
    }
}