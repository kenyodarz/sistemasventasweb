# Arquitectura Ejecutiva y Stack Tecnológico

Resumen ejecutivo de **`sistemasventasweb`** orientado a Product Owners y Líderes Técnicos.

---

## 1. Visión ejecutiva

`sistemasventasweb` es una aplicación web *full-stack* diseñada también como **referencia pedagógica y guía tecnológica** que demuestra arquitectura hexagonal en el backend, observabilidad basada en SRE Golden Signals, manejo estandarizado de errores (`ProblemDetail` RFC 9457) y una SPA moderna en Angular.

| Indicador | Estado actual |
| :--- | :--- |
| **Arquitectura Backend** | Hexagonal (`domain`, `application`, `infrastructure`, `shared`) |
| **Arquitectura Frontend** | SPA modular con componentes standalone y servicio genérico CRUD |
| **Calidad automatizada** | **99 pruebas** unitarias en Backend + **74 pruebas** en Frontend |
| **Observabilidad** | Golden Signals vía AOP + Actuator + Prometheus + OpenTelemetry |
| **Documentación interactiva** | Portal MkDocs (3 audiencias) + Swagger UI + diagramas HTML |

---

## 2. Mapa de arquitectura y stack tecnológico

> **[Abrir diagrama interactivo de Stack y Topología (`stack-architecture.html`)](../diagrams/stack-architecture.html)** *(HTML 100% autocontenido, con logos oficiales y modo claro/oscuro).*

---

## 3. Tecnologías utilizadas y su rol

| Capa | Tecnología | Versión | Rol en la solución |
| :--- | :--- | :--- | :--- |
| **Frontend SPA** | Angular | `22.x` | Interfaz de usuario reactiva, enrutamiento y formularios. |
| **UI Components** | PrimeNG / PrimeIcons / PrimeFlex | `21.x` | Tablas, diálogos, toasts y diseño visual consistente. |
| **Testing Frontend** | Vitest | `4.1.9` | Suite de 74 pruebas unitarias rápidas sobre jsdom. |
| **Backend API** | Spring Boot | `4.1.0` | Framework REST, validación, inyección de dependencias y Actuator. |
| **Lenguaje Backend** | Kotlin (sobre JDK 25) | `2.4.0` | Código conciso, null-safe y expresivo. |
| **Persistencia** | Spring Data JPA / MySQL | `MySQL 8+` | Almacenamiento relacional de clientes, empleados, productos y ventas. |
| **Contratos API** | Springdoc OpenAPI | `3.0.3` | Especificación OpenAPI y consola Swagger UI automática. |
| **Observabilidad** | Micrometer / Prometheus / OpenTelemetry | Gestionado por Boot | Métricas de latencia, tráfico, errores, saturación y trazas distribuidas. |
| **Testing Backend** | JUnit 5 / Mockito | Gestionado por Boot | Suite de 99 pruebas unitarias con salida limpia en JDK 25. |
| **Infraestructura local** | Docker Compose | — | Orquesta Prometheus, Grafana y OpenTelemetry Collector. |

---

## 4. Integraciones del ecosistema

*   **Frontend ↔ Backend**: Comunicación HTTP/JSON sobre `/api/{clientes,empleados,productos,ventas,detalle}` con soporte de CORS.
*   **Backend ↔ MySQL**: Conexión JDBC parametrizable mediante variables de entorno (`DB_URL`, `DB_USER`, `DB_PASSWORD`).
*   **Backend ↔ Observabilidad**: Exposición de `/actuator/prometheus` y envío de trazas OTLP hacia `http://localhost:4318/v1/traces`.

---

## 5. Decisiones de arquitectura (ADRs)

*   [ADR-0001: Adopción de arquitectura hexagonal en el backend](../adr/0001-hexagonal-architecture.md)
*   [ADR-0002: Observabilidad SRE con Golden Signals vía AOP y Micrometer](../adr/0002-observability-golden-signals.md)
*   [ADR-0003: Manejo global de errores con ProblemDetail (RFC 9457) y adopción de HTTP DELETE](../adr/0003-problem-detail-and-rest-delete.md)
