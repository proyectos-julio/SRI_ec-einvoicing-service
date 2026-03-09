-- =====================================================================
-- V8: Tabla tipo_identificacion - Tipos de identificación SRI
-- Almacena reglas de validación por tipo de documento
-- =====================================================================
CREATE TABLE tipo_identificacion (
    id BIGSERIAL PRIMARY KEY,
    codigo_sri VARCHAR(2) NOT NULL UNIQUE, -- Código SRI: 04,05,06,07,08
    descripcion VARCHAR(100) NOT NULL,
    patron_regex VARCHAR(100) NOT NULL, -- Regex de validación
    longitud_min INT NOT NULL DEFAULT 1,
    longitud_max INT NOT NULL DEFAULT 20,
    solo_numeros BOOLEAN NOT NULL DEFAULT FALSE,
    valor_fijo VARCHAR(20), -- Valor fijo (ej: 9999999999999 para consumidor final)
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW ()
);

INSERT INTO
    tipo_identificacion (
        codigo_sri,
        descripcion,
        patron_regex,
        longitud_min,
        longitud_max,
        solo_numeros,
        valor_fijo
    )
VALUES
    ('04', 'RUC', '^[0-9]{13}$', 13, 13, TRUE, NULL),
    ('05', 'Cédula', '^[0-9]{10}$', 10, 10, TRUE, NULL),
    (
        '06',
        'Pasaporte',
        '^[A-Za-z0-9]{3,20}$',
        3,
        20,
        FALSE,
        NULL
    ),
    (
        '07',
        'Consumidor Final',
        '^9{13}$',
        13,
        13,
        TRUE,
        '9999999999999'
    ),
    (
        '08',
        'Id. del Exterior',
        '^[A-Za-z0-9]{3,20}$',
        3,
        20,
        FALSE,
        NULL
    );