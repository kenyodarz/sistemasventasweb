# Plan Maestro — Modernización Integral del Backend (`sistemasventasweb`)

> **Versión:** 3.0 (Elephant-Goldfish, TDD & Security Audit Edition) · **Fecha:** 2026-12-18  
> **Arquitectura Rectora:** Hexagonal Modular (`cliente/`, `empleado/`, `producto/`, `venta/`, `shared/`, `config/`, `aspect/`)  
> **Especificación Funcional Base (`EL QUÉ`):** `docs/sdd/specs/ESPECIFICACION-modernizacion-backend.md`

---

## 1. Estrategia Técnica de Implementación y TDD (`EL CÓMO Y CON QUÉ`)

Sobre la base ya estabilizada (`fb666b5`, **99/99 tests en verde**, Spring Boot `4.1.0`, Kotlin `2.4.0`, JDK `25`), cada mejora se divide en **fases atómicas de 2 a 4 archivos de lógica** ejecutadas en estricto orden secuencial con ciclo **TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`)**. El cierre lo ejecuta un **Pez Dorado Auditor (`Fase 05`)** en solo lectura verificando **Cero Drift (EGM)**, pureza hexagonal y fronteras de confianza (**Cloudflare Security Audit**).

---

## 2. Diagnóstico del Código Actual e Impacto por Capas

| ID | Módulo / Capa | Componente / Ruta de Producción (`🟢 GREEN`) | Archivo de Prueba TDD (`🔴 RED`) | Acción Técnica (`CÓMO y CON QUÉ`) |
| :---: | :--- | :--- | :--- | :--- |
| **D-01** | `venta/` | `venta/port/in/VentaServiceAPI.kt`, `venta/service/VentaService.kt` | `venta/service/VentaServiceTest.kt` | Añadir caso de uso `@Transactional registrarVenta(...)` validando cliente, empleado, productos, stock y calculando monto en servidor. |
| **D-02** | `venta/adapter/rest/in` | `venta/adapter/rest/in/dto/VentaDTOs.kt`, `venta/adapter/rest/in/v1/VentasRestController.kt` | `venta/adapter/rest/in/v1/VentasRestControllerTest.kt` | Exponer `POST /api/ventas/registrar` con `@Valid` devolviendo `201 Created`. |
| **D-03** | `producto/` | `producto/adapter/rest/in/dto/ProductoDTOs.kt`, `producto/adapter/rest/in/v1/ProductoRestController.kt` | `producto/adapter/rest/in/v1/ProductoRestControllerTest.kt` | Exponer `PATCH /api/productos/{id}/stock` validando stock no negativo y marcar `GET /actualizar/{id}/{cantidad}` como `@Deprecated`. |
| **D-04** | `resources/db/migration` | `src/main/resources/db/migration/V1__init_schema.sql`, `V2__seed_data.sql`, `pom.xml` | `.\mvnw.cmd test` + validación Flyway | Versionar esquema y datos semilla con Flyway. |
| **D-05** | `auth/` (nuevo módulo) | `auth/adapter/rest/in/v1/AuthController.kt`, `config/SecurityConfig.kt`, `auth/service/JwtService.kt` | `auth/service/JwtServiceTest.kt`, `auth/adapter/rest/in/v1/AuthControllerTest.kt` | Spring Security stateless + BCrypt + JWT usando `CDM.app.jwtSecret`. |

---

## 3. Arquitectura Técnica Objetivo

```mermaid
flowchart TD
    UI[Angular SPA / Cliente HTTP] --> SEC[SecurityFilterChain + JWT]
    SEC --> AUTH[auth/adapter/rest/in/v1/AuthController]
    SEC --> VCTRL[venta/adapter/rest/in/v1/VentasRestController]
    SEC --> PCTRL[producto/adapter/rest/in/v1/ProductoRestController]
    VCTRL --> VSVC[venta/service/VentaService @Transactional]
    VSVC --> VPORT[venta/port/out/VentaRepository]
    VSVC --> DPORT[venta/port/out/DetalleVentaRepository]
    VSVC --> PPORT[producto/port/out/ProductoRepository]
    VSVC --> CPORT[cliente/port/out/ClienteRepository]
    VSVC --> EPORT[empleado/port/out/EmpleadoRepository]
```

---

## 4. Mapa Secuencial de Fases para Peces Dorados

```text
[🐘 Elefante] Diseña Spec + Plan Maestro y deja creada SOLO la Fase 01
    │
    ▼
[Fase 01 - 🐠 Pez Constructor (TDD)] Transacción atómica POST /api/ventas/registrar
    │  └── Al cerrar en verde: el Pez 01 crea FASE-02.md + PROMPT-FASE-02.md
    ▼
[Fase 02 - 🐠 Pez Constructor (TDD)] Semántica REST inventario (PATCH /api/productos/{id}/stock)
    │  └── Al cerrar en verde: el Pez 02 crea FASE-03.md + PROMPT-FASE-03.md
    ▼
[Fase 03 - 🐠 Pez Constructor (TDD)] Migraciones versionadas con Flyway
    │  └── Al cerrar en verde: el Pez 03 crea FASE-04.md + PROMPT-FASE-04.md
    ▼
[Fase 04 - 🐠 Pez Constructor (TDD)] Seguridad Spring Security + JWT + BCrypt
    │  └── Al cerrar en verde: el Pez 04 crea FASE-05.md + PROMPT-FASE-05.md
    ▼
[Fase 05 - 🛡️🐠 Pez Dorado Auditor] Auditoría Cero Drift (EGM) + Arquitectura + Seguridad (Cloudflare)
```

### Detalle Guía de Fases

#### **Fase 01 (🐠 Pez Constructor 01 — Creada por el Elefante) — Transacción atómica de venta (`POST /api/ventas/registrar`)**
* **Objetivo Técnico:** Crear el registro atómico `@Transactional` de venta + detalles + descuento de stock con validación y cálculo de monto en servidor.
* **Ciclo TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`):** Escribir primero tests unitarios en `VentaServiceTest` y `VentasRestControllerTest` (camino feliz, stock insuficiente, cliente/empleado/producto inexistente) y luego implementar en `VentaServiceAPI`, `VentaService`, `VentaDTOs` y `VentasRestController`.
* **Entregable y Relevo:** `.\mvnw.cmd test` 100% en verde + `RESULTADO-FASE-01.md` + actualización de `ESTADO.md` + creación de `FASE-02.md` y `PROMPT-FASE-02.md`.

#### **Fase 02 (🐠 Pez Constructor 02 — A ser creada por el Pez 01) — Semántica REST de inventario (`PATCH /api/productos/{id}/stock`)**
* **Objetivo Técnico:** Añadir `PATCH /api/productos/{id}/stock` con validación de stock no negativo (`IllegalArgumentException` -> `ProblemDetail 400`) y marcar `GET /actualizar/{id}/{cantidad}` como `@Deprecated`.
* **Dependencias:** Fase 01 en `🟢 COMPLETADA`.

#### **Fase 03 (🐠 Pez Constructor 03 — A ser creada por el Pez 02) — Migraciones de base de datos con Flyway**
* **Objetivo Técnico:** Añadir `flyway-core` / `flyway-mysql` en `pom.xml`, crear `V1__init_schema.sql` y `V2__seed_data.sql` a partir del esquema real de `*Data.kt` y `src/main/resources/query.sql`.
* **Dependencias:** Fase 02 en `🟢 COMPLETADA`.

#### **Fase 04 (🐠 Pez Constructor 04 — A ser creada por el Pez 03) — Seguridad real con Spring Security + JWT**
* **Objetivo Técnico:** Crear módulo `auth/` (`POST /api/auth/login`), `PasswordEncoder` (BCrypt), `JwtService` y `SecurityFilterChain` stateless. Requiere resolver `DP-03` antes de arrancar.
* **Dependencias:** Fase 03 en `🟢 COMPLETADA` y `DP-03` en `🟢 RESUELTA`.

#### **Fase 05 (🛡️🐠 Pez Dorado Auditor — A ser creada por el Pez 04) — Auditoría Cero Drift (EGM) + Seguridad (Cloudflare)**
* **Objetivo Técnico:** Auditar en solo lectura con contexto cero las Fases `01..04` contra `ESPECIFICACION-modernizacion-backend.md`, arquitectura hexagonal y fronteras de confianza (`confirmed`, `needs_validation`, `rejected`).
* **Dependencias:** Fases `01..04` en `🟢 COMPLETADA`.

---

## 5. Métricas de Éxito Globales
1. 100% de fases constructivas ejecutadas con ciclo TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`).
2. `.\mvnw.cmd clean test` 100% en verde al cierre de cada fase.
3. Cero violaciones de fronteras entre módulos hexagonales y `GoldenSignalsAspect` activo sobre los nuevos endpoints.
4. `RESULTADO-FASE-05.md` certificando **0 Drift** y cero hallazgos de seguridad `confirmed` sin remediar.
