# Habilidades e Integración de IA (Antigravity) en el Proyecto

Este documento resume cómo se utilizó la inteligencia artificial **Antigravity** (basada en el modelo Gemini de Google) como asistente de programación en pareja para el desarrollo y configuración de este microservicio de Usuarios.

## 🛠️ Diagnóstico y Resolución de Entorno
* **Gestión de versiones de Java**: La IA detectó automáticamente conflictos entre la versión de Java del sistema (Java 8) y la requerida por el proyecto (Java 25). Se resolvió configurando el archivo `gradle.properties` para enrutar a Gradle hacia el JDK correcto de forma persistente.
* **Manejo de Puertos**: Identificación y resolución de conflictos de puertos ocupados durante el despliegue del servidor Tomcat embebido.

## 🏗️ Generación de Arquitectura Limpia
La IA fue utilizada para generar desde cero una estructura de microservicio escalable basada en capas:
* **Capa Entity**: Mapeo ORM con JPA/Hibernate incluyendo UUIDs y validaciones de esquema en base de datos.
* **Capa Repository**: Consultas personalizadas y paginación extendiendo `JpaRepository`.
* **Capa DTO & Mapper**: Separación de responsabilidades entre los datos expuestos (`UsuarioRequestDTO`, `UsuarioResponseDTO`, `UsuarioPatchDTO`) y el modelo de base de datos.
* **Capa Service**: Implementación de lógica de negocio y transaccionalidad (`@Transactional`).
* **Capa Controller**: Exposición de endpoints RESTful y manejo de códigos de estado HTTP.

## ⚙️ Implementación de Funcionalidades
* **CRUD Completo**: Implementación de métodos GET (listar y buscar), POST (crear), PUT (actualización total), PATCH (actualización parcial) y DELETE.
* **Paginación Dinámica**: Modificación rápida de la estructura de todo el proyecto (Controller, Service, Repository) para soportar paginación mediante `Pageable`.
* **Manejo de Excepciones**: Creación de un `GlobalExceptionHandler` unificado usando `@RestControllerAdvice` para retornar respuestas JSON estandarizadas ante errores 404 (Not Found) o 400 (Bad Request).

## 🌐 Configuración de Spring Cloud
* Configuración rápida del archivo `application.yaml` para habilitar **Eureka Client** y registrar el microservicio exitosamente en el Service Discovery local.

## 📝 Prompt (Instrucción) Base para Generación de Microservicios
Con la siguiente instrucción proporcionada a la IA, fuimos capaces de automatizar la creación completa de un nuevo microservicio (como el de Productos), replicando la misma arquitectura escalable:

```text
necesito que me generes en el proyecto de [nombre_del_proyecto] esta estructura:
- controller
- service
- service.impl
- repository
- entity
- dto 
- exception 
- validations

y generame esto nomas:
- GET (listar)
- GET by ID
- POST

los valores que sean: id: uuid, [lista_de_campos_con_sus_tipos]
```
*Este prompt sirvió como plantilla para que la IA estructurara, codificara y configurara un servicio completo listo para compilar.*
