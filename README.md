# Sistema de venta de entradas

Aplicación de escritorio en Java para la venta de entradas a espectáculos públicos. Trabajo individual realizado en la materia Laboratorio I (Universidad de Palermo).

## Funcionalidades
- Inicio de sesión con dos roles: **administrador** y **vendedor**.
- El administrador crea y gestiona estadios, ubicaciones, espectáculos, usuarios y promociones.
- El vendedor registra ventas eligiendo espectáculo y ubicación.
- Control de capacidad: no se pueden vender más entradas que la capacidad de la ubicación.
- Promociones por hora aplicadas al momento de la venta.
- Reportes de ventas por espectáculo y rango de fechas.

## Tecnologías
Java · Swing (interfaz gráfica) · JDBC · base de datos H2

## Arquitectura
Código organizado en capas:
- `gui`: pantallas y formularios
- `service`: lógica de negocio y validaciones
- `dao`: acceso a datos (patrón DAO)
- `entidades`: clases del dominio

## Cómo ejecutarlo
1. Instalar Java (JDK 17 o superior) y descargar [H2](https://h2database.com).
2. Levantar un servidor H2 y crear la base `mibase`.
3. Ejecutar `sql/schema.sql` para crear las tablas y cargar un usuario administrador.
4. Revisar la URL de conexión en `src/dao/ConexionBD.java`.
5. Ejecutar `Main.java`.
