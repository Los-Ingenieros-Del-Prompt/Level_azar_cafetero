package com.aguardientes.azarcafetero.level_service.infrastructure.adapter.in.rest;

import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;
import com.aguardientes.azarcafetero.level_service.domain.port.in.LevelAvailableUseCase;
import com.aguardientes.azarcafetero.level_service.infrastructure.adapter.in.rest.dto.LevelResponseDTO;
import com.aguardientes.azarcafetero.level_service.infrastructure.adapter.in.rest.mapper.LevelRestMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Niveles", description = "Control de disponibilidad de pisos del casino")
@SecurityRequirement(name = "Bearer Token")
@RestController
@RequestMapping("/api/niveles")
public class LevelController {

    private final LevelAvailableUseCase useCase;
    private final LevelRestMapper mapper;

    public LevelController(LevelAvailableUseCase useCase, LevelRestMapper mapper) {
        this.useCase = useCase;
        this.mapper  = mapper;
    }

    @Operation(summary = "Consultar todos los niveles",
            description = "Retorna el estado actual de todos los pisos. Accesible por jugadores y admin.")
    @ApiResponse(responseCode = "200", description = "Lista de niveles retornada correctamente")
    @GetMapping
    public ResponseEntity<List<LevelResponseDTO>> consultarTodos() {
        return ResponseEntity.ok(mapper.toDTOList(useCase.consultarEstadoNiveles()));
    }

    @Operation(summary = "Consultar un nivel por piso",
            description = "Retorna el estado de un piso específico. Valores válidos: PISO_1, PISO_2")
    @ApiResponse(responseCode = "200", description = "Nivel encontrado")
    @ApiResponse(responseCode = "404", description = "Piso no encontrado")
    @GetMapping("/{piso}")
    public ResponseEntity<LevelResponseDTO> consultarUno(@PathVariable FloorNumber piso) {
        return ResponseEntity.ok(mapper.toDTO(useCase.consultarEstadoNivel(piso)));
    }

    @Operation(summary = "Desactivar un piso",
            description = "Pone el piso en MANTENIMIENTO. Solo ADMIN. Task 2 agregará notificación WebSocket.")
    @ApiResponse(responseCode = "200", description = "Piso desactivado correctamente")
    @ApiResponse(responseCode = "401", description = "Sin token o token inválido")
    @ApiResponse(responseCode = "403", description = "No tiene rol ADMIN")
    @ApiResponse(responseCode = "409", description = "El piso ya está en MANTENIMIENTO")
    @PatchMapping("/{piso}/desactivar")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<LevelResponseDTO> desactivar(@PathVariable FloorNumber piso) {
        return ResponseEntity.ok(mapper.toDTO(useCase.desactivarNivel(piso)));
    }

    @Operation(summary = "Activar un piso",
            description = "Reactiva un piso en MANTENIMIENTO. Solo ADMIN. Task 2 agregará notificación WebSocket.")
    @ApiResponse(responseCode = "200", description = "Piso activado correctamente")
    @ApiResponse(responseCode = "401", description = "Sin token o token inválido")
    @ApiResponse(responseCode = "403", description = "No tiene rol ADMIN")
    @ApiResponse(responseCode = "409", description = "El piso ya está ACTIVO")
    @PatchMapping("/{piso}/activar")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<LevelResponseDTO> activar(@PathVariable FloorNumber piso) {
        return ResponseEntity.ok(mapper.toDTO(useCase.activarNivel(piso)));
    }
}