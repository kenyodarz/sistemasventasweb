# FASE 02 — Semántica REST de Inventario (`PATCH /api/productos/{id}/stock`)

> **Rol Agéntico:** 🐠 Pez Dorado Constructor con TDD  
> **Creada por:** 🐠 Pez Dorado de la FASE 01 al cerrar su turno  
> **Estado:** 🟡 PENDIENTE · **Orden Secuencial (Depende de):** FASE 01 (`🟢 COMPLETADA`, 103/103 tests) · **Riesgo:** Bajo  
> **Commit al cerrar:** `feat(producto): exponer PATCH stock validado y deprecar GET actualizar`  
> **Siguiente fase en la cadena (a ser creada por este Pez al cerrar):** `FASE-03-migraciones-flyway.md`

---

## 1. CONTEXTO (MEMORIA FRESCA / CONTEXTO CERO)

### 1.1 De dónde venimos
La `FASE 01` dejó `POST /api/ventas/registrar` transaccional y **103/103 tests en verde** (`RESULTADO-FASE-01.md`). El hallazgo `H-01` confirmó que `ProductoRestController.actualizarStock` sigue usando `GET /api/productos/actualizar/{id}/{cantidad}` y no impide stock negativo.

### 1.2 Problema que resuelve esta fase
Corregir la semántica HTTP de modificación de inventario (`PATCH`) y blindar el invariante de negocio `stock >= 0` usando el mismo patrón de errores `ProblemDetail` validado en la Fase 01 (`H-02`).

### 1.3 Archivos involucrados (2 de producción + 1-2 de prueba TDD)
| Ruta | Rol en Ciclo TDD | Acción |
| :--- | :---: | :--- |
| `src/test/kotlin/com/bykenyodarz/sistemasventasweb/producto/adapter/rest/in/v1/ProductoRestControllerTest.kt` | `🔴 RED` | MODIFICAR |
| `src/main/kotlin/com/bykenyodarz/sistemasventasweb/producto/adapter/rest/in/dto/ProductoDTOs.kt` | `🟢 GREEN` | MODIFICAR |
| `src/main/kotlin/com/bykenyodarz/sistemasventasweb/producto/adapter/rest/in/v1/ProductoRestController.kt` | `🟢 GREEN` / `🔵 REFACTOR` | MODIFICAR |

### 1.4 Reglas aplicables
* Mantener compatibilidad temporal marcando `GET /actualizar/{id}/{cantidad}` como `@Deprecated` (sin eliminarlo todavía).
* Lanzar `NoSuchElementException` (404) si no existe el producto e `IllegalArgumentException` (400) si `stock < cantidadDescontar`.

---

## 2. INSTRUCCIONES TÉCNICAS (CICLO TDD)
* **T-01 (`🔴 RED`):** Añadir tests en `ProductoRestControllerTest.kt` para `PATCH /api/productos/{id}/stock` (éxito `200 OK`, stock insuficiente -> `IllegalArgumentException`, producto inexistente -> `NoSuchElementException`).
* **T-02 (`🟢 GREEN`):** Crear `ActualizarStockRequest(@field:NotNull @field:Positive val cantidadDescontar: Int)` en `ProductoDTOs.kt`, exponer `@PatchMapping("/{id}/stock")` en `ProductoRestController.kt` y marcar `actualizarStock` (`GET`) como `@Deprecated`.
* **T-03 (`🔵 REFACTOR`):** Revisar KDoc y ejecutar `.\mvnw.cmd clean test`.

---

## 3. ORDEN DE EJECUCIÓN
| Paso | Acción | Resultado |
| :---: | :--- | :--- |
| **P-01** | Leer `ESTADO.md`, `DECISIONES_PENDIENTES.md`, `PLAN_MAESTRO.md`, `RESULTADO-FASE-01.md` y esta fase | Confirmar turno activo |
| **P-02** | Ejecutar `T-01 (🔴 RED)` -> `T-02 (🟢 GREEN)` -> `T-03 (🔵 REFACTOR)` | Suite completa verde |
| **P-03** | Escribir `RESULTADO-FASE-02.md`, actualizar `ESTADO.md` y crear `FASE-03-migraciones-flyway.md` + `PROMPT-FASE-03.md` | Relevo autónomo listo |
