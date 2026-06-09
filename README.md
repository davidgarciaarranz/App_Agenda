# Agenda Telefónica con Java Swing y MySQL

## Descripción

Esta aplicación es una agenda de escritorio desarrollada con Java Swing y MySQL. Permite:

* Crear contactos.
* Buscar contactos existentes.
* Modificar contactos.
* Eliminar contactos con confirmación.
* Ver una previsualización de la base de datos.

La persistencia se realiza en una base de datos MySQL llamada `agenda` y se accede mediante JDBC.

## Requisitos

* Java JDK 23 o superior.
* Apache Maven.
* MySQL local instalado y en ejecución.
* Base de datos `agenda` creada con la tabla `contactos`.

## Configuración de la base de datos

El proyecto espera la siguiente configuración en `ConexionBD.java`:

* Host: `localhost`
* Puerto: `3306`
* Base de datos: `agenda`
* Usuario: `root`
* Contraseña: (vacía)

Si tu MySQL usa otro usuario/contraseña, modifica `ConexionBD.java`.

También se incluye el archivo `db-setup.sql` en la raíz del proyecto para crear la base de datos y la tabla.

### Crear la base de datos y la tabla

```sql
CREATE DATABASE IF NOT EXISTS agenda;
USE agenda;

CREATE TABLE IF NOT EXISTS contactos (
    idContacto INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    tf VARCHAR(50) NOT NULL
);
```

## Ejecución

Desde la carpeta del proyecto, ejecuta:

```bash
mvn compile exec:java
```

Esto arranca la aplicación principal definida en `com.on.agendapractica.App`.

## Estructura del proyecto

```text
src/
└── main/
    └── java/
        └── com/
            └── on/
                └── agendapractica/
                    ├── App.java
                    ├── App.form
                    ├── ConexionBD.java
                    └── Contacto.java
```

## Componentes principales

* **App.java**: Ventana principal y lógica de la interfaz Swing.
* **App.form**: Diseño de formulario Swing.
* **ConexionBD.java**: Conexión JDBC con MySQL.
* **Contacto.java**: Modelo de datos de un contacto.

## Notas importantes

* El botón "Visualizar BD" muestra hasta 3 contactos como previsualización.
* El botón "Modificar" requiere que primero se haya cargado un contacto mediante búsqueda.
* El botón "Conexión a Base de Datos" verifica la conexión a la base de datos.
* Si no tienes la tabla `contactos`, crea la tabla con el script SQL anterior.

## Autor

Desarrollado por David Garcia
