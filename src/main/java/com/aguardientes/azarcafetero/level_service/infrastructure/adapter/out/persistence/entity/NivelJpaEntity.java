package com.aguardientes.azarcafetero.level_service.infrastructure.adapter.out.persistence.entity;

import com.aguardientes.azarcafetero.level_service.domain.model.LevelState;
import com.aguardientes.azarcafetero.level_service.domain.model.FloorNumber;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidad JPA — tabla `niveles`.
 *
 * Esta clase es exclusiva de infraestructura.
 * El dominio NUNCA la ve ni la importa.
 */
@Entity
@Table(name = "niveles")
@Getter
@Setter
@NoArgsConstructor
public class NivelJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "numero_piso", nullable = false, unique = true)
    private FloorNumber floorNumber;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private LevelState estado;

    @Column(name = "ultima_actualizacion", nullable = false)
    private LocalDateTime ultimaActualizacion;

    public NivelJpaEntity(UUID id, FloorNumber floorNumber, String nombre,
                          LevelState estado, LocalDateTime ultimaActualizacion) {
        this.id                  = id;
        this.floorNumber = floorNumber;
        this.nombre              = nombre;
        this.estado              = estado;
        this.ultimaActualizacion = ultimaActualizacion;
    }
}
