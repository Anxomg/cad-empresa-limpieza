# Cad Empresa Limpieza

Componente de acceso a datos (CAD) en Java para la gestión de una empresa de limpieza:
clientes, contratos, direcciones, empleados, trabajos y facturas.

> **Proyecto de estudio (DAM)**, desarrollado siguiendo el método visto en clase.
> Está en desarrollo: ver [Estado actual](#estado-actual).

## Tecnologías

- Java 24 (Eclipse)
- JDBC con `PreparedStatement`
- Oracle Database 23ai (el esquema usa el tipo `BOOLEAN`)

## Estructura

```
src/Cad/
├── Cad.java                 Operaciones de acceso a datos (insertar, borrar, actualizar, seleccionar)
├── ConectarBD.java          Conexión a la base de datos
├── ExcepcionLimpieza.java   Excepción propia: código, consulta, mensaje de BD y mensaje para el usuario
├── GestorErrores.java       Traduce códigos de error ORA a mensajes comprensibles
└── Cliente, Contrato, Direccion, Empleado,
    Factura, Servicio, Trabajo, Trabajo_empleado   Clases del modelo
sql/
├── 01_crear_tablas.sql      Esquema: 8 tablas, secuencias, claves foráneas, índices y restricciones
├── 02_datos_prueba.sql      Datos de ejemplo y pruebas de errores
└── 03_borrar_todo.sql       Reinicia la base de desarrollo (irreversible)
```

## Puesta en marcha

1. **Base de datos:** necesitas Oracle 23ai. Con el usuario del proyecto (no SYS/SYSTEM) ejecuta, en orden,
   `sql/01_crear_tablas.sql` y, si quieres datos de ejemplo, `sql/02_datos_prueba.sql`.
2. **Driver JDBC:** el jar de Oracle **no se incluye en el repositorio** (licencia de Oracle).
   Descárgalo desde [oracle.com](https://www.oracle.com/database/technologies/appdev/jdbc-downloads.html)
   y añádelo al *Build Path* del proyecto. Para Oracle 23ai usa una versión reciente
   del driver (`ojdbc11` o superior).
3. **Conexión:** edita `URL`, `USER` y `PASS` en `src/Cad/ConectarBD.java`.
   Ejemplo de URL para Oracle: `jdbc:oracle:thin:@localhost:1521/FREEPDB1`.
   No subas tu contraseña real al repositorio.

## Estado actual

Proyecto en construcción. Hecho y pendiente:

- [x] Clases del modelo
- [x] Insertar, borrar y actualizar de las 8 entidades (escrito; en revisión contra el esquema)
- [x] Consultas (`SELECT`) de las 8 entidades (escrito; en revisión)
- [x] Excepción propia y traducción de errores de Oracle
- [x] Script SQL completo (clientes, direcciones, contratos, empleados, servicios, trabajos, trabajo_empleado y facturas)
- [ ] Ajustar el código Java al esquema (nombres de tabla y columna, tipos, enums) y revisar la configuración de conexión
- [ ] Probar las operaciones contra Oracle (todavía no se ha ejecutado ninguna)
- [ ] Migración a Hibernate (segunda versión)

## Hoja de ruta

1. Terminar y cerrar la versión JDBC.
2. Migrar la capa de acceso a datos a **Hibernate**, manteniendo la versión JDBC como referencia.

## Autor

[Anxomg](https://github.com/Anxomg)
