-- V6: Create conf_sri table and migrate SRI URLs out of empresa
-- This table stores SRI environment configuration (TEST / PRODUCTION)
-- and is referenced by empresa.ambiente
-- 1. Create the conf_sri table
CREATE TABLE conf_sri (
    id BIGSERIAL PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL UNIQUE, -- 'TEST' or 'PRODUCTION' (matches empresa.ambiente)
    descripcion VARCHAR(100),
    reception_url VARCHAR(500) NOT NULL,
    authorization_url VARCHAR(500) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW ()
);

-- 2. Insert the two official SRI environments
INSERT INTO
    conf_sri (
        codigo,
        descripcion,
        reception_url,
        authorization_url
    )
VALUES
    (
        '1',
        'Ambiente de Pruebas (TEST)',
        'https://celcer.sri.gob.ec/comprobantes-electronicos-ws/RecepcionComprobantesOffline?wsdl',
        'https://celcer.sri.gob.ec/comprobantes-electronicos-ws/AutorizacionComprobantesOffline?wsdl'
    ),
    (
        '2',
        'Ambiente de Producción',
        'https://cel.sri.gob.ec/comprobantes-electronicos-ws/RecepcionComprobantesOffline?wsdl',
        'https://cel.sri.gob.ec/comprobantes-electronicos-ws/AutorizacionComprobantesOffline?wsdl'
    );

-- Also insert text-based aliases for convenience
INSERT INTO
    conf_sri (
        codigo,
        descripcion,
        reception_url,
        authorization_url
    )
VALUES
    (
        'TEST',
        'Ambiente de Pruebas (alias texto)',
        'https://celcer.sri.gob.ec/comprobantes-electronicos-ws/RecepcionComprobantesOffline?wsdl',
        'https://celcer.sri.gob.ec/comprobantes-electronicos-ws/AutorizacionComprobantesOffline?wsdl'
    ),
    (
        'PRODUCTION',
        'Ambiente de Producción (alias texto)',
        'https://cel.sri.gob.ec/comprobantes-electronicos-ws/RecepcionComprobantesOffline?wsdl',
        'https://cel.sri.gob.ec/comprobantes-electronicos-ws/AutorizacionComprobantesOffline?wsdl'
    );

-- 3. Drop the SRI URL columns from empresa (no longer needed)
ALTER TABLE empresa
DROP COLUMN IF EXISTS sri_reception_url_test;

ALTER TABLE empresa
DROP COLUMN IF EXISTS sri_reception_url_prod;

ALTER TABLE empresa
DROP COLUMN IF EXISTS sri_authorization_url_test;

ALTER TABLE empresa
DROP COLUMN IF EXISTS sri_authorization_url_prod;