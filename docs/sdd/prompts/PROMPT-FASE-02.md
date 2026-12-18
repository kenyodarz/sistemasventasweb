# PROMPT PARA EJECUCIÓN — FASE 02: Semántica REST de Inventario (`PATCH /api/productos/{id}/stock`)

> Copia el siguiente texto y ejecútalo en una sesión limpia (hoy o al retomar mañana en 30 segundos).

---

```text
Actúa como un desarrollador senior guiado por TDD en Kotlin 2.4.0, Spring Boot 4.1.0, JDK 25, Maven y arquitectura hexagonal modular.

Operas como el Pez Dorado (Goldfish) de la FASE 02 en estricto orden secuencial y con memoria fresca. Vamos a ejecutar la FASE 02 del Plan Maestro de Modernización Integral del Backend del proyecto sistemasventasweb:

1. Lee obligatoriamente en cascada antes de iniciar cualquier cambio:
   - docs/sdd/plan/ESTADO.md (verifica que FASE 01 esté 🟢 COMPLETADA y FASE 02 sea el turno activo)
   - docs/sdd/plan/DECISIONES_PENDIENTES.md
   - docs/sdd/specs/ESPECIFICACION-modernizacion-backend.md (Escenario 4)
   - docs/sdd/plan/PLAN_MAESTRO.md
   - docs/sdd/fases/FASE-02-semantica-rest-stock.md y docs/sdd/resultados/RESULTADO-FASE-01.md (hallazgos H-01 y H-02)

2. Control de Decisiones Bloqueantes:
   - DP-03 solo bloquea la Fase 04, NO bloquea la Fase 02.

3. Ejecuta las tareas T-01...T-03 de FASE-02-semantica-rest-stock.md bajo ciclo TDD (🔴 RED -> 🟢 GREEN -> 🔵 REFACTOR):
   - T-01 (🔴 RED): Añade tests en src/test/kotlin/com/bykenyodarz/sistemasventasweb/producto/adapter/rest/in/v1/ProductoRestControllerTest.kt para PATCH /{id}/stock (200 OK, stock insuficiente -> IllegalArgumentException, producto inexistente -> NoSuchElementException).
   - T-02 (🟢 GREEN): Añade ActualizarStockRequest en ProductoDTOs.kt, expón @PatchMapping("/{id}/stock") en ProductoRestController.kt validando stock no negativo y marca GET /actualizar/{id}/{cantidad} como @Deprecated.
   - T-03 (🔵 REFACTOR): Revisa KDoc y limpieza manteniendo compatibilidad hacia atrás.

4. Restricciones:
   - Modifica EXCLUSIVAMENTE los 3 archivos listados en FASE-02-semantica-rest-stock.md.
   - No elimines el endpoint GET /actualizar/{id}/{cantidad} todavía.
   - No toques el frontend Angular (web/).

5. Valida localmente:
   - .\mvnw.cmd clean test (100% en verde, >= 106 tests).

6. Relevo Autónomo:
   - Crea docs/sdd/resultados/RESULTADO-FASE-02.md.
   - Actualiza docs/sdd/plan/ESTADO.md (Fase 02 🟢 COMPLETADA, Fase 03 🟡 PENDIENTE).
   - Crea docs/sdd/fases/FASE-03-migraciones-flyway.md y docs/sdd/prompts/PROMPT-FASE-03.md (7 bloques).

7. Presenta el resumen, el prompt de la Fase 03 y el mensaje de commit sugerido:
   `feat(producto): exponer PATCH stock validado y deprecar GET actualizar`
```
