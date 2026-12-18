# FASE 05 — Auditoría Cero Drift (EGM), Pureza Arquitectónica y Seguridad (Cloudflare)

> **Rol Agéntico:** 🛡️🐠 Pez Dorado Auditor (**contexto cero y solo lectura**)  
> **Creada por:** 🐠 Pez Dorado de la FASE 04 al cerrar su turno  
> **Estado:** 🟡 PENDIENTE · **Orden Secuencial (Depende de):** Fases `01..04` (`🟢 COMPLETADA`, 111/111 tests)  
> **Entregable:** `docs/sdd/resultados/RESULTADO-FASE-05.md`

---

## 1. OBJETIVO
Auditar en **solo lectura** (sin modificar código fuente) todo lo implementado en las Fases `01..04` aplicando los **3 Lentes** de `java-sdd-workflow` v3.0:
1. **Lente 1 — Cero Deriva (*Google EGM Drift Check*):** Contrastar los 5 escenarios Given/When/Then de `ESPECIFICACION-modernizacion-backend.md` contra el código y sus 111 tests reales.
2. **Lente 2 — Pureza Hexagonal:** Verificar que los servicios y casos de uso usen solo puertos (`port/out`) y que `GoldenSignalsAspect` cubra los nuevos entrypoints (`auth/`, `venta/`, `producto/`).
3. **Lente 3 — Seguridad de Fronteras de Confianza (*Cloudflare Security Audit*):** Emitir veredictos `confirmed`, `needs_validation` o `rejected` (evaluando especialmente `H-01` de `RESULTADO-FASE-04.md`, `SecurityConfig`, `JwtService`, `CORS`, y secretos en `application.yml`).

## 2. RESTRICCIONES
* **Solo lectura** sobre `src/`, `pom.xml` y `application.yml`.
* Único archivo a generar/actualizar: `docs/sdd/resultados/RESULTADO-FASE-05.md` y `docs/sdd/plan/ESTADO.md`.
