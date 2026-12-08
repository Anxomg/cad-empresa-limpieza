-- =====================================================================
-- Empresa de limpieza · Esquema Oracle (requiere 23ai por el tipo BOOLEAN)
-- Ejecutar con el usuario del proyecto (no con SYS/SYSTEM).
-- =====================================================================

-- ---------------------------------------------------------------------
-- Secuencia para la clave primaria de clientes
-- (el CAD inserta con SecuenciaCliente.nextval)
-- ---------------------------------------------------------------------
CREATE SEQUENCE SecuenciaCliente
    START WITH 1
    INCREMENT BY 1
    NOCYCLE;

-- ---------------------------------------------------------------------
-- Tabla CLIENTES
-- ---------------------------------------------------------------------
CREATE TABLE clientes (
    cliente_id    NUMBER(10)     NOT NULL,
    nombre        VARCHAR2(100)  NOT NULL,
    nif           VARCHAR2(15)   NOT NULL,
    telefono      VARCHAR2(15),
    email         VARCHAR2(100),
    tipo_cliente  VARCHAR2(10)   DEFAULT 'PARTICULAR' NOT NULL,
    activo        BOOLEAN        DEFAULT TRUE NOT NULL,

    CONSTRAINT pk_cliente        PRIMARY KEY (cliente_id),
    CONSTRAINT uq_cliente_nif    UNIQUE (nif),
    CONSTRAINT uq_cliente_email  UNIQUE (email),
    CONSTRAINT ck_cliente_tipo   CHECK (tipo_cliente IN ('PARTICULAR', 'EMPRESA')),
    CONSTRAINT ck_cliente_nif    CHECK (REGEXP_LIKE(nif, '^[A-Za-z0-9]{9}$')),
    CONSTRAINT ck_cliente_tel    CHECK (REGEXP_LIKE(telefono, '^[0-9+ ]{9,15}$')),
    CONSTRAINT ck_cliente_email  CHECK (REGEXP_LIKE(email, '^[^@ ]+@[^@ ]+\.[^@ ]+$'))
);

-- Nombres de constraint usados por TraductorErrores (.contains):
--   UQ_CLIENTE_NIF, UQ_CLIENTE_EMAIL,
--   CK_CLIENTE_TIPO, CK_CLIENTE_NIF, CK_CLIENTE_TEL, CK_CLIENTE_EMAIL
-- Si los renombras aquí, cámbialos también en el traductor.

-- =====================================================================
-- Resto de tablas. Orden: primero las que no dependen de nadie
-- (empleados, servicios), después las que tienen FK.
-- Oracle no tiene ON DELETE RESTRICT: por defecto la FK ya impide borrar
-- al padre si tiene hijos (ORA-02292).
-- =====================================================================

CREATE SEQUENCE SecuenciaDireccion START WITH 1 INCREMENT BY 1 NOCYCLE;
CREATE SEQUENCE SecuenciaEmpleado  START WITH 1 INCREMENT BY 1 NOCYCLE;
CREATE SEQUENCE SecuenciaServicio  START WITH 1 INCREMENT BY 1 NOCYCLE;
CREATE SEQUENCE SecuenciaContrato  START WITH 1 INCREMENT BY 1 NOCYCLE;
CREATE SEQUENCE SecuenciaTrabajo   START WITH 1 INCREMENT BY 1 NOCYCLE;
CREATE SEQUENCE SecuenciaFactura   START WITH 1 INCREMENT BY 1 NOCYCLE;

-- ---------------------------------------------------------------------
-- EMPLEADOS
-- ---------------------------------------------------------------------
CREATE TABLE empleados (
    empleado_id  NUMBER(10)     NOT NULL,
    nombre       VARCHAR2(100)  NOT NULL,
    dni          VARCHAR2(9)    NOT NULL,
    telefono     VARCHAR2(15),
    email        VARCHAR2(100),
    fecha_alta   DATE           DEFAULT SYSDATE NOT NULL,
    activo       BOOLEAN        DEFAULT TRUE NOT NULL,

    CONSTRAINT pk_empleado        PRIMARY KEY (empleado_id),
    CONSTRAINT uq_empleado_dni    UNIQUE (dni),
    CONSTRAINT uq_empleado_email  UNIQUE (email),
    CONSTRAINT ck_empleado_dni    CHECK (REGEXP_LIKE(dni, '^[A-Za-z0-9]{9}$')),
    CONSTRAINT ck_empleado_tel    CHECK (REGEXP_LIKE(telefono, '^[0-9+ ]{9,15}$')),
    CONSTRAINT ck_empleado_email  CHECK (REGEXP_LIKE(email, '^[^@ ]+@[^@ ]+\.[^@ ]+$'))
);

-- ---------------------------------------------------------------------
-- SERVICIOS (catálogo)
-- ---------------------------------------------------------------------
CREATE TABLE servicios (
    servicio_id  NUMBER(10)     NOT NULL,
    nombre       VARCHAR2(100)  NOT NULL,
    descripcion  VARCHAR2(300),
    precio_hora  NUMBER(8,2)    NOT NULL,
    activo       BOOLEAN        DEFAULT TRUE NOT NULL,

    CONSTRAINT pk_servicio         PRIMARY KEY (servicio_id),
    CONSTRAINT uq_servicio_nombre  UNIQUE (nombre),
    CONSTRAINT ck_servicio_precio  CHECK (precio_hora > 0)
);

-- ---------------------------------------------------------------------
-- DIRECCIONES (un cliente puede tener varios locales)
-- ---------------------------------------------------------------------
CREATE TABLE direcciones (
    direccion_id   NUMBER(10)     NOT NULL,
    cliente_id     NUMBER(10)     NOT NULL,
    calle          VARCHAR2(150)  NOT NULL,
    ciudad         VARCHAR2(80)   NOT NULL,
    cp             VARCHAR2(5)    NOT NULL,   -- String: conserva el 0 inicial (01001)
    observaciones  VARCHAR2(300),

    CONSTRAINT pk_direccion          PRIMARY KEY (direccion_id),
    CONSTRAINT fk_direccion_cliente  FOREIGN KEY (cliente_id) REFERENCES clientes (cliente_id),
    CONSTRAINT ck_direccion_cp       CHECK (REGEXP_LIKE(cp, '^[0-9]{5}$'))
);
CREATE INDEX idx_direccion_cliente ON direcciones (cliente_id);

-- ---------------------------------------------------------------------
-- CONTRATOS
-- ---------------------------------------------------------------------
CREATE TABLE contratos (
    contrato_id   NUMBER(10)    NOT NULL,
    cliente_id    NUMBER(10)    NOT NULL,
    direccion_id  NUMBER(10)    NOT NULL,
    fecha_inicio  DATE          NOT NULL,
    fecha_fin     DATE,
    estado        VARCHAR2(10)  DEFAULT 'ACTIVO' NOT NULL,

    CONSTRAINT pk_contrato            PRIMARY KEY (contrato_id),
    CONSTRAINT fk_contrato_cliente    FOREIGN KEY (cliente_id)   REFERENCES clientes (cliente_id),
    CONSTRAINT fk_contrato_direccion  FOREIGN KEY (direccion_id) REFERENCES direcciones (direccion_id),
    CONSTRAINT ck_contrato_estado     CHECK (estado IN ('ACTIVO', 'FINALIZADO', 'CANCELADO')),
    CONSTRAINT ck_contrato_fechas     CHECK (fecha_fin IS NULL OR fecha_fin >= fecha_inicio)
);
CREATE INDEX idx_contrato_cliente   ON contratos (cliente_id);
CREATE INDEX idx_contrato_direccion ON contratos (direccion_id);

-- ---------------------------------------------------------------------
-- TRABAJOS
-- Oracle no tiene tipo TIME: inicio y fin son TIMESTAMP (fecha + hora).
-- ---------------------------------------------------------------------
CREATE TABLE trabajos (
    trabajo_id    NUMBER(10)    NOT NULL,
    direccion_id  NUMBER(10)    NOT NULL,
    servicio_id   NUMBER(10)    NOT NULL,
    fecha_inicio  TIMESTAMP     NOT NULL,
    fecha_fin     TIMESTAMP,
    estado        VARCHAR2(10)  DEFAULT 'PENDIENTE' NOT NULL,
    observaciones VARCHAR2(300),

    CONSTRAINT pk_trabajo            PRIMARY KEY (trabajo_id),
    CONSTRAINT fk_trabajo_direccion  FOREIGN KEY (direccion_id) REFERENCES direcciones (direccion_id),
    CONSTRAINT fk_trabajo_servicio   FOREIGN KEY (servicio_id)  REFERENCES servicios (servicio_id),
    CONSTRAINT ck_trabajo_estado     CHECK (estado IN ('PENDIENTE', 'EN_CURSO', 'HECHO', 'CANCELADO')),
    CONSTRAINT ck_trabajo_fechas     CHECK (fecha_fin IS NULL OR fecha_fin > fecha_inicio)
);
CREATE INDEX idx_trabajo_direccion ON trabajos (direccion_id);
CREATE INDEX idx_trabajo_servicio  ON trabajos (servicio_id);

-- ---------------------------------------------------------------------
-- TRABAJO_EMPLEADO (N:M entre trabajos y empleados, PK compuesta)
-- Si se borra el trabajo se borran sus asignaciones (ON DELETE CASCADE).
-- ---------------------------------------------------------------------
CREATE TABLE trabajo_empleado (
    trabajo_id   NUMBER(10)    NOT NULL,
    empleado_id  NUMBER(10)    NOT NULL,
    horas        NUMBER(5,2)   NOT NULL,

    CONSTRAINT pk_trabajo_empleado      PRIMARY KEY (trabajo_id, empleado_id),
    CONSTRAINT fk_te_trabajo            FOREIGN KEY (trabajo_id)  REFERENCES trabajos (trabajo_id) ON DELETE CASCADE,
    CONSTRAINT fk_te_empleado           FOREIGN KEY (empleado_id) REFERENCES empleados (empleado_id),
    CONSTRAINT ck_te_horas              CHECK (horas > 0)
);
CREATE INDEX idx_te_empleado ON trabajo_empleado (empleado_id);

-- ---------------------------------------------------------------------
-- FACTURAS
-- ---------------------------------------------------------------------
CREATE TABLE facturas (
    factura_id     NUMBER(10)    NOT NULL,
    cliente_id     NUMBER(10)    NOT NULL,
    fecha_emision  DATE          DEFAULT SYSDATE NOT NULL,
    total          NUMBER(10,2)  NOT NULL,
    pagada         BOOLEAN       DEFAULT FALSE NOT NULL,

    CONSTRAINT pk_factura          PRIMARY KEY (factura_id),
    CONSTRAINT fk_factura_cliente  FOREIGN KEY (cliente_id) REFERENCES clientes (cliente_id),
    CONSTRAINT ck_factura_total    CHECK (total >= 0)
);
CREATE INDEX idx_factura_cliente ON facturas (cliente_id);
