package com.aguardientes.azarcafetero.level_service.infrastructure.config;

import com.aguardientes.azarcafetero.level_service.domain.exception.LevelNotFoundException;
import com.aguardientes.azarcafetero.level_service.domain.exception.LevelActiveException;
import com.aguardientes.azarcafetero.level_service.domain.exception.LevelInactiveException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

/**
 * Convierte excepciones de dominio en respuestas HTTP limpias.
 *
 * NivelNoEncontradoException  → 404 Not Found
 * NivelYaActivo/Inactivo      → 409 Conflict
 * Cualquier otra              → 500 Internal Server Error
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LevelNotFoundException.class)
    public ProblemDetail handleNoEncontrado(LevelNotFoundException ex) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Nivel no encontrado");
        problem.setProperty("timestamp", LocalDateTime.now());
        return problem;
    }

    @ExceptionHandler({ LevelActiveException.class, LevelInactiveException.class })
    public ProblemDetail handleConflictoEstado(RuntimeException ex) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        problem.setTitle("Conflicto de estado");
        problem.setProperty("timestamp", LocalDateTime.now());
        return problem;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGeneral(Exception ex) {
        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR, "Error interno del servidor");
        problem.setTitle("Error inesperado");
        problem.setProperty("timestamp", LocalDateTime.now());
        return problem;
    }
}
