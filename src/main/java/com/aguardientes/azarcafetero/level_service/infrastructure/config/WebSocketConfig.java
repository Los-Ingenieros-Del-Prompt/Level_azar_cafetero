package com.aguardientes.azarcafetero.level_service.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

/**
 * Configuración WebSocket con STOMP.
 *
 * Cliente se conecta en:  ws://localhost:8083/ws-niveles
 * Cliente se suscribe a:
 *   /topic/niveles           → todos los jugadores
 *   /topic/niveles/PISO_1    → jugadores en Piso 1
 *   /topic/niveles/PISO_2    → jugadores en Piso 2
 */
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic");
        registry.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws-niveles")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }
}
