-- Add device_id column to punto_emision table
ALTER TABLE punto_emision
ADD COLUMN device_id VARCHAR(100) NOT NULL DEFAULT 'default';

-- Drop old unique constraint and create new one including device_id
ALTER TABLE punto_emision
DROP CONSTRAINT IF EXISTS punto_emision_empresa_id_establecimiento_punto_emision_key;

ALTER TABLE punto_emision ADD CONSTRAINT punto_emision_empresa_establecimiento_pe_device_key UNIQUE (
    empresa_id,
    establecimiento,
    punto_emision,
    device_id
);