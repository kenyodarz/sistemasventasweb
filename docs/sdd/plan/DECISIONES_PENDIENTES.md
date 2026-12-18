# Registro de Decisiones de Diseño y Política de No-Asunción

> **Semáforo:**  
> `🔴 ABIERTA`: Bloquea la fase indicada. Requiere decisión explícita del usuario antes de ejecutar esa fase.  
> `🟢 RESUELTA`: Decisión tomada y documentada con fecha y rationale.  
> `⚪ INFORMATIVA`: Nota arquitectónica o deuda técnica no bloqueante.

---

## Decisiones del Plan

| ID | Fecha | Pregunta / Disyuntiva Técnica | Opciones Evaluadas | Estado | Decisión / Rationale |
| :---: | :---: | :--- | :--- | :---: | :--- |
| **DP-01** | 2026-12-18 | ¿Dónde ubicar `DetalleVenta` y `GenerarSerie` en la arquitectura hexagonal modular? | **A:** Dentro de `venta/`<br>**B:** Módulos separados | 🟢 RESUELTA | **A** — Cohesión de bounded context, siguiendo la guía de `core-client-panel`. |
| **DP-02** | 2026-12-18 | ¿Cómo manejar errores de validación e integridad en los nuevos endpoints? | **A:** `ProblemDetail` (RFC 9457) vía `GlobalExceptionHandler`<br>**B:** Mapas manuales por controlador | 🟢 RESUELTA | **A** — Estandarización RFC 9457 ya implementada en `shared/entrypoints/GlobalExceptionHandler.kt`. |
| **DP-03** | 2026-12-18 | *(Solo bloquea Fase 04)* Durante la transición a Spring Security + JWT, ¿se mantiene temporalmente público `GET /api/empleados/validar/{user}/{dni}` o se exige migración simultánea del frontend? | **A:** Deshabilitarlo y exigir JWT desde el día 1<br>**B:** Mantenerlo solo bajo perfil `local` mientras se actualiza Angular | 🔴 ABIERTA | Definir antes de iniciar la **Fase 04** (no bloquea Fases 01, 02 ni 03). |
