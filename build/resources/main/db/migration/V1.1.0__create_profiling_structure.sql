-- Create schema
CREATE SCHEMA IF NOT EXISTS user_perfil;

-- Granular permissions table
CREATE TABLE IF NOT EXISTS user_perfil.opcion (
    id SERIAL PRIMARY KEY,
    codigo VARCHAR(100) NOT NULL UNIQUE, -- e.g., 'factura:crear'
    descripcion VARCHAR(255),
    activo BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Roles table
CREATE TABLE IF NOT EXISTS user_perfil.perfil (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE, -- e.g., 'admin_empresa', 'vendedor'
    descripcion VARCHAR(255),
    activo BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Many-to-many: Roles and Permissions
CREATE TABLE IF NOT EXISTS user_perfil.perfil_opcion (
    perfil_id INTEGER REFERENCES user_perfil.perfil (id),
    opcion_id INTEGER REFERENCES user_perfil.opcion (id),
    PRIMARY KEY (perfil_id, opcion_id)
);

-- multi-company mapping: User + Company + Role
CREATE TABLE IF NOT EXISTS user_perfil.usuario_empresa_perfil (
    id SERIAL PRIMARY KEY,
    user_id UUID NOT NULL, -- Keycloak sub
    empresa_id BIGINT NOT NULL REFERENCES public.empresa (id),
    perfil_id INTEGER NOT NULL REFERENCES user_perfil.perfil (id),
    activo BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (user_id, empresa_id)
);

-- Add some initial data
INSERT INTO
    user_perfil.opcion (codigo, descripcion)
VALUES
    ('factura:listar', 'Listar facturas'),
    ('factura:crear', 'Crear facturas'),
    ('producto:listar', 'Listar productos'),
    ('cliente:crear', 'Crear clientes'),
    (
        'config:certificado',
        'Configurar certificado digital'
    ) ON CONFLICT (codigo) DO NOTHING;

INSERT INTO
    user_perfil.perfil (nombre, descripcion)
VALUES
    ('admin_empresa', 'Administrador de Empresa'),
    ('vendedor', 'Vendedor') ON CONFLICT (nombre) DO NOTHING;

-- Assign permissions to 'admin_empresa'
INSERT INTO
    user_perfil.perfil_opcion (perfil_id, opcion_id)
SELECT
    p.id,
    o.id
FROM
    user_perfil.perfil p,
    user_perfil.opcion o
WHERE
    p.nombre = 'admin_empresa' ON CONFLICT DO NOTHING;

-- Assign permissions to 'vendedor' (limited)
INSERT INTO
    user_perfil.perfil_opcion (perfil_id, opcion_id)
SELECT
    p.id,
    o.id
FROM
    user_perfil.perfil p,
    user_perfil.opcion o
WHERE
    p.nombre = 'vendedor'
    AND o.codigo IN (
        'factura:listar',
        'factura:crear',
        'producto:listar'
    ) ON CONFLICT DO NOTHING;