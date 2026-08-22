# Todo List REST API

API RESTful desarrollada con Spring Boot 3 para la gestión de tareas personales. Implementa seguridad basada en tokens JWT (JSON Web Tokens), aislamiento de recursos por usuario y persistencia de datos relacional.

**Documentación en vivo:** [Ver especificación OpenAPI con Redoc](https://lemquilca22.github.io/Spring_TodoApi/)

---

## Tecnologías Utilizadas

* **Lenguaje:** Java 17+
* **Framework:** Spring Boot 3 (Spring Web, Spring Data JPA, Spring Security)
* **Seguridad:** JSON Web Tokens (JWT) & BCrypt
* **Base de Datos:** H2 Database / PostgreSQL
* **Documentación:** Springdoc OpenAPI & Redoc

---

## Características Técnicas y Arquitectura

* **Autenticación Stateless:** Control de acceso mediante un filtro personalizado (`JwtAuthenticationFilter`) que extrae y valida la firma del token en cada petición.
* **Aislamiento de Recursos (Protección IDOR):** Validación explícita de propiedad a nivel de servicio. Los usuarios solo pueden consultar, modificar o eliminar las tareas asociadas al identificador extraído de su token.
* **Separación de Capas y DTOs:** Uso del patrón DTO para desacoplar el modelo de dominio (`Entities`) de las transferencias de datos en la interfaz REST (`Requests`/`Responses`), integrando validaciones con Bean Validation (`@Valid`).
* **Manejo del Contexto de Seguridad:** Integración con `SecurityContextHolder` para la inyección automática de la identidad del usuario autenticado (`Authentication`) en la capa de controladores.

---

## Resumen de Endpoints

| Método | Endpoint | Descripción | Requiere JWT |
| :--- | :--- | :--- | :--- |
| **POST** | `/register` | Registro de nuevo usuario | No |
| **POST** | `/login` | Autenticación y obtención de token | No |
| **GET** | `/todos` | Listar todas las tareas del usuario autenticado | Sí |
| **POST** | `/todos` | Crear una nueva tarea | Sí |
| **PATCH** | `/todos/{id}/toggle` | Cambiar el estado completado/pendiente | Sí |
| **DELETE**| `/todos/{id}` | Eliminar una tarea propia | Sí |

---

## Ejecución en Local

1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/lemquilca22/Spring_TodoApi.git](https://github.com/lemquilca22/Spring_TodoApi.git)
   cd Spring_TodoApi
