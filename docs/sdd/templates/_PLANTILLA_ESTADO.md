# PLANTILLA OBLIGATORIA: TABLERO DE ESTADO VIVO (PUENTE ENTRE DÍAS, RELEVO DE PECES Y SUB-FASES XXB)

> Copia este archivo para generar cada `ESTADO.md`.  
> **Propósito:** Ser la **ÚNICA FUENTE DE VERDAD** del progreso secuencial del plan. El Elefante lo inicializa con la `Fase 01` en `🟡 PENDIENTE` y las demás en `⚪ NO GENERADA`. Luego, **cada Pez Dorado actualiza este tablero al cerrar su turno**, registra si tuvo que abrir una sub-fase `FASE-XXB` (tras resolver una `DP-XX` o hallazgo) y deja marcada como `🟡 PENDIENTE` la siguiente fase que él mismo acaba de crear.

---

```markdown
# Tablero de Control y Estado Vivo — <Título del Plan>

> **Última Actualización:** AAAA-MM-DD · **Fase Activa en Turno:** Fase 01  
> **Estado General:** 🟡 EN_PROGRESO · **Decisiones Bloqueantes (`DP-XX`):** 0  
> **Especificación Base (`EL QUÉ`):** `docs/sdd/specs/ESPECIFICACION-<iniciativa>.md`

---

## 1. Cadena Secuencial de Fases (Relevo Autónomo de Peces Dorados con TDD)

| Fase | Rol Agéntico | Creada Por | Título | Estado | Fecha Inicio | Fecha Cierre | Commits Asoc. |
| :---: | :---: | :---: | :--- | :---: | :---: | :---: | :--- |
| **01** | 🐠 Pez Constructor (TDD) | 🐘 Elefante | <Nombre Fase 01> | 🟡 PENDIENTE | — | — | — |
| *(01B)* | *(🐠 Sub-fase TDD opcional)* | *(🐠 Pez 01)* | *(Solo si surge una DP-XX / hallazgo en Fase 01)* | *(—)* | — | — | — |
| **02** | 🐠 Pez Constructor (TDD) | 🐠 Pez 01 (al cerrar) | <Nombre Fase 02> | ⚪ NO GENERADA | — | — | — |
| **03** | 🐠 Pez Constructor (TDD) | 🐠 Pez 02 (al cerrar) | <Nombre Fase 03> | ⚪ NO GENERADA | — | — | — |
| **0N** | 🛡️🐠 Pez Dorado Auditor | 🐠 Último Constructor | Auditoría Cero Drift (EGM) + TDD + Seguridad (Cloudflare) | ⚪ NO GENERADA | — | — | — |

> **Convención de Estados y Relevo Autónomo (Sin el Elefante):**  
> `⚪ NO GENERADA`: Fase contemplada en el `PLAN_MAESTRO.md` pero cuyos archivos (`FASE-XX.md` y `PROMPT-FASE-XX.md`) **serán creados por el Pez Dorado de la fase inmediatamente anterior** al cerrar su turno.  
> `🟡 PENDIENTE`: Archivos `FASE-XX.md` (o `FASE-XXB.md`) y `PROMPT-FASE-XX.md` ya creados en disco, listos para ejecutarse hoy o mañana al retomar en 30 segundos.  
> `🔵 EN_CURSO`: En ejecución activa bajo ciclo **TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`)** por el Pez Dorado en turno.  
> `🟢 COMPLETADA`: Tests 100% verdes, métricas y hallazgos (`H-XX`) registrados en `RESULTADO-FASE-XX.md`, y siguiente fase creada en disco por el Pez saliente.  
> `🔴 BLOQUEADA`: Detenida por una decisión `🔴 ABIERTA` en `DECISIONES_PENDIENTES.md` (al resolverse, el Pez continúa o crea la sub-fase `FASE-XXB`) o por un hallazgo `confirmed` del Pez Dorado Auditor.

---

## 2. Próxima Acción Inmediata (Protocolo "Parar Hoy y Retomar Mañana")
> **Acción:** Ejecutar la Fase activa (`🟡 PENDIENTE`) en una sesión limpia detonando su prompt canónico en `docs/sdd/prompts/PROMPT-FASE-01.md` (o invocando `sdd:fase`).
```
