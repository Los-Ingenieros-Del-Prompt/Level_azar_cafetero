package com.aguardientes.azarcafetero.level_service.application.usecase;

import com.aguardientes.azarcafetero.level_service.domain.exception.LevelNotFoundException;
import com.aguardientes.azarcafetero.level_service.domain.model.Level;
import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;
import com.aguardientes.azarcafetero.level_service.domain.port.in.LevelAvailableUseCase;
import com.aguardientes.azarcafetero.level_service.domain.port.out.LevelRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación del caso de uso — Task 1.
 *
 * Responsabilidades en esta task:
 *  1. Buscar el nivel en BD.
 *  2. Delegar la regla de negocio al dominio (Nivel.activar / Nivel.desactivar).
 *  3. Persistir el nuevo estado.
 *  4. Retornar el nivel actualizado al controller.
 *
 * ⚠️ Task 2 añadirá aquí la llamada al puerto de notificación WebSocket.
 *    Por eso el constructor recibirá un segundo parámetro en la próxima iteración.
 */
@Service
@Transactional
public class LevelAvailabilityService implements LevelAvailableUseCase {

    private final LevelRepositoryPort nivelRepository;

    public LevelAvailabilityService(LevelRepositoryPort nivelRepository) {
        this.nivelRepository = nivelRepository;
    }

    @Override
    public Level desactivarNivel(FloorNumber piso) {
        Level level = obtenerOFallar(piso);
        level.desactivar();                     // regla de negocio en el dominio
        return nivelRepository.save(level);     // persiste el nuevo estado
        // TODO Task 2: notificarNivelDesactivado(nivel)
    }

    @Override
    public Level activarNivel(FloorNumber piso) {
        Level level = obtenerOFallar(piso);
        level.activar();
        return nivelRepository.save(level);
        // TODO Task 2: notificarNivelActivado(nivel)
    }

    @Override
    @Transactional(readOnly = true)
    public List<Level> consultarEstadoNiveles() {
        return nivelRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Level consultarEstadoNivel(FloorNumber piso) {
        return obtenerOFallar(piso);
    }

    // ── Helper privado ────────────────────────────────────────────────────────

    private Level obtenerOFallar(FloorNumber piso) {
        return nivelRepository.findByNumeroPiso(piso)
                .orElseThrow(() -> new LevelNotFoundException(piso));
    }
}
