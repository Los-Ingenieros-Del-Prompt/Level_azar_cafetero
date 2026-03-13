package com.aguardientes.azarcafetero.level_service.domain.port.in;

import com.aguardientes.azarcafetero.level_service.domain.model.Level;
import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;

import java.util.List;

/**
 * Puerto de ENTRADA — define qué puede hacer el mundo exterior con los niveles.
 * El controller REST depende de esta interfaz, no del service concreto.
 *
 * Task 1: expone activar, desactivar y consultar.
 * Task 2 (próxima): el service que lo implemente también llamará al WebSocket.
 */
public interface LevelAvailableUseCase {

    /** Desactiva el nivel → estado MANTENIMIENTO. Solo ADMIN. */
    Level desactivarNivel(FloorNumber piso);

    /** Activa el nivel → estado ACTIVO. Solo ADMIN. */
    Level activarNivel(FloorNumber piso);

    /** Estado de todos los niveles. Lo usa el lobby para pintar los pisos. */
    List<Level> consultarEstadoNiveles();

    /** Estado de un nivel específico. */
    Level consultarEstadoNivel(FloorNumber piso);
}
