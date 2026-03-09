-- =====================================================================
-- V9: Add id_user column to punto_emision table
-- Stores the Keycloak user UUID for device-to-user binding
-- =====================================================================
ALTER TABLE punto_emision
ADD COLUMN id_user VARCHAR(100);

-- Create index for fast lookup by user_id
CREATE INDEX idx_punto_emision_id_user ON punto_emision (id_user);