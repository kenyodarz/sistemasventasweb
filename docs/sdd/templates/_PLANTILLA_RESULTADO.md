# PLANTILLA OBLIGATORIA DE RESULTADO DE FASE (EVIDENCIA TDD, HALLAZGOS Y RELEVO ENTRE PECES)

> Copia este archivo para generar cada `RESULTADO-FASE-XX.md` (o `RESULTADO-FASE-XXB.md`) al cerrar una fase.  
> **Propósito:** Registrar evidencia objetiva del ciclo **TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`)**, documentar los **hallazgos (`H-XX`) o decisiones (`DP-XX`)** descubiertos en el código real y dejar constancia de qué siguiente fase (`FASE-XX+1.md` o `FASE-XXB.md`) creó este Pez Dorado antes de retirarse.

---

```markdown
# RESULTADO — FASE XX (o XXB): <Nombre de la Fase>

> **Ejecutada:** AAAA-MM-DD · **Rol:** 🐠 Pez Constructor (TDD) / 🛡️🐠 Pez Dorado Auditor · **Estado final:** 🟢 COMPLETADA / 🔴 BLOQUEADA  
> **Especificación ejecutada:** `docs/sdd/fases/FASE-XX-<nombre>.md`  
> **Archivos modificados / auditados:** <N archivos>

---

## 1. Objetivo de la Fase
<Párrafo conciso con el valor entregado mediante TDD o el alcance auditado.>

## 2. Qué se construyó / modificó / auditó (Evidencia del Ciclo TDD)
| Artefacto | Etapa TDD (`🔴 RED` / `🟢 GREEN` / `🔵 REFACTOR`) | Acción | Detalle |
| :--- | :---: | :---: | :--- |
| `src/test/...` | `🔴 RED` (Test-First) | CREADO / MODIFICADO | <Escenarios Given/When/Then codificados antes de la implementación> |
| `src/main/...` | `🟢 GREEN` + `🔵 REFACTOR` | CREADO / MODIFICADO | <Lógica implementada para pasar los tests y depurada contra `rules/`> |

### 2.1 Trazabilidad de Pruebas Unitarias (TDD)
| Archivo de Prueba | Escenario Spec Cubierto | Casos Antes | Casos Después | Transición TDD |
| :--- | :--- | :---: | :---: | :---: |
| `...` | <Escenario 1 Given/When/Then> | 0 | 5 | `🔴 RED` $\rightarrow$ `🟢 100% GREEN` |

---

## 3. Decisiones Pendientes (`DP-XX`) y Sub-fases (`FASE-XXB`)
| ID | Estado (`🟢 RESUELTA` / `🔴 ABIERTA`) | Efecto en esta Fase o Creación de Sub-fase `FASE-XXB` |
| :---: | :---: | :--- |
| **DP-XX** | 🟢 RESUELTA / 🔴 ABIERTA | <Cómo impactó el código / Se dejó registrada en `DECISIONES_PENDIENTES.md` para generar `FASE-XXB`> |

---

## 4. Métricas Obtenidas
| Métrica | Antes | Después | Meta |
| :--- | :---: | :---: | :---: |
| Cobertura de Tests (TDD) | 0% | 94.2% | $\ge 90\%$ |
| Tests Totales | 12 | 17 | 100% verde |
| Errores de Compilación / Reglas | 0 | 0 | 0 |

---

## 5. Veredictos del Pez Dorado Auditor (Obligatorio en Fase 0N / `sdd:audit`)

> *Si es una fase constructiva ordinaria (`01..0N-1`), indicar `N/A — Fase Constructiva TDD (sujeta a Fase 0N)`. Si es la Fase `0N` del Pez Dorado Auditor, completar las 2 tablas:*

### 5.1 Verificación de Cero Deriva (Google EGM Drift Check) y Calidad TDD
| Contrato / Escenario Given-When-Then en Spec | Archivo Productivo + Test Unitario Real | Estado de Deriva y TDD |
| :--- | :--- | :---: |
| <Contrato o Criterio 1> | `src/main/...` + `src/test/...` | `🟢 0 DRIFT & TDD VERIFICADO` / `🔴 DRIFT O FALTA TEST` |

### 5.2 Veredictos de Seguridad y Fronteras de Confianza (Cloudflare Security Audit Engine)
| ID | Clase de Ataque (Cloudflare) | Frontera / Archivo Evaluado | Veredicto (`confirmed` / `needs_validation` / `rejected`) | Severidad (solo `confirmed`) | Acción / Smallest Effective Fix |
| :---: | :--- | :--- | :---: | :---: | :--- |
| **SEC-01** | `WEB-PROTOCOL-AND-AUTH` / `DATA-ISOLATION` / `CLIENT-SIDE` | `src/...` | `rejected` / `needs_validation` / `confirmed` | `—` / `high` | <Mitigado por X / Cambio mínimo aplicado> |

---

## 6. Hallazgos Técnicos para el Siguiente Pez Dorado (`H-01..H-NN`)
| ID | Hallazgo / Descubrimiento en el Código Real | Cómo se Inyectó en la Siguiente Fase (`FASE-XX+1` o `FASE-XXB`) |
| :---: | :--- | :--- |
| **H-01** | <Detalle real de firmas, tipos o contratos descubierto al programar> | <Incluido en las instrucciones TDD de la fase siguiente creada por este Pez> |

---

## 7. Checklist de Calidad
- [x] Ciclo TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`) ejecutado sin atajos.
- [x] Compilación limpia y 100% pruebas unitarias en verde.
- [x] Cero código no tipado o `any`.
- [x] Regla de aislamiento, orden secuencial y límites respetados.

---

## 8. Relevo Autónomo al Cerrar (Doble Artefacto Creado por este Pez — Listo para Hoy o Mañana)
- [x] Siguiente fase creada en disco por este Pez (guiado del `PLAN_MAESTRO.md` y hallazgos `H-XX`): `docs/sdd/fases/FASE-XX+1-<nombre>.md` (o sub-fase `FASE-XXB-<nombre>.md` / o certificado para `sdd:finalizar` si fue la Fase `0N`)
- [x] Prompt de 7 bloques de la siguiente fase creado en disco por este Pez: `docs/sdd/prompts/PROMPT-FASE-XX+1.md` (o `PROMPT-FASE-XXB.md`)
- [x] `docs/sdd/plan/ESTADO.md` actualizado a `🟢 COMPLETADA`.
```
