-- =====================================================================
-- V1: Schema inicial - Sistema multi-empresa SRI Facturación Electrónica
-- Database: sri_fact_empresas
-- =====================================================================

-- =====================================================================
-- TABLA: empresa
-- Almacena datos de configuración de cada empresa emisora
-- =====================================================================
CREATE TABLE empresa (
    id              BIGSERIAL PRIMARY KEY,
    ruc             VARCHAR(13) NOT NULL UNIQUE,
    razon_social    VARCHAR(300) NOT NULL,
    nombre_comercial VARCHAR(300),
    direccion_matriz VARCHAR(300) NOT NULL,
    ambiente        VARCHAR(20) NOT NULL DEFAULT 'TEST',  -- TEST / PRODUCTION
    contribuyente_especial VARCHAR(20),
    numero_agente_retencion VARCHAR(20),
    obligado_contabilidad BOOLEAN NOT NULL DEFAULT TRUE,
    regimen         VARCHAR(20) NOT NULL DEFAULT 'REGULAR', -- REGULAR / RIMPE
    sri_reception_url_test   VARCHAR(500),
    sri_reception_url_prod   VARCHAR(500),
    sri_authorization_url_test VARCHAR(500),
    sri_authorization_url_prod VARCHAR(500),
    activo          BOOLEAN NOT NULL DEFAULT TRUE,
    created_at      TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_empresa_ruc ON empresa (ruc);
CREATE INDEX idx_empresa_activo ON empresa (activo);

-- =====================================================================
-- TABLA: certificado_digital
-- Almacena certificado P12, password y metadatos por empresa
-- =====================================================================
CREATE TABLE certificado_digital (
    id              BIGSERIAL PRIMARY KEY,
    empresa_id      BIGINT NOT NULL REFERENCES empresa(id) ON DELETE CASCADE,
    nombre_alias    VARCHAR(200) NOT NULL,
    certificado_p12 BYTEA NOT NULL,
    password_cifrado VARCHAR(500) NOT NULL,
    key_alias       VARCHAR(200),
    fecha_emision   DATE,
    fecha_expiracion DATE,
    activo          BOOLEAN NOT NULL DEFAULT TRUE,
    created_at      TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_certificado_empresa ON certificado_digital (empresa_id);
CREATE INDEX idx_certificado_activo ON certificado_digital (empresa_id, activo);

-- =====================================================================
-- TABLA: punto_emision
-- Establecimientos y puntos de emisión por empresa
-- =====================================================================
CREATE TABLE punto_emision (
    id              BIGSERIAL PRIMARY KEY,
    empresa_id      BIGINT NOT NULL REFERENCES empresa(id) ON DELETE CASCADE,
    establecimiento VARCHAR(3) NOT NULL,  -- e.g. "001"
    punto_emision   VARCHAR(3) NOT NULL,  -- e.g. "001"
    direccion_emision VARCHAR(300),
    secuenciales    JSONB DEFAULT '{}',   -- {"01": 1, "04": 1, "05": 1, "07": 1, "03": 1}
    activo          BOOLEAN NOT NULL DEFAULT TRUE,
    created_at      TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP NOT NULL DEFAULT NOW(),
    UNIQUE (empresa_id, establecimiento, punto_emision)
);

CREATE INDEX idx_punto_emision_empresa ON punto_emision (empresa_id);

-- =====================================================================
-- TABLA: documento_electronico
-- Cabecera de todos los tipos de documentos electrónicos SRI
-- =====================================================================
CREATE TABLE documento_electronico (
    id              BIGSERIAL PRIMARY KEY,
    empresa_id      BIGINT NOT NULL REFERENCES empresa(id) ON DELETE RESTRICT,
    punto_emision_id BIGINT REFERENCES punto_emision(id),
    tipo_documento  VARCHAR(2) NOT NULL,  -- 01, 03, 04, 05, 07
    clave_acceso    VARCHAR(49) UNIQUE,
    numero_autorizacion VARCHAR(49),
    fecha_autorizacion TIMESTAMP,
    estado          VARCHAR(20) NOT NULL DEFAULT 'GENERADO',
    -- GENERADO, FIRMADO, ENVIADO, AUTORIZADO, RECHAZADO, NO_AUTORIZADO, ERROR
    secuencial      VARCHAR(9) NOT NULL,
    fecha_emision   DATE NOT NULL,

    -- Receptor / Sujeto
    ruc_receptor    VARCHAR(20),
    razon_social_receptor VARCHAR(300),
    tipo_identificacion_receptor VARCHAR(2),
    email_receptor  VARCHAR(300),

    -- Totales
    subtotal_sin_impuestos NUMERIC(14,2),
    total_descuento NUMERIC(14,2),
    importe_total   NUMERIC(14,2),

    -- Para Notas de Crédito/Débito (documento modificado)
    doc_modificado_tipo   VARCHAR(2),
    doc_modificado_numero VARCHAR(30),
    doc_modificado_fecha  DATE,
    motivo          VARCHAR(300),

    -- Para Retenciones
    periodo_fiscal  VARCHAR(7),  -- MM/yyyy

    -- Información adicional (flexible)
    info_adicional  JSONB DEFAULT '{}',

    -- Ambiente
    ambiente_produccion BOOLEAN NOT NULL DEFAULT FALSE,

    created_at      TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_doc_empresa ON documento_electronico (empresa_id);
CREATE INDEX idx_doc_clave_acceso ON documento_electronico (clave_acceso);
CREATE INDEX idx_doc_estado ON documento_electronico (estado);
CREATE INDEX idx_doc_tipo ON documento_electronico (tipo_documento);
CREATE INDEX idx_doc_fecha ON documento_electronico (fecha_emision);
CREATE INDEX idx_doc_ruc_receptor ON documento_electronico (ruc_receptor);
CREATE INDEX idx_doc_empresa_tipo_estado ON documento_electronico (empresa_id, tipo_documento, estado);

-- =====================================================================
-- TABLA: documento_detalle
-- Líneas de detalle de cada documento
-- =====================================================================
CREATE TABLE documento_detalle (
    id              BIGSERIAL PRIMARY KEY,
    documento_id    BIGINT NOT NULL REFERENCES documento_electronico(id) ON DELETE CASCADE,
    codigo_principal VARCHAR(50),
    codigo_auxiliar  VARCHAR(50),
    descripcion     VARCHAR(500) NOT NULL,
    cantidad        NUMERIC(14,6) NOT NULL,
    precio_unitario NUMERIC(14,6) NOT NULL,
    descuento       NUMERIC(14,2) DEFAULT 0,
    total_sin_impuesto NUMERIC(14,2) NOT NULL,
    impuestos_linea JSONB DEFAULT '[]'
);

CREATE INDEX idx_detalle_documento ON documento_detalle (documento_id);

-- =====================================================================
-- TABLA: documento_impuesto
-- Totales de impuestos por documento
-- =====================================================================
CREATE TABLE documento_impuesto (
    id              BIGSERIAL PRIMARY KEY,
    documento_id    BIGINT NOT NULL REFERENCES documento_electronico(id) ON DELETE CASCADE,
    codigo_impuesto VARCHAR(5) NOT NULL,    -- 2=IVA, 3=ICE, 5=IRBPNR
    codigo_porcentaje VARCHAR(5) NOT NULL,  -- 0,2,3,4,5,6,7,8,10
    tarifa          NUMERIC(6,2) NOT NULL,
    base_imponible  NUMERIC(14,2) NOT NULL,
    valor_impuesto  NUMERIC(14,2) NOT NULL
);

CREATE INDEX idx_impuesto_documento ON documento_impuesto (documento_id);

-- =====================================================================
-- TABLA: documento_pago
-- Formas de pago del documento
-- =====================================================================
CREATE TABLE documento_pago (
    id              BIGSERIAL PRIMARY KEY,
    documento_id    BIGINT NOT NULL REFERENCES documento_electronico(id) ON DELETE CASCADE,
    forma_pago      VARCHAR(5) NOT NULL,
    monto           NUMERIC(14,2) NOT NULL,
    plazo_dias      INT DEFAULT 0,
    unidad_tiempo   VARCHAR(20) DEFAULT 'dias'
);

CREATE INDEX idx_pago_documento ON documento_pago (documento_id);

-- =====================================================================
-- TABLA: documento_archivo
-- Almacena XML generado, firmado, autorización y PDF RIDE
-- =====================================================================
CREATE TABLE documento_archivo (
    id              BIGSERIAL PRIMARY KEY,
    documento_id    BIGINT NOT NULL REFERENCES documento_electronico(id) ON DELETE CASCADE,
    xml_generado    XML,
    xml_firmado     XML,
    xml_autorizacion XML,
    pdf_ride        BYTEA,
    created_at      TIMESTAMP NOT NULL DEFAULT NOW(),
    UNIQUE (documento_id)
);

CREATE INDEX idx_archivo_documento ON documento_archivo (documento_id);

-- =====================================================================
-- TABLA: sri_error_log
-- Registro de errores del SRI con tipos JSON/XML nativos
-- =====================================================================
CREATE TABLE sri_error_log (
    id              BIGSERIAL PRIMARY KEY,
    documento_id    BIGINT REFERENCES documento_electronico(id) ON DELETE SET NULL,
    tipo_error      VARCHAR(30) NOT NULL,
    -- RECEPCION, AUTORIZACION, FIRMA, GENERACION, VALIDACION
    codigo_error    VARCHAR(30),
    mensaje_error   TEXT,
    detalle_error   JSONB,
    respuesta_sri_xml XML,
    created_at      TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_error_documento ON sri_error_log (documento_id);
CREATE INDEX idx_error_tipo ON sri_error_log (tipo_error);
CREATE INDEX idx_error_fecha ON sri_error_log (created_at);

-- =====================================================================
-- TABLA: sri_proceso_log
-- Auditoría de cada paso del proceso de facturación electrónica
-- =====================================================================
CREATE TABLE sri_proceso_log (
    id              BIGSERIAL PRIMARY KEY,
    documento_id    BIGINT REFERENCES documento_electronico(id) ON DELETE SET NULL,
    accion          VARCHAR(30) NOT NULL,
    -- GENERAR_XML, FIRMAR, ENVIAR, AUTORIZAR, CONSULTAR, CANCELAR
    resultado       VARCHAR(10) NOT NULL,  -- OK, ERROR
    request_data    JSONB,
    response_data   JSONB,
    duracion_ms     INT,
    created_at      TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_proceso_documento ON sri_proceso_log (documento_id);
CREATE INDEX idx_proceso_accion ON sri_proceso_log (accion);
CREATE INDEX idx_proceso_fecha ON sri_proceso_log (created_at);
