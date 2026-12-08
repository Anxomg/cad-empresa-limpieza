# Pendientes - Cad_Empresa_Limpieza

> Contexto: proyecto de DAM siguiendo el método del profesor. Primero se termina lo básico,
> después se revisan y explican las mejoras. **No se toca el código** salvo que se pida.
> Este archivo se actualiza en cada mensaje.

Última actualización: 2026-12-08 (añadido plan de portfolio + Hibernate)

## A) Para subir a GitHub
- [ ] Hacer `git init` (ahora mismo no es repositorio git)
- [x] Crear `.gitignore` (hecho 2026-12-08: bin, Eclipse, jar, credenciales)
- [ ] Decidir si se sube `.classpath` (tiene ruta absoluta `C:/Users/anxo2/...`)
- [ ] No subir `Librearia/ojdbc6.jar` (licencia Oracle); documentar de dónde bajarlo
- [ ] Renombrar `Librearia` -> `Libreria` (typo)
- [ ] Crear `README.md` (qué es, esquema de BD, cómo configurar la conexión)
- [ ] Revisar que no haya contraseñas reales en `ConectarBD.java` antes del commit
- [ ] Decidir repo público o privado
- [ ] Primer commit + `gh repo create`

## A2) Plan de portfolio
- [ ] Objetivo: repo propio para el portfolio (v1 JDBC) y después migrar a Hibernate
- [ ] Cerrar v1 con un tag (`v1.0-jdbc`) cuando compile y funcione de punta a punta
- [ ] Hibernate en rama o carpeta aparte, para que se vea el antes/después
- [ ] README con: descripción, esquema BD, cómo ejecutar, capturas/demo, y nota de que es proyecto de estudio (DAM)
- [ ] `main` de ejemplo o tests que demuestren que funciona
- [ ] Commits pequeños y con mensajes claros

## B) Bugs a corregir (cuando termines lo básico)
- [ ] `ConectarBD.java:9`: URL de PostgreSQL pero driver/SQL/errores son de Oracle -> elegir una BD
- [ ] `Cad.java`: los 5 UPDATE (cliente, contrato, direccion, empleado, factura) llevan `Update from` -> `UPDATE tabla SET ...`
- [ ] `Cad.java`: insertarContrato/Direccion/Factura (y sus update) guardan `getCliente().getNombre()` / `getServicio().getNombre()`; si la columna es FK debería ser `getId()` (comprobar esquema)
- [ ] `Cad.java`: nombres de columna en los UPDATE (`cliente`, `servicio`, `fechaInicio`, `fechaAlta`) probablemente no coinciden con la BD (`cliente_id`, `fecha_inicio`...); verificar contra el script SQL
- [ ] `Cad.java`: `actualzarClientes` sigue con typo (falta una "i")
- [ ] `Factura.Pagada`: valores `pagada`/`sinPagar` mezclan estilos (camelCase vs minúscula); `Trabajo.Estado` no tiene estado "terminado/finalizado" (revisar)
- [ ] `Cad.java:3`: import basura `java.lang.classfile.Signature.TypeVarSig` (y imports sin usar)
- [ ] `Cliente.java:13-17`: el enum `TipoCliente` contiene `activo` (copia/pega)
- [ ] `Cad.java`: `Types.BOOLEAN` en Oracle < 23c (usar NUMBER(1)/CHAR(1))
- [ ] `GestorErrores`: revisar códigos 12899, 2292, 1031, 904 (mensajes imprecisos)

## C) Mejoras para explicar más adelante
- [ ] Try-with-resources también para `PreparedStatement`
- [ ] `INSERT INTO tabla VALUES(...)` sin lista de columnas: frágil si cambia la tabla -> `INSERT INTO tabla(col1,col2..) VALUES(...)`
- [ ] Código muy repetido en `Cad.java` (mismo `catch` copiado ~15 veces) -> método auxiliar para construir la `ExcepcionLimpieza`
- [ ] `GestorErrores` solo conoce constraints de cliente; faltan los de contrato, factura, etc.
- [ ] `Trabajo_empleado` no tiene id propio (¿clave compuesta trabajo+empleado?) revisar al hacer su CRUD
- [ ] `Factura.total` es `Integer` (¿céntimos?) -> pensar en `BigDecimal`
- [ ] Paquete `Cad` -> `cad` (minúsculas)
- [ ] Separar en DAOs por entidad (`ClienteDAO`, ...)
- [ ] Pool de conexiones (ahora se abre una por operación)
- [ ] `ExcepcionLimpieza`: pasar la causa original (`super(cause)`) / `getMessage()`
- [ ] Quitar comentarios `// TODO Auto-generated catch block`
- [ ] Credenciales fuera del código (variables de entorno / `.properties` ignorado)
- [ ] `Servicio.precioHora` es `String` -> `BigDecimal` (revisar también `Factura`)
- [ ] Gestor de build (Maven/Gradle) en lugar de jar a mano y ruta absoluta
- [ ] Tests (JUnit)

## D) Funcionalidad que falta (lo básico del proyecto)
- [ ] CRUD: hecho `Cliente`, `Contrato`, `Direccion`, `Empleado`, `Factura`; faltan `Servicio`, `Trabajo`, `Trabajo_empleado`
- [ ] Métodos de consulta/listado (no hay ningún SELECT)
- [ ] Al hacer SELECT: mapear enum con `TipoCliente.valueOf(rs.getString(..))` (ojo mayúsculas, `NULL` y `IllegalArgumentException` no capturada) y `rs.getBoolean` para `activo`
- [ ] Script SQL del esquema (tablas, secuencias, constraints: `UQ_CLIENTE_NIF`, `CK_CLIENTE_*`...)

## Hecho
- [x] Primera revisión general del proyecto (2026-12-08)
- [x] Revisadas todas las clases del modelo
- [x] insert/delete/update de Cliente, Contrato, Direccion, Empleado y Factura
- [x] Renombrado `BorrarCliente` -> `borrarCliente`
