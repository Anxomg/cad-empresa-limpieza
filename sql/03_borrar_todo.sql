-- =====================================================================
-- Borra todo el esquema de la empresa de limpieza (IRREVERSIBLE).
-- DROP hace commit automático. Úsalo solo para reiniciar la base de desarrollo.
-- Requiere Oracle 23ai (IF EXISTS).
-- =====================================================================

-- Tablas: primero las que tienen FK (orden inverso al de creación)
DROP TABLE IF EXISTS trabajo_empleado CASCADE CONSTRAINTS PURGE;
DROP TABLE IF EXISTS facturas         CASCADE CONSTRAINTS PURGE;
DROP TABLE IF EXISTS trabajos         CASCADE CONSTRAINTS PURGE;
DROP TABLE IF EXISTS contratos        CASCADE CONSTRAINTS PURGE;
DROP TABLE IF EXISTS direcciones      CASCADE CONSTRAINTS PURGE;
DROP TABLE IF EXISTS servicios        CASCADE CONSTRAINTS PURGE;
DROP TABLE IF EXISTS empleados        CASCADE CONSTRAINTS PURGE;
DROP TABLE IF EXISTS clientes         CASCADE CONSTRAINTS PURGE;

-- Secuencias
DROP SEQUENCE IF EXISTS SecuenciaFactura;
DROP SEQUENCE IF EXISTS SecuenciaTrabajo;
DROP SEQUENCE IF EXISTS SecuenciaContrato;
DROP SEQUENCE IF EXISTS SecuenciaServicio;
DROP SEQUENCE IF EXISTS SecuenciaEmpleado;
DROP SEQUENCE IF EXISTS SecuenciaDireccion;
DROP SEQUENCE IF EXISTS SecuenciaCliente;
