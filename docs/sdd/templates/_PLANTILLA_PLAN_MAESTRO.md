# PLANTILLA OBLIGATORIA: PLAN MAESTRO (EL CÓMO Y CON QUÉ — HOJA DE RUTA DEL ELEFANTE PARA LOS PECES DORADOS)

> Copia este archivo para generar cada `docs/sdd/plan/PLAN_MAESTRO.md`.  
> **Propósito (`EL CÓMO Y CON QUÉ`):** Mientras la Especificación (`docs/sdd/specs/ESPECIFICACION-*.md`) define **QUÉ** se quiere hacer, el **Plan Maestro SIEMPRE EXISTE** como la brújula técnica que el **Elefante** deja escrita antes de retirarse.  
> **Cómo lo usan los Peces Dorados:** El Elefante diseña este Plan Maestro y **solo crea los archivos de la `FASE-01` (`FASE-01.md` + `PROMPT-FASE-01.md`)**. A partir de ese momento el Elefante ya no interviene: cada **Pez Dorado (`Goldfish`)** lee este `PLAN_MAESTRO.md`, ejecuta su fase con **TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`)**, registra sus hallazgos en `RESULTADO-FASE-XX.md` y **él mismo crea los archivos de la siguiente fase (`FASE-XX+1.md` o una sub-fase `FASE-XXB.md` si surgió y se resolvió una `DP-XX`)**.

---

```markdown
# Plan Maestro — <Título del Plan / Funcionalidad>

> **Versión:** 3.0 (Elephant-Goldfish, TDD & Security Audit Edition) · **Fecha:** AAAA-MM-DD  
> **Reglas Rectoras (`rules/`):** <ej. `rules/spring-rules.md`, `rules/ALL_ARCHITECTURE_RULES.md`, Clean Architecture Bancolombia>  
> **Especificación Funcional Base (`EL QUÉ`):** `docs/sdd/specs/ESPECIFICACION-<iniciativa>.md`

---

## 1. Estrategia Técnica de Implementación y TDD (`EL CÓMO Y CON QUÉ` — Síntesis del Elefante)

<Resumen del enfoque técnico seleccionado en el Paso 0 (Brainstorming con escrutinio crítico): patrones, tecnologías del stack, estrategia de pruebas unitarias TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`), adaptadores y decisiones arquitectónicas para materializar la Especificación respetando estrictamente `rules/`.>

---

## 2. Diagnóstico del Código Actual e Impacto por Capas

<Inventario estructurado de los archivos/módulos reales del repositorio que serán creados o modificados (`D-01`, `D-02`...) junto con sus archivos de prueba TDD.>

| ID | Capa Arquitectónica | Componente / Ruta de Producción (`🟢 GREEN`) | Archivo de Prueba TDD (`🔴 RED`) | Acción Técnica (`CÓMO y CON QUÉ`) |
| :---: | :--- | :--- | :--- | :--- |
| **D-01** | `domain/model` | `ruta/al/modelo` | `ruta/al/test` | <Crear Record/Entidad inmutable y Puerto Gateway> |
| **D-02** | `domain/usecase` | `ruta/al/usecase` | `ruta/al/usecase_test` | <TDD: Test de escenarios Given/When/Then primero, luego lógica pura> |
| **D-03** | `infrastructure/...` | `ruta/al/adaptador` | `ruta/al/adaptador_test` | <TDD: Test de contrato/mapeo primero, luego adaptador técnico> |

---

## 3. Arquitectura Técnica Objetivo (Componentes y Capas)

```mermaid
flowchart TD
    A[Entry Point / UI] --> B[Caso de Uso / Store]
    B --> C[Puerto de Dominio / Contrato]
    D[Driven Adapter / Infraestructura] -. implementa .-> C
```

---

## 4. Mapa Secuencial de Fases para Peces Dorados (Relevo Autónomo + TDD + Sub-fases `XXB`)

> ⚠️ **REGLA DE RELEVO AUTÓNOMO (SIN EL ELEFANTE):**
> 1. **El Elefante** crea este `PLAN_MAESTRO.md`, el `ESTADO.md`, `DECISIONES_PENDIENTES.md` y **únicamente `FASE-01.md` + `PROMPT-FASE-01.md`**. Luego se retira.
> 2. **Los Peces Dorados (`Goldfish`)** trabajan en **estricto orden secuencial (`Fase 01` -> `Fase 02` -> ... -> `Fase 0N`)** aplicando **TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`)**.
> 3. **Quién crea la siguiente fase:** Al cerrar la `Fase XX`, **es el propio Pez de la `Fase XX`** quien lee este mapa, incorpora sus hallazgos (`H-XX`) y crea `FASE-XX+1.md` y `PROMPT-FASE-XX+1.md` (listos para ejecutarse hoy o mañana al retomar).
> 4. **Ramificación en Sub-fases (`FASE-XXB`):** Si a un Pez le surge una duda bloqueante, la anota en `DECISIONES_PENDIENTES.md` (`DP-XX`); cuando se resuelve, el Pez crea la sub-fase **`FASE-XXB.md` + `PROMPT-FASE-XXB.md`** para completarla antes de pasar a `FASE-XX+1`.

```
[🐘 Elefante] Diseña Spec + Plan Maestro y deja creada SOLO la Fase 01
    │
    ▼
[Fase 01 - 🐠 Pez Constructor (TDD)] <Nombre Fase 01: ej. Modelos de Dominio y Puertos>
    │  ├── (Si surge duda DP-XX -> al resolverse el Pez crea [Fase 01B - 🐠 Sub-fase TDD])
    │  └── Al cerrar en verde: el Pez 01 crea FASE-02.md + PROMPT-FASE-02.md
    ▼
[Fase 02 - 🐠 Pez Constructor (TDD)] <Nombre Fase 02: ej. Caso de Uso y Pruebas Unitarias>
    │  └── Al cerrar en verde: el Pez 02 crea FASE-03.md + PROMPT-FASE-03.md
    ▼
[Fase 03 - 🐠 Pez Constructor (TDD)] <Nombre Fase 03: ej. Adaptador de Infraestructura / Entry Point>
    │  └── Al cerrar en verde: el Pez 03 crea FASE-0N.md + PROMPT-FASE-0N.md
    ▼
[Fase 0N - 🛡️🐠 Pez Dorado Auditor] Certificación Cero Drift (EGM), Cobertura TDD, Arquitectura y Seguridad (Cloudflare)
```

### Detalle Guía de Fases (Para que cada Pez construya la siguiente):

### **Fase 01 (🐠 Pez Constructor 01 — Creada por el Elefante) — <Nombre de la Fase>**
* **Objetivo Técnico:** <Qué capa o pieza técnica se construye en esta fase.>
* **Ciclo TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`):** <Qué tests se escriben primero y qué 2 a 4 archivos de lógica los hacen pasar.>
* **Entregable y Relevo:** <Compilación y tests en verde + creación autónoma de `FASE-02.md` y `PROMPT-FASE-02.md` (o `FASE-01B` si hubo `DP-XX`).>

### **Fase 02 (🐠 Pez Constructor 02 — A ser creada por el Pez 01 al cerrar) — <Nombre de la Fase>**
* **Objetivo Técnico:** <Qué capa o pieza técnica se construye en esta fase.>
* **Ciclo TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`):** <Qué tests se escriben primero y qué 2 a 4 archivos de lógica los hacen pasar.>
* **Entregable y Relevo:** <Compilación y tests en verde + creación autónoma de `FASE-03.md` y `PROMPT-FASE-03.md`.>
* **Dependencias:** Fase 01 (y `01B` si existió) en `🟢 COMPLETADA`.

### **Fase 0N (🛡️🐠 Pez Dorado Auditor — A ser creada por el último Pez Constructor) — Auditoría Cero Drift (EGM), TDD, Arquitectura y Seguridad (Cloudflare)**
* **Objetivo Técnico:** Auditar con **contexto cero (sin sesgo del constructor)** todo el código y los tests TDD de las Fases `01..0N-1` contra `docs/sdd/specs/ESPECIFICACION-<iniciativa>.md`, `rules/` y las clases de ataque de **Cloudflare Security Audit** (`references/goldfish-auditor-and-security.md`).
* **Entregable Verificable:** `RESULTADO-FASE-0N.md` certificando **0 Drift**, cobertura TDD real ($\ge 90\%$) y veredictos de seguridad (`confirmed`, `needs_validation`, `rejected`) sin bloqueantes abiertos.
* **Dependencias:** Todas las fases constructivas en `🟢 COMPLETADA`.

---

## 5. Métricas de Éxito y Validación Arquitectónica Global

1. **Disciplina TDD y Build:** 100% de las fases constructivas ejecutadas bajo `🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR` con build limpio.
2. **Cobertura y Pruebas:** $\ge 90\%$ de cobertura en lógica de negocio/dominio; 100% de escenarios Given/When/Then respaldados por tests unitarios en verde.
3. **Cumplimiento de Reglas (`rules/`):** Cero violaciones de arquitectura (ArchUnit / `validateStructure` / BlockHound / Linters / SonarQube).
4. **Certificación del Pez Dorado Auditor (`Fase 0N` / `sdd:audit`):** Cero deriva frente a la Spec (`0 Drift`) y cero vulnerabilidades `confirmed` sin remediar según el motor de Cloudflare Security Audit.
5. **Cierre del Ciclo (`sdd:finalizar`):** Una vez completadas todas las fases (`🟢 COMPLETADA`), actualizar el estado de `docs/sdd/specs/ESPECIFICACION-<iniciativa>.md` a `🟢 IMPLEMENTADA` y limpiar o archivar los artefactos tácticos de construcción.
```
