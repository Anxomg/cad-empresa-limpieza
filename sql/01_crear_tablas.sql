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
