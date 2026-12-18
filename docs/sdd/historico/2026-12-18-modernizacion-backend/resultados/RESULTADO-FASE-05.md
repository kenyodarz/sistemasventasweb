# RESULTADO — FASE 05: Auditoría Cero Drift (EGM), Pureza Arquitectónica y Seguridad (Cloudflare)

> **Ejecutada:** 2026-12-18 · **Rol:** 🛡️🐠 Pez Dorado Auditor (contexto cero, solo lectura) · **Estado:** 🟢 COMPLETADA (con hallazgos de endurecimiento pre-producción)  
> **Especificación auditada:** `docs/sdd/specs/ESPECIFICACION-modernizacion-backend.md`  
> **Alcance:** Fases `01..04` (`111/111` tests en verde; auditoría 100% solo lectura sobre `src/`, `pom.xml` y `application.yml`).  
> **Veredicto Global:** **APROBADO CON OBSERVACIONES** — 0 deriva funcional en los 5 escenarios (1 deriva parcial documentada por `H-01`), arquitectura hexagonal mayoritariamente limpia (2 fugas menores de lógica en controlador), **2 hallazgos `confirmed` de severidad ALTA** que deben corregirse antes de desplegar a producción (`SEC-01` y `SEC-02`).

---

## 1. Lente 1 — Cero Deriva (*Google EGM Drift Check*)

| # | Escenario Spec (Given / When / Then) | Evidencia en Código Real | Evidencia en Pruebas | Veredicto |
| :---: | :--- | :--- | :--- | :---: |
| **1** | **Registro atómico exitoso (`POST /api/ventas/registrar`):** `201 Created`, serie de 8 dígitos, monto en servidor, detalles persistidos y stock descontado. | `VentasRestController.kt:118-146` retorna `HttpStatus.CREATED` con `RegistrarVentaResponse`. `VentaService.kt:55-110` (`@Transactional`) calcula serie con `GenerarSerie`, suma `montoTotal` en servidor, persiste `Venta`, descuenta stock y guarda `DetalleVenta`. | `VentaServiceTest.kt:104-139` verifica serie `"00000008"`, monto `90.0`, estado `"1"`, 2 detalles y stock actualizado en ambos productos. | ✅ **SIN DERIVA** |
| **2** | **Stock insuficiente (Rollback total):** `IllegalArgumentException` → `ProblemDetail 400`, sin escrituras en BD. | `VentaService.kt:64-76` valida **todos** los ítems (*fail-fast*) con `require(stockDisponible >= item.cantidad)` antes de cualquier `save()`. `GlobalExceptionHandler.kt:58-68` traduce `IllegalArgumentException` → `400 Bad Request` (`ProblemDetail`). | `VentaServiceTest.kt:141-170` verifica `IllegalArgumentException`, stock intacto (`5` y `1`) y `verify(..., never()).save(...)` en los 3 repositorios. | ✅ **SIN DERIVA** |
| **3** | **Producto o cliente inexistente:** `NoSuchElementException` → `ProblemDetail 404`. | `VentaService.kt:59-62, 69-70` lanza `NoSuchElementException` si no existe `cliente`, `empleado` o `producto`. `GlobalExceptionHandler.kt:46-56` lo traduce a `404 Not Found` (`ProblemDetail`). | `VentaServiceTest.kt:172-186` cubre cliente inexistente (sin `save()`). *Nota menor:* faltan tests dedicados para `empleado` o `producto` inexistente. | ✅ **SIN DERIVA** *(gap menor de test)* |
| **4** | **Validación `PATCH /api/productos/{id}/stock`:** stock `5`, descontar `6` → `ProblemDetail 400`, sin stock negativo. | `ProductoRestController.kt:73-87` valida `@Valid ActualizarStockRequest` (`@NotNull`, `@Positive`) y `require(stockDisponible >= request.cantidadDescontar)`. El `GET /actualizar/{id}/{cantidad}` quedó `@Deprecated`. | `ProductoRestControllerTest.kt:188-221` cubre `200 OK` (5→2), `IllegalArgumentException` (5 vs 6, sin `save()`) y `NoSuchElementException`. | ✅ **SIN DERIVA** |
| **5** | **Autenticación JWT (`POST /api/auth/login`):** empleado con BCrypt → emite JWT que autoriza `/api/**`. | `AuthController.kt`, `JwtService.kt`, `JwtAuthenticationFilter.kt`, `SecurityConfig.kt`. | `AuthControllerTest.kt` (2 tests) y `JwtServiceTest.kt` (3 tests). | ⚠️ **DERIVA PARCIAL (`H-01`)** — el endpoint y flujo JWT existen, pero `empleado` aún no almacena `password_hash` BCrypt real. |

---

## 2. Lente 2 — Pureza Hexagonal y Cobertura de Observabilidad

| Componente | Evaluación | Detalle |
| :--- | :---: | :--- |
| `VentaService.kt` | ✅ **Puro** | Inyecta exclusivamente puertos `port/out`. Usa `GenerarSerie` y `@Transactional`. |
| `AuthController.kt` | ⚠️ **Fuga menor** | Inyecta directamente `EmpleadoRepository` y `PasswordEncoder` en el adaptador REST; conviene extraer `AuthService`. |
| `ProductoRestController.kt` | ⚠️ **Fuga menor** | `descontarStock` ejecuta la regla `stock >= cantidadDescontar` en el controlador; conviene moverla a `ProductoService`. |
| `GoldenSignalsAspect.kt` | ✅ **Cobertura OK** | Intercepta `auth`, `venta` y `producto` (`..adapter.rest.in..*`). *Hallazgo `OBS-01` (Baja):* `IllegalArgumentException`/`NoSuchElementException` se contabilizan como `status = "500"` antes de que `GlobalExceptionHandler` los mapee a `400`/`404`. |

---

## 3. Lente 3 — Seguridad de Fronteras de Confianza (*Cloudflare Security Audit*)

| ID | Hallazgo | Ubicación | Veredicto | Severidad | Smallest Effective Fix |
| :---: | :--- | :--- | :---: | :---: | :--- |
| **SEC-01** (`H-01`) | Autenticación contra `dni` en texto plano codificado al vuelo con BCrypt. | `AuthController.kt:44-48`, `V1__init_schema.sql`, `V2__seed_data.sql` | `confirmed` | **ALTA** | Migración Flyway `V3__add_password_hash.sql` (`PasswordHash VARCHAR(100) NOT NULL`), buscar por `user` y validar `passwordEncoder.matches(raw, hash)`. |
| **SEC-02** | Secreto JWT y contraseña de BD con fallback hardcodeado en `application.yml`. | `application.yml:6, 35` | `confirmed` | **ALTA** | Quitar el default de `${JWT_SECRET}` y mover defaults locales a `application-local.yml`. Rotar secreto si se usa en producción. |
| **SEC-03** | CORS permisivo con wildcard `*` en los 6 controladores REST. | `*RestController.kt`, `AuthController.kt`, `SecurityConfig.kt` | `confirmed` | **MEDIA** | Centralizar `CorsConfigurationSource` en `SecurityConfig` leyendo `CORS_ALLOWED_ORIGINS` y retirar `@CrossOrigin(origins = ["*"])`. |
| **SEC-04** | `health.show-details: always` y `/actuator/prometheus` detrás de JWT. | `application.yml`, `SecurityConfig.kt` | `needs_validation` | **MEDIA** | Cambiar `show-details` a `when_authorized` y exponer Prometheus en puerto interno (`management.server.port`) o red privada. |
| **SEC-05** (`H-02`) | Autoridades vacías (`emptyList()`) en `JwtAuthenticationFilter`. | `JwtAuthenticationFilter.kt:32` | `confirmed` | **MEDIA** | Añadir claim `roles` en JWT y restricciones RBAC cuando se habiliten roles. |
| **SEC-06** | `GET /api/productos/actualizar/{id}/{cantidad}` legacy sigue activo sin validar stock negativo. | `ProductoRestController.kt` | `confirmed` | **BAJA / MEDIA** | Retirarlo tras migrar Angular a `PATCH /api/productos/{id}/stock`. |
| **SEC-07** | Falta `AuthenticationEntryPoint` para respuestas `401/403` en formato `ProblemDetail`. | `SecurityConfig.kt` | `needs_validation` | **BAJA** | Registrar `.exceptionHandling { it.authenticationEntryPoint(...) }`. |

---

## 4. Veredicto de Cierre
Todas las fases del Plan Maestro (`01..05`) quedan **completadas**. Los 2 bloqueantes pre-producción (`SEC-01` y `SEC-02`) y mejoras opcionales quedan registrados como hoja de ruta clara para la siguiente iniciativa de endurecimiento (*Hardening*) o migración del Frontend Angular.
