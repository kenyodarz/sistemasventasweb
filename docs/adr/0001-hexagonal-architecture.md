# ADR-0001: Adopción de arquitectura hexagonal en el backend

*   **Estado**: Aceptado
*   **Ámbito**: Backend (`src/main/kotlin/com/bykenyodarz/sistemasventasweb/`)

## Contexto
La versión inicial del backend agrupaba el código en capas técnicas tradicionales (`controllers`, `services`, `repositories`, `models`), acoplando las entidades de dominio directamente a anotaciones de persistencia JPA.

## Decisión
Reorganizar el backend siguiendo **arquitectura hexagonal** (puertos y adaptadores):
*   `domain/model/` y `domain/ports/`: modelos puros e interfaces de repositorio.
*   `application/services/`: casos de uso y lógica de negocio.
*   `infrastructure/adapters/db/`: entidades JPA (`*Data`), mappers y repositorios Spring Data.
*   `infrastructure/entrypoints/`: controladores REST y DTOs.
*   `shared/`: clases base genéricas para evitar duplicación de CRUD.

## Consecuencias
*   **Positivas**: mejor testabilidad unitaria (99 pruebas sin levantar BD), menor acoplamiento con frameworks y guía didáctica clara de arquitectura moderna.
*   **Compromisos**: mayor número de archivos y mapeos explícitos entre DTO ↔ Modelo de dominio ↔ Entidad JPA.
