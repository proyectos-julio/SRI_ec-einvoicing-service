-- V5: Populate SRI environment URLs with defaults for all empresas
-- This ensures every empresa has the correct SRI SOAP endpoints
-- configured for both TEST (celcer) and PRODUCTION (cel) environments.
-- Update existing empresas that have NULL SRI URLs
UPDATE empresa
SET
    sri_reception_url_test = 'https://celcer.sri.gob.ec/comprobantes-electronicos-ws/RecepcionComprobantesOffline?wsdl'
WHERE
    sri_reception_url_test IS NULL
    OR sri_reception_url_test = '';

UPDATE empresa
SET
    sri_authorization_url_test = 'https://celcer.sri.gob.ec/comprobantes-electronicos-ws/AutorizacionComprobantesOffline?wsdl'
WHERE
    sri_authorization_url_test IS NULL
    OR sri_authorization_url_test = '';

UPDATE empresa
SET
    sri_reception_url_prod = 'https://cel.sri.gob.ec/comprobantes-electronicos-ws/RecepcionComprobantesOffline?wsdl'
WHERE
    sri_reception_url_prod IS NULL
    OR sri_reception_url_prod = '';

UPDATE empresa
SET
    sri_authorization_url_prod = 'https://cel.sri.gob.ec/comprobantes-electronicos-ws/AutorizacionComprobantesOffline?wsdl'
WHERE
    sri_authorization_url_prod IS NULL
    OR sri_authorization_url_prod = '';

-- Set default values for future inserts
ALTER TABLE empresa
ALTER COLUMN sri_reception_url_test
SET DEFAULT 'https://celcer.sri.gob.ec/comprobantes-electronicos-ws/RecepcionComprobantesOffline?wsdl';

ALTER TABLE empresa
ALTER COLUMN sri_authorization_url_test
SET DEFAULT 'https://celcer.sri.gob.ec/comprobantes-electronicos-ws/AutorizacionComprobantesOffline?wsdl';

ALTER TABLE empresa
ALTER COLUMN sri_reception_url_prod
SET DEFAULT 'https://cel.sri.gob.ec/comprobantes-electronicos-ws/RecepcionComprobantesOffline?wsdl';

ALTER TABLE empresa
ALTER COLUMN sri_authorization_url_prod
SET DEFAULT 'https://cel.sri.gob.ec/comprobantes-electronicos-ws/AutorizacionComprobantesOffline?wsdl';