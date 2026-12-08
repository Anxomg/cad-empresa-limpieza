-- =====================================================================
-- Datos de prueba para CLIENTES (solo desarrollo, no usar en producción)
-- =====================================================================

INSERT INTO clientes (cliente_id, nombre, nif, telefono, email, tipo_cliente, activo)
VALUES (SecuenciaCliente.nextval, 'Ana Pérez López', '12345678Z', '600123456', 'ana.perez@example.com', 'PARTICULAR', TRUE);

INSERT INTO clientes (cliente_id, nombre, nif, telefono, email, tipo_cliente, activo)
VALUES (SecuenciaCliente.nextval, 'Oficinas Centro S.L.', 'B12345678', '981123456', 'contacto@oficinascentro.example', 'EMPRESA', TRUE);

INSERT INTO clientes (cliente_id, nombre, nif, telefono, email, tipo_cliente, activo)
VALUES (SecuenciaCliente.nextval, 'Luis Gómez Ruiz', '87654321X', NULL, NULL, 'PARTICULAR', FALSE);

-- ---------------------------------------------------------------------
-- Empleados y servicios
-- ---------------------------------------------------------------------
INSERT INTO empleados (empleado_id, nombre, dni, telefono, email)
VALUES (SecuenciaEmpleado.nextval, 'Marta Silva Vidal', '11223344A', '611111111', 'marta.silva@limpieza.example');
INSERT INTO empleados (empleado_id, nombre, dni, telefono, email)
VALUES (SecuenciaEmpleado.nextval, 'Carlos Rey Souto', '55667788B', '622222222', 'carlos.rey@limpieza.example');

INSERT INTO servicios (servicio_id, nombre, descripcion, precio_hora)
VALUES (SecuenciaServicio.nextval, 'Limpieza de oficinas', 'Limpieza general de puestos y zonas comunes', 18.50);
INSERT INTO servicios (servicio_id, nombre, descripcion, precio_hora)
VALUES (SecuenciaServicio.nextval, 'Limpieza de cristales', 'Cristales interiores y exteriores', 22.00);
INSERT INTO servicios (servicio_id, nombre, descripcion, precio_hora)
VALUES (SecuenciaServicio.nextval, 'Limpieza fin de obra', 'Retirada de restos y limpieza a fondo', 28.00);

-- ---------------------------------------------------------------------
-- Direcciones y contrato
-- ---------------------------------------------------------------------
INSERT INTO direcciones (direccion_id, cliente_id, calle, ciudad, cp)
VALUES (SecuenciaDireccion.nextval, (SELECT cliente_id FROM clientes WHERE nif = '12345678Z'), 'Calle Mayor 12', 'A Coruña', '15001');
INSERT INTO direcciones (direccion_id, cliente_id, calle, ciudad, cp, observaciones)
VALUES (SecuenciaDireccion.nextval, (SELECT cliente_id FROM clientes WHERE nif = 'B12345678'), 'Avenida de la Marina 5', 'Vigo', '36201', 'Llaves en recepción');
INSERT INTO direcciones (direccion_id, cliente_id, calle, ciudad, cp)
VALUES (SecuenciaDireccion.nextval, (SELECT cliente_id FROM clientes WHERE nif = 'B12345678'), 'Rúa do Pino 8', 'Santiago de Compostela', '15705');

INSERT INTO contratos (contrato_id, cliente_id, direccion_id, fecha_inicio)
VALUES (SecuenciaContrato.nextval,
        (SELECT cliente_id FROM clientes WHERE nif = 'B12345678'),
        (SELECT direccion_id FROM direcciones WHERE calle = 'Avenida de la Marina 5'),
        DATE '2026-12-01');

-- ---------------------------------------------------------------------
-- Trabajos y asignación de empleados (currval = id recién insertado)
-- ---------------------------------------------------------------------
INSERT INTO trabajos (trabajo_id, direccion_id, servicio_id, fecha_inicio, fecha_fin, estado)
VALUES (SecuenciaTrabajo.nextval,
        (SELECT direccion_id FROM direcciones WHERE calle = 'Avenida de la Marina 5'),
        (SELECT servicio_id FROM servicios WHERE nombre = 'Limpieza de oficinas'),
        TIMESTAMP '2026-12-02 07:00:00', TIMESTAMP '2026-12-02 10:00:00', 'HECHO');
INSERT INTO trabajo_empleado (trabajo_id, empleado_id, horas)
VALUES (SecuenciaTrabajo.currval, (SELECT empleado_id FROM empleados WHERE dni = '11223344A'), 3);
INSERT INTO trabajo_empleado (trabajo_id, empleado_id, horas)
VALUES (SecuenciaTrabajo.currval, (SELECT empleado_id FROM empleados WHERE dni = '55667788B'), 3);

INSERT INTO trabajos (trabajo_id, direccion_id, servicio_id, fecha_inicio, estado, observaciones)
VALUES (SecuenciaTrabajo.nextval,
        (SELECT direccion_id FROM direcciones WHERE calle = 'Calle Mayor 12'),
        (SELECT servicio_id FROM servicios WHERE nombre = 'Limpieza de cristales'),
        TIMESTAMP '2026-12-15 09:00:00', 'PENDIENTE', 'Traer escalera');
INSERT INTO trabajo_empleado (trabajo_id, empleado_id, horas)
VALUES (SecuenciaTrabajo.currval, (SELECT empleado_id FROM empleados WHERE dni = '55667788B'), 2);

-- ---------------------------------------------------------------------
-- Facturas
-- ---------------------------------------------------------------------
INSERT INTO facturas (factura_id, cliente_id, fecha_emision, total, pagada)
VALUES (SecuenciaFactura.nextval, (SELECT cliente_id FROM clientes WHERE nif = 'B12345678'), DATE '2026-12-05', 111.00, TRUE);
INSERT INTO facturas (factura_id, cliente_id, total)
VALUES (SecuenciaFactura.nextval, (SELECT cliente_id FROM clientes WHERE nif = '12345678Z'), 44.00);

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
