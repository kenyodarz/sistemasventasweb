# RESULTADO — FASE 04: Seguridad Spring Security + JWT + BCrypt

> **Ejecutada:** 2026-12-18 · **Rol:** 🐠 Pez Constructor (TDD) · **Estado final:** 🟢 COMPLETADA  
> **Decisión aplicada:** `DP-03` = **Opción A** (seguridad *stateless* estricta desde el día 1)  
> **Archivos creados/modificados:** 8 archivos (6 de producción + 2 de prueba TDD)

---

## 1. Objetivo de la Fase
Proteger la API bajo `/api/` mediante Spring Security *stateless* con JWT firmado HMAC-SHA (`JJWT 0.12.6`) y `PasswordEncoder` (`BCryptPasswordEncoder`), exponiendo `POST /api/auth/login` como única puerta de autenticación.

## 2. Qué se construyó / modificó
| Artefacto | Etapa TDD | Acción | Detalle |
| :--- | :---: | :---: | :--- |
| `pom.xml` | — | MODIFICADO | Añadidos `spring-boot-starter-security` e `io.jsonwebtoken:jjwt-{api,impl,jackson}:0.12.6`. |
| `auth/adapter/rest/in/dto/AuthDTOs.kt` | `🟢 GREEN` | CREADO | `LoginRequest` y `LoginResponse`. |
| `auth/service/JwtService.kt` | `🟢 GREEN` | CREADO | Generación, extracción de `subject` y validación de JWT con mínimo 32 bytes de clave. |
| `auth/adapter/security/JwtAuthenticationFilter.kt` | `🟢 GREEN` | CREADO | Filtro `OncePerRequestFilter` leyendo `Authorization: Bearer <token>`. |
| `auth/adapter/rest/in/v1/AuthController.kt` | `🟢 GREEN` | CREADO | `POST /api/auth/login` devolviendo `200 OK` (JWT) o `401 Unauthorized` (`ProblemDetail`). |
| `config/SecurityConfig.kt` | `🟢 GREEN` | CREADO | `SecurityFilterChain` stateless (públicos: login, Swagger, `/actuator/health`, `/actuator/info`). |
| `auth/service/JwtServiceTest.kt` | `🔴 RED` | CREADO | 3 tests (token válido, token manipulado, clave corta). |
| `auth/adapter/rest/in/v1/AuthControllerTest.kt` | `🔴 RED` | CREADO | 2 tests (`200 OK` con JWT y `401` con `ProblemDetail`). |

---

## 3. Métricas Obtenidas
| Métrica | Antes | Después | Meta |
| :--- | :---: | :---: | :---: |
| Tests Totales (`.\mvnw.cmd clean test`) | 106 | **111** | 100% verde |
| Fallos / Errores / Skipped | 0 | **0** | 0 |

---

## 4. Hallazgos Técnicos para el Pez Dorado Auditor (`Fase 05`)
| ID | Hallazgo | Severidad / Nota para Auditoría |
| :---: | :--- | :--- |
| **H-01** | `AuthController` valida actualmente contra `empleado.dni` (en texto plano en `V2__seed_data.sql`) codificándolo al vuelo con `BCryptPasswordEncoder` porque la tabla `empleado` aún no tiene columna `password_hash`. | **Alta (deuda conocida)**: planificar migración Flyway `V3__add_password_hash.sql` antes de desplegar a producción. |
| **H-02** | `JwtAuthenticationFilter` solo asigna autoridades vacías (`emptyList()`). | **Media (informativa)**: suficiente para autenticación; añadir roles (`ROLE_ADMIN`, `ROLE_VENDEDOR`) cuando se defina RBAC. |

---

## 5. Relevo Autónomo al Cerrar
- [x] Creada `docs/sdd/fases/FASE-05-auditoria-final.md`.
- [x] Creado `docs/sdd/prompts/PROMPT-FASE-05.md`.
- [x] `docs/sdd/plan/ESTADO.md` actualizado (`Fase 04`: `🟢 COMPLETADA`, `Fase 05`: `🟡 PENDIENTE`).
