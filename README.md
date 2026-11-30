# Nóminas con Spring MVC

Proyecto Maven independiente para Java 17 o superior y Tomcat 11. Abre esta carpeta como proyecto Maven en NetBeans.

## Base de datos

La aplicación reutiliza la base MariaDB `RepasoServidor1` de la unidad 3. Consulta las tablas `empleados(dni, nombre, sexo, categoria, anyos)` y `nominas(dni, sueldo)`.

Configura estas variables en el entorno desde el que se arranca Tomcat:

| Variable | Valor predeterminado |
| --- | --- |
| `NOMINAS_DB_URL` | `jdbc:mariadb://localhost:3306/RepasoServidor1` |
| `NOMINAS_DB_USER` | `root` |
| `NOMINAS_DB_PASSWORD` | Cadena vacía |

## Ejecución

1. Ejecuta `mvn clean package` desde esta carpeta o usa **Clean and Build** en NetBeans.
2. Despliega `target/Nominas-Spring.war` en Tomcat 11.
3. Abre `http://localhost:8080/Nominas-Spring/`.

## Estructura MVC

| Componente | Responsabilidad |
| --- | --- |
| `WebInitializer` y `WebConfig` | Registran el `DispatcherServlet` y configuran las vistas y el acceso a datos. |
| `NominasController` | Atiende las peticiones, valida los filtros y pasa los resultados a las vistas. |
| `Empleado` y `EmpleadoDAO` | Representan los empleados y consultan los datos con Spring JDBC. |
| `WEB-INF/views` | Vistas JSP con JSTL para el menú, el listado, la búsqueda y la consulta salarial. |

La búsqueda por DNI y nombre admite coincidencias parciales. Los filtros de sexo, categoría y años trabajados buscan coincidencias exactas. La consulta salarial lee el sueldo guardado en `nominas`.
