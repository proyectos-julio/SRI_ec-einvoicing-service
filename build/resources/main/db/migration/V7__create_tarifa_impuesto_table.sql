-- =====================================================================
-- V7: Tabla tarifa_impuesto - Códigos de porcentaje SRI parametrizables
-- Reemplaza los valores hardcodeados del enum VatRate.java
-- =====================================================================
CREATE TABLE tarifa_impuesto (
    id BIGSERIAL PRIMARY KEY,
    codigo_impuesto VARCHAR(5) NOT NULL, -- '2'=IVA, '3'=ICE, '5'=IRBPNR
    codigo_porcentaje INT NOT NULL, -- subtax_code del SRI
    descripcion VARCHAR(100), -- e.g. 'IVA 15%'
    tarifa NUMERIC(6, 2) NOT NULL, -- e.g. 15.00
    vigente BOOLEAN NOT NULL DEFAULT TRUE,
    fecha_inicio DATE, -- vigencia desde (NULL = siempre)
    fecha_fin DATE, -- vigencia hasta (NULL = sin fin)
    created_at TIMESTAMP NOT NULL DEFAULT NOW (),
    UNIQUE (codigo_impuesto, codigo_porcentaje)
);

-- Insertar tarifas IVA vigentes e históricas del SRI
INSERT INTO
    tarifa_impuesto (
        codigo_impuesto,
        codigo_porcentaje,
        descripcion,
        tarifa,
        vigente
    )
VALUES
    ('2', 4, 'IVA 15%', 15.00, TRUE),
    ('2', 5, 'IVA 5%', 5.00, TRUE),
    ('2', 0, 'IVA 0%', 0.00, TRUE),
    ('2', 6, 'IVA No Objeto de Impuesto', 0.00, TRUE),
    ('2', 7, 'IVA Exento', 0.00, TRUE),
    ('2', 8, 'IVA Diferenciado 8%', 8.00, TRUE),
    ('2', 10, 'IVA 13%', 13.00, TRUE),
    ('2', 2, 'IVA 12% (histórico)', 12.00, FALSE),
    ('2', 3, 'IVA 14% (histórico)', 14.00, FALSE);

-- Actualizar defaults de tabla producto: código porcentaje 4 = IVA 15%
ALTER TABLE producto
ALTER COLUMN codigo_porcentaje_iva
SET DEFAULT '4';

ALTER TABLE producto
ALTER COLUMN tarifa_iva
SET DEFAULT 15.00;