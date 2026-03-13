-- ============================================================
-- MIGRACIÓN Task 1 — PBI 119: Control de Disponibilidad
-- Casino Virtual Colombiano — nivel-service
-- Ejecutar UNA sola vez antes de levantar el microservicio
-- ============================================================

CREATE TABLE IF NOT EXISTS niveles (
    id                   UUID         PRIMARY KEY DEFAULT gen_random_uuid(),
    numero_piso          VARCHAR(10)  NOT NULL UNIQUE,
    nombre               VARCHAR(100) NOT NULL,
    estado               VARCHAR(20)  NOT NULL DEFAULT 'ACTIVO',
    ultima_actualizacion TIMESTAMP    NOT NULL DEFAULT now(),

    CONSTRAINT chk_numero_piso CHECK (numero_piso IN ('PISO_1', 'PISO_2')),
    CONSTRAINT chk_estado       CHECK (estado      IN ('ACTIVO', 'MANTENIMIENTO'))
);

-- Datos iniciales: los dos pisos del casino arrancan ACTIVOS
INSERT INTO niveles (numero_piso, nombre, estado)
VALUES
    ('PISO_1', 'Parques', 'ACTIVO'),
    ('PISO_2', 'Brisca',  'ACTIVO')
ON CONFLICT (numero_piso) DO NOTHING;
