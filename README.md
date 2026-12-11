# GestionNominas · Spring Boot 4.2 + Thymeleaf + API REST

Refactorización de la aplicación de nóminas de la unidad anterior (Servlets + patrones de diseño) a
Spring Boot 4.2.0 (Spring Framework 7, Java 17), con vistas Thymeleaf y una API REST que devuelve JSON.

## Cómo ejecutarla
1. Base de datos MariaDB con el esquema de `src/main/resources/schema.sql` (tablas `empleados` y `nominas`).
2. Ajustar usuario y contraseña en `src/main/resources/application.properties`.
3. Ejecutar `GestionNominasApplication` (Tomcat embebido, puerto 8080).
4. Pantallas: http://localhost:8080/  ·  API: http://localhost:8080/api/empleados

## API REST (/api/empleados)
| Método | Ruta | Descripción | Respuestas |
|---|---|---|---|
| GET | `/api/empleados` | Lista; admite filtros `nombre`, `dni`, `sexo`, `categoria`, `anyos` | 200, 400 |
| GET | `/api/empleados/{dni}` | Un empleado | 200, 404 |
| GET | `/api/empleados/{dni}/salario` | Sueldo guardado en su nómina | 200, 404 |
| PUT | `/api/empleados/{dni}` | Modifica el empleado y recalcula su nómina | 200, 400, 404 |

Los errores devuelven un JSON con `status`, `error`, `message`, `path`, `timestamp` y `detalles`.

## Verificación de la API
- **Postman:** la colección está en `postman/GestionNominas.postman_collection.json` (14 peticiones con
  tests automáticos sobre código HTTP, formato JSON y valores). Importarla en Postman, arrancar la
  aplicación y lanzarla con el Collection Runner.
- **Tests JUnit:** `mvn test` comprueba el cálculo de la nómina, el servicio (con repositorios simulados)
  y el controlador REST (MockMvc).

## Estado del desarrollo
- Funcionalidad original completa: listar, buscar, consultar salario y editar empleado (recalcula la nómina).
- API REST con los mismos casos de uso, sobre el mismo servicio que las pantallas.
- Pendiente / fuera de alcance: alta y baja de empleados, autenticación de la API.

## Decisiones de diseño
- Arquitectura en capas: controladores -> servicio -> repositorios -> entidades. El controlador MVC y el
  REST comparten `EmpleadoService`, así que la lógica de negocio no se duplica.
- Los patrones de la unidad anterior los resuelve ahora el framework: Front Controller = DispatcherServlet,
  Command/Factory = métodos `@GetMapping`/`@PostMapping`, Singleton = beans de Spring, DAO = Spring Data JPA.
- Thymeleaf en lugar de JSP: las plantillas son HTML válido, Boot lo integra sin configuración y las JSP
  exigen empaquetado WAR. Cabecera y pie están en fragmentos para no repetir código.
- Validación declarativa con `@Valid` y Bean Validation sobre la entidad, con los mensajes en
  `messages.properties`. Sirve igual para el formulario y para el JSON del PUT.
- Tras guardar en el formulario se redirige al listado (Post-Redirect-Get) para evitar reenvíos.
- Errores centralizados: `@ControllerAdvice` para las pantallas y `@RestControllerAdvice` para la API.
- El DNI es la clave primaria y no se modifica: manda el de la URL sobre el del cuerpo.
- Editar comprueba antes que el empleado existe (el `save()` de JPA haría un INSERT si no).
- `Empleado` se serializa directamente a JSON: no tiene relaciones, así que no hay bucles.
- Sin Lombok (entidades con constructores que validan) y sin DTO para empleados, para no complicar un
  modelo tan pequeño. Sí hay `record` para las respuestas propias de la API.
- `ddl-auto=none`: las tablas ya existían; `schema.sql` queda solo como documentación.
- Pool de conexiones Hikari (el de Boot) en lugar del DBCP2 anterior.