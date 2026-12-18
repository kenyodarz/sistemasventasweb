# FASE 01 — Transacción Atómica de Venta (`POST /api/ventas/registrar`)

> **Rol Agéntico:** 🐠 Pez Dorado Constructor con TDD  
> **Creada por:** 🐘 El Elefante  
> **Estado:** 🟡 PENDIENTE · **Orden Secuencial (Depende de):** Ninguna (inicio del plan, base `fb666b5` con 99/99 tests en verde) · **Riesgo:** Medio  
> **Commit al cerrar:** `feat(venta): implementar registro atomico transaccional de ventas`  
> **Siguiente fase en la cadena (a ser creada por este Pez al cerrar):** `FASE-02-semantica-rest-stock.md`

---

## 1. CONTEXTO (MEMORIA FRESCA / CONTEXTO CERO)

### 1.1 De dónde venimos
El backend ya está reorganizado en arquitectura hexagonal modular (`fb666b5`) con **99/99 tests en verde**, `GoldenSignalsAspect` operativo sobre `..adapter.rest.in..*` y `GlobalExceptionHandler` respondiendo `ProblemDetail` (RFC 9457) ante `IllegalArgumentException` (400), `NoSuchElementException` (404) y `MethodArgumentNotValidException` (400).

### 1.2 Problema que resuelve esta fase
Actualmente, registrar una venta exige 4 llamadas HTTP separadas desde el cliente (`GET /serie` -> `POST /ventas/save` -> `POST /detalle/save` -> `GET /productos/actualizar/{id}/{cantidad}`). Si una llamada intermedia falla o no hay stock suficiente, la base de datos queda inconsistente.

### 1.3 Estado esperado al terminar
Existirá el endpoint `POST /api/ventas/registrar` respaldado por un caso de uso `@Transactional` en `VentaService` que:
1. Valida que `cliente`, `empleado` y cada `producto` existan (`NoSuchElementException` -> `ProblemDetail 404`).
2. Valida que cada ítem tenga `cantidad > 0` y `stock >= cantidad` (`IllegalArgumentException` -> `ProblemDetail 400`).
3. Calcula el `numeroSerie` correlativo de 8 dígitos usando `GenerarSerie` y el `monto` total en el servidor.
4. Persiste la cabecera de `Venta`, todos sus `DetalleVenta` y descuenta el `stock` de cada producto en una única transacción.
5. Retorna `201 Created` con `RegistrarVentaResponse`.

### 1.4 Archivos involucrados (4 archivos de producción + 2 de prueba TDD)
| Ruta | Rol en Ciclo TDD | Acción |
| :--- | :---: | :--- |
| `src/test/kotlin/com/bykenyodarz/sistemasventasweb/venta/service/VentaServiceTest.kt` | `🔴 RED` | MODIFICAR |
| `src/test/kotlin/com/bykenyodarz/sistemasventasweb/venta/adapter/rest/in/v1/VentasRestControllerTest.kt` | `🔴 RED` | MODIFICAR |
| `src/main/kotlin/com/bykenyodarz/sistemasventasweb/venta/port/in/VentaServiceAPI.kt` | `🟢 GREEN` | MODIFICAR |
| `src/main/kotlin/com/bykenyodarz/sistemasventasweb/venta/service/VentaService.kt` | `🟢 GREEN` | MODIFICAR |
| `src/main/kotlin/com/bykenyodarz/sistemasventasweb/venta/adapter/rest/in/dto/VentaDTOs.kt` | `🟢 GREEN` | MODIFICAR |
| `src/main/kotlin/com/bykenyodarz/sistemasventasweb/venta/adapter/rest/in/v1/VentasRestController.kt` | `🟢 GREEN` | MODIFICAR |

### 1.5 Reglas aplicables
* Mantener la estructura hexagonal modular (`venta/port/in`, `venta/service`, `venta/adapter/rest/in/{dto, v1}`).
* Inyectar únicamente puertos (`ClienteRepository`, `EmpleadoRepository`, `ProductoRepository`, `VentaRepository`, `DetalleVentaRepository`) en `VentaService`, nunca repositorios Spring Data.
* Documentar con KDoc los nuevos DTOs y métodos públicos.

### 1.6 Decisiones pendientes
| ID | Estado | Acción |
| :---: | :---: | :--- |
| **DP-01** | 🟢 RESUELTA | `DetalleVenta` y `GenerarSerie` viven dentro de `venta/`. |
| **DP-02** | 🟢 RESUELTA | Usar `ProblemDetail` vía `GlobalExceptionHandler` para errores 400/404. |
| **DP-03** | 🔴 ABIERTA (Fase 04) | No bloquea esta Fase 01. |

---

## 2. INSTRUCCIONES TÉCNICAS (CICLO TDD: 🔴 RED -> 🟢 GREEN -> 🔵 REFACTOR)

### 2.1 Qué hacer
* **T-01 (`🔴 RED` — Test-First):** Añadir tests unitarios en `VentaServiceTest.kt` y `VentasRestControllerTest.kt` cubriendo los escenarios 1, 2 y 3 de `ESPECIFICACION-modernizacion-backend.md` (camino feliz con cálculo de serie y monto, stock insuficiente sin guardar nada, y cliente/empleado/producto inexistente). Ejecutar `.\mvnw.cmd test` y confirmar que fallan antes de implementar.
* **T-02 (`🟢 GREEN` — Implementación Mínima):**
  1. Declarar DTOs `RegistrarVentaRequest`, `ItemVentaRequest` y `RegistrarVentaResponse` (con validaciones `@NotNull`, `@NotEmpty`, `@Positive`) en `VentaDTOs.kt`.
  2. Definir `registrarVenta(...)` en `VentaServiceAPI.kt`.
  3. Implementarlo con `@Transactional` en `VentaService.kt`, reutilizando `GenerarSerie` y los puertos de repositorio.
  4. Exponer `POST /api/ventas/registrar` en `VentasRestController.kt` devolviendo `ResponseEntity.status(HttpStatus.CREATED)`.
* **T-03 (`🔵 REFACTOR`):** Revisar KDoc, claridad de mensajes de error y que los **99+ tests** sigan pasando al 100% con `.\mvnw.cmd clean test`.

### 2.2 Qué NO hacer
* Prohibido modificar el frontend Angular (`web/`), `pom.xml`, `application.yml` o controladores distintos a `VentasRestController`.
* Prohibido eliminar o romper los endpoints existentes (`GET /api/ventas/serie`, `POST /api/ventas/save`, etc.).

### 2.3 Criterios de aceptación
- [ ] Escenarios Given/When/Then 1, 2 y 3 cubiertos por tests unitarios escritos primero (`🔴 RED`).
- [ ] `POST /api/ventas/registrar` responde `201 Created` con serie, monto calculado en servidor y detalles.
- [ ] `.\mvnw.cmd clean test` 100% en verde.

---

## 3. ORDEN DE EJECUCIÓN (RELEVO AUTÓNOMO)

| Paso | Acción del Pez Dorado 01 | Resultado esperado |
| :---: | :--- | :--- |
| **P-01** | Leer `ESTADO.md`, `DECISIONES_PENDIENTES.md`, `ESPECIFICACION-modernizacion-backend.md`, `PLAN_MAESTRO.md` y esta fase | Confirmar turno activo y `0` bloqueos para Fase 01 |
| **P-02** | Ejecutar `T-01 (🔴 RED)` | Tests fallando por ausencia de implementación |
| **P-03** | Ejecutar `T-02 (🟢 GREEN)` y `T-03 (🔵 REFACTOR)` | Suite completa verde |
| **P-04** | Crear `docs/sdd/resultados/RESULTADO-FASE-01.md` | Evidencia de tests y hallazgos `H-XX` |
| **P-05** | Actualizar `docs/sdd/plan/ESTADO.md` | Fase 01 `🟢 COMPLETADA`, Fase 02 `🟡 PENDIENTE` |
| **P-06** | Crear `docs/sdd/fases/FASE-02-semantica-rest-stock.md` y `docs/sdd/prompts/PROMPT-FASE-02.md` | Siguiente fase lista para retomar hoy o mañana |
| **P-07** | Proponer commit semántico al usuario | Listo para integración |
