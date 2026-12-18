# PLANTILLA OBLIGATORIA DE FASE (MICRO-SPEC CON TDD PARA PEZ DORADO SECUENCIAL)

> Copia este archivo para generar cada `FASE-XX-<nombre>.md` (o sub-fase `FASE-XXB-<nombre>.md` cuando se destraba una `DP-XX` o hallazgo).  
> **Propósito:** Especificación atómica, autosuficiente y ejecutable en **orden secuencial** mediante **TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`)** por un **Pez Dorado (`Goldfish`) de memoria fresca** en 1 sola sesión de trabajo (2 a 4 archivos).  
> **Relevo Autónomo (Sin el Elefante):** El Elefante solo crea la `FASE-01`. A partir de ahí, **es el Pez Dorado de la fase anterior quien crea esta `FASE-XX.md` y su `PROMPT-FASE-XX.md`** guiándose del `PLAN_MAESTRO.md` y de los hallazgos reales (`H-XX`) o decisiones resueltas (`DP-XX`).  
> **Garantía "Parar Hoy y Retomar Mañana":** Quien abra este archivo y su `PROMPT-FASE-XX.md` mañana en una ventana nueva sin memoria previa debe poder ejecutarlo de principio a fin en 30 segundos.

---

```markdown
# FASE XX (o XXB) — <Nombre de la Fase>

> **Rol Agéntico:** 🐠 Pez Dorado Constructor con TDD (o 🛡️🐠 Pez Dorado Auditor si es la Fase 0N de cierre)  
> **Creada por:** <🐘 El Elefante (si es FASE-01) / 🐠 Pez Dorado de la FASE XX-1 al cerrar su turno>  
> **Estado:** 🟡 PENDIENTE · **Orden Secuencial (Depende de):** FASE XX-1 (`🟢 COMPLETADA`) · **Riesgo:** Nulo / Bajo / Medio / Alto  
> **Commit al cerrar:** `tipo(scope): descripcion en espanol`  
> **Siguiente fase en la cadena (a ser creada por este Pez al cerrar):** `FASE-XX+1.md` (o `FASE-XXB.md` si surge una `DP-XX`)

---

## 1. CONTEXTO (MEMORIA FRESCA / CONTEXTO CERO)

### 1.1 De dónde venimos (Estado y Hallazgos dejados por el Pez anterior)
<Qué dejó lista y probada en verde la fase anterior en `RESULTADO-FASE-XX-1.md`, qué hallazgos (`H-XX`) reportó o qué decisión (`DP-XX`) se acaba de resolver si esta es una sub-fase `FASE-XXB`. Si es la Fase 01, describir el punto de partida definido por el Elefante en `PLAN_MAESTRO.md`.>

### 1.2 Problema que resuelve esta fase
<Necesidad concreta guiada por el `PLAN_MAESTRO.md` con archivos y componentes exactos (o alcance de auditoría Cero Drift + TDD + Cloudflare Security si es la Fase 0N).>

### 1.3 Estado esperado al terminar
<Qué existirá y qué pruebas unitarias estarán pasando en `🟢 GREEN` que hoy no existen. Debe ser verificable objetivamente.>

### 1.4 Archivos involucrados (Máximo 2 a 4 archivos de lógica + sus Specs/Tests TDD)
| Ruta | Rol en Ciclo TDD | Acción |
| :--- | :---: | :--- |
| `src/test/...` (o `*.spec.ts`, `*_test.dart`, `test_*.py`, `*_test.exs`) | `🔴 RED` (Test-First) | CREAR / MODIFICAR |
| `src/main/...` (o archivo de producción) | `🟢 GREEN` / `🔵 REFACTOR` | CREAR / MODIFICAR |

### 1.5 Reglas aplicables
<Referencias a reglas del stack en `rules/` (y `references/goldfish-auditor-and-security.md` si es fase de auditoría) que gobiernan esta fase.>

### 1.6 Decisiones pendientes y Protocolo de Sub-fase (`FASE-XXB`)
| ID | Estado | Acción si sigue ABIERTA o si surge una duda nueva durante el TDD |
| :---: | :---: | :--- |
| **DP-XX** | 🔴 ABIERTA | DETENERSE, registrarla en `DECISIONES_PENDIENTES.md`, actualizar `ESTADO.md` y al resolverse crear `FASE-XXB.md` + `PROMPT-FASE-XXB.md` |

---

## 2. INSTRUCCIONES TÉCNICAS (CICLO TDD: 🔴 RED -> 🟢 GREEN -> 🔵 REFACTOR)

### 2.1 Qué hacer (En orden estricto TDD)
* **T-01 (`🔴 RED` — Contrato y Test que Falla):** <Definir firmas/contratos mínimos y escribir primero las pruebas unitarias en `<ruta-test>` cubriendo los escenarios Given/When/Then correspondientes del `PLAN_MAESTRO.md` y `ESPECIFICACION-*.md`. Ejecutar el test y verificar que falla por ausencia de implementación.>
* **T-02 (`🟢 GREEN` — Implementación Mínima Quirúrgica):** <Implementar la lógica en `<ruta-producción>` (máximo 2 a 4 archivos) con el código estrictamente necesario (*YAGNI*) para que las pruebas de `T-01` pasen al 100% en verde.>
* **T-03 (`🔵 REFACTOR` — Pureza Arquitectónica y Reglas):** <Refactorizar y limpiar el código manteniendo el 100% de los tests en verde, verificando cumplimiento estricto de `rules/` (cero `.block()`, dominio puro, Signals/OnPush, BLoC inmutable, Pydantic v2, `@spec`).>
*(Nota: Si es la Fase 0N del 🛡️🐠 Pez Dorado Auditor, las tareas son de solo lectura: `T-01` Lente 1 Cero Drift EGM y Verificación de Cobertura TDD real, `T-02` Lente 2 Pureza Arquitectónica `rules/`, `T-03` Lente 3 Cloudflare Security Audit `confirmed`/`needs_validation`/`rejected`).*

### 2.2 Qué NO hacer (Reglas de Contención del Pez Dorado)
* Prohibido escribir código de producción sin haber escrito antes su prueba unitaria (`🔴 RED`).
* Prohibido tocar archivos fuera de la tabla `1.4` o saltarse el orden secuencial de fases.
* Prohibido adivinar reglas de negocio: si surge una duda durante la fase, registrar `DP-XX` en `DECISIONES_PENDIENTES.md` y preparar una sub-fase `FASE-XXB` cuando se resuelva.

### 2.3 Criterios de aceptación
- [ ] Pruebas unitarias escritas primero (`🔴 RED`) alineadas con los escenarios Given/When/Then.
- [ ] Implementación completada llevando la suite al 100% en verde (`🟢 GREEN`).
- [ ] Refactorización limpia cumpliendo las reglas de arquitectura (`🔵 REFACTOR`).

### 2.4 Checklist de calidad
- [ ] Compilación limpia sin errores ni warnings.
- [ ] Cobertura de pruebas unitarias de los componentes tocados $\ge 90\%$ con aserciones reales.
- [ ] Estructuras inmutables y tipado estricto (cero `any` o tipos genéricos no tipados).
- [ ] Cumplimiento de reglas de arquitectura (`rules/`) y fronteras de seguridad.

---

## 3. ORDEN DE EJECUCIÓN (CICLO TDD + RELEVO AUTÓNOMO ENTRE PECES)

| Paso | Acción del Pez Dorado en Turno | Resultado esperado |
| :---: | :--- | :--- |
| **P-01** | Leer `ESTADO.md`, `DECISIONES_PENDIENTES.md`, `PLAN_MAESTRO.md` y `RESULTADO-FASE-XX-1.md` | Confirmar turno secuencial, hallazgos previos y `0` bloqueos `🔴 ABIERTA` |
| **P-02** | **Ejecutar `T-01 (🔴 RED)`:** Escribir tests unitarios primero y correr suite | Fallo controlado que demuestra que el test valida el contrato |
| **P-03** | **Ejecutar `T-02 (🟢 GREEN)` y `T-03 (🔵 REFACTOR)`:** Implementar y depurar contra `rules/` | 100% de pruebas unitarias y validadores de arquitectura en verde |
| **P-04** | Si surgió una duda bloqueante a mitad de fase: registrar `DP-XX` en `DECISIONES_PENDIENTES.md` | Trazabilidad sin asunciones; al resolverse se creará `FASE-XXB` |
| **P-05** | **Escribir `docs/sdd/resultados/RESULTADO-FASE-XX.md`** (con métricas TDD y hallazgos `H-XX`) | Evidencia real para el siguiente Pez Dorado |
| **P-06** | **Actualizar `docs/sdd/plan/ESTADO.md`:** marcar fase `🟢 COMPLETADA` (o registrar `FASE-XXB`) | Tablero al día por si el desarrollador decide parar por hoy |
| **P-07** | **RELEVO AUTÓNOMO (Sin el Elefante):** Guiándose del `PLAN_MAESTRO.md` y los hallazgos `H-XX`, **este Pez crea `docs/sdd/fases/FASE-XX+1.md` (o `FASE-XXB.md`) y `docs/sdd/prompts/PROMPT-FASE-XX+1.md`** | El siguiente Pez Dorado tiene su fase y prompt de 7 bloques listos para arrancar hoy o mañana en 30s |
| **P-08** | Proponer commit semántico al usuario | Listo para integración |
```
