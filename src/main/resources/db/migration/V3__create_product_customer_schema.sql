-- =====================================================================
-- V3: Esquema para Clientes, Productos y Precios Personalizados
-- Database: sri_fact_empresas
-- =====================================================================
-- =====================================================================
-- TABLA: cliente
-- Almacena el directorio de clientes por empresa
-- =====================================================================
CREATE TABLE cliente (
    id BIGSERIAL PRIMARY KEY,
    empresa_id BIGINT NOT NULL REFERENCES empresa (id) ON DELETE CASCADE,
    tipo_identificacion VARCHAR(2) NOT NULL, -- 04=RUC, 05=CEDULA, 06=PASAPORTE, 07=CONSUMIDOR FINAL, 08=IDENTIFICACION DEL EXTERIOR
    identificacion VARCHAR(20) NOT NULL,
    razon_social VARCHAR(300) NOT NULL,
    direccion VARCHAR(300),
    telefono VARCHAR(50),
    email VARCHAR(300),
    obligado_contabilidad BOOLEAN NOT NULL DEFAULT FALSE,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW (),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW (),
    UNIQUE (empresa_id, identificacion)
);

CREATE INDEX idx_cliente_empresa ON cliente (empresa_id);

CREATE INDEX idx_cliente_identificacion ON cliente (identificacion);

-- =====================================================================
-- TABLA: producto
-- Almacena el catálogo de productos/servicios por empresa
-- =====================================================================
CREATE TABLE producto (
    id BIGSERIAL PRIMARY KEY,
    empresa_id BIGINT NOT NULL REFERENCES empresa (id) ON DELETE CASCADE,
    codigo_principal VARCHAR(50) NOT NULL,
    codigo_auxiliar VARCHAR(50),
    nombre VARCHAR(300) NOT NULL,
    precio_unitario NUMERIC(14, 6) NOT NULL, -- Precio Base
    tipo_producto VARCHAR(20) DEFAULT 'BIEN', -- BIEN o SERVICIO
    codigo_porcentaje_iva VARCHAR(5) NOT NULL DEFAULT '2', -- '0'=0%, '2'=12%, '4'=15%, '6'=No Objeto, '7'=Exento
    tarifa_iva NUMERIC(6, 2) NOT NULL DEFAULT 12.00,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW (),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW (),
    UNIQUE (empresa_id, codigo_principal)
);

CREATE INDEX idx_producto_empresa ON producto (empresa_id);

CREATE INDEX idx_producto_codigo ON producto (empresa_id, codigo_principal);

-- =====================================================================
-- TABLA: cliente_precio_producto
-- Almacena listas de precios personalizadas por producto y cliente
-- =====================================================================
CREATE TABLE cliente_precio_producto (
    id BIGSERIAL PRIMARY KEY,
    cliente_id BIGINT NOT NULL REFERENCES cliente (id) ON DELETE CASCADE,
    producto_id BIGINT NOT NULL REFERENCES producto (id) ON DELETE CASCADE,
    precio NUMERIC(14, 6) NOT NULL, -- Precio especial para este cliente
    created_at TIMESTAMP NOT NULL DEFAULT NOW (),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW (),
    UNIQUE (cliente_id, producto_id)
);

CREATE INDEX idx_precio_cliente ON cliente_precio_producto (cliente_id);

CREATE INDEX idx_precio_producto ON cliente_precio_producto (producto_id);