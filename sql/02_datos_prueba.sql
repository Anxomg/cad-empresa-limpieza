-- =====================================================================
-- Datos de prueba para CLIENTES (solo desarrollo, no usar en producción)
-- =====================================================================

INSERT INTO clientes (cliente_id, nombre, nif, telefono, email, tipo_cliente, activo)
VALUES (SecuenciaCliente.nextval, 'Ana Pérez López', '12345678Z', '600123456', 'ana.perez@example.com', 'PARTICULAR', TRUE);

INSERT INTO clientes (cliente_id, nombre, nif, telefono, email, tipo_cliente, activo)
VALUES (SecuenciaCliente.nextval, 'Oficinas Centro S.L.', 'B12345678', '981123456', 'contacto@oficinascentro.example', 'EMPRESA', TRUE);

INSERT INTO clientes (cliente_id, nombre, nif, telefono, email, tipo_cliente, activo)
VALUES (SecuenciaCliente.nextval, 'Luis Gómez Ruiz', '87654321X', NULL, NULL, 'PARTICULAR', FALSE);

COMMIT;

-- ---------------------------------------------------------------------
-- Pruebas de errores (descomenta una a una para comprobar los códigos)
-- ---------------------------------------------------------------------
-- ORA-00001 (NIF duplicado):
-- INSERT INTO clientes (cliente_id, nombre, nif) VALUES (SecuenciaCliente.nextval, 'Repetido', '12345678Z');
-- ORA-02290 (tipo inválido):
-- INSERT INTO clientes (cliente_id, nombre, nif, tipo_cliente) VALUES (SecuenciaCliente.nextval, 'Prueba', '11111111A', 'OTRO');
-- ORA-01400 (nombre nulo):
-- INSERT INTO clientes (cliente_id, nombre, nif) VALUES (SecuenciaCliente.nextval, NULL, '22222222B');
