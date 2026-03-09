-- Añadir campos email y telefono a la tabla empresa
ALTER TABLE empresa
ADD COLUMN email VARCHAR(300);

ALTER TABLE empresa
ADD COLUMN telefono VARCHAR(50);