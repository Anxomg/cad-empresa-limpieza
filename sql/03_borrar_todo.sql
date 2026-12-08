-- =====================================================================
-- Borra todo el esquema de la empresa de limpieza (IRREVERSIBLE).
-- DROP hace commit automático. Úsalo solo para reiniciar la base de desarrollo.
-- Requiere Oracle 23ai (IF EXISTS).
-- =====================================================================

DROP TABLE IF EXISTS clientes CASCADE CONSTRAINTS PURGE;
DROP SEQUENCE IF EXISTS SecuenciaCliente;
