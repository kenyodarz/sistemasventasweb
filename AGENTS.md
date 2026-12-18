# AGENTS.md - Directivas de Proyecto Bancolombia

Este archivo contiene el contexto del repositorio y las instrucciones maestras para agentes de IA (Cursor, Claude Code, Antigravity, Copilot).

<!-- BANCOLOMBIA:SKILL:java-sdd-workflow:START -->
## 📋 Metodología SDD (Spec-Driven Development) - Java (Spring Boot & Clean Architecture)

> **Skill Activa:** java-sdd-workflow (v3.0.0 — Elephant-Goldfish & Security Audit Edition)  
> **Directorio de Trabajo:** docs/sdd/  
> **Comandos Rápidos:** sdd:brainstorm, sdd:wizard, sdd:plan, sdd:fase, sdd:prompt, sdd:cerrar-fase, sdd:audit, sdd:drift, sdd:finalizar

### 1. Flujo Estructural SDD v3.0 (Elefante -> Peces Constructores en Orden -> Pez Dorado Auditor)
* **🐘 El Elefante — Paso 0 (Brainstorming Crítico), Especificación (EL QUÉ), Plan Maestro (EL CÓMO) y Retiro tras FASE-01:** Antes de escribir código, inspeccionar el repositorio, leer ules/ (spring-rules.md, ALL_ARCHITECTURE_RULES.md), aplicar *Stress-Testing / No Glazing* (Google EGM), hacer **1 sola pregunta por turno** y contrastar 2–3 enfoques técnicos. El Elefante genera ESPECIFICACION-*.md (permanente), PLAN_MAESTRO.md, ESTADO.md, DECISIONES_PENDIENTES.md y **SOLO crea FASE-01.md + PROMPT-FASE-01.md**; luego se retira y ya no interviene más.
* **🐠 Relevo Autónomo de Peces Dorados Constructores con TDD y Sub-fases FASE-XXB (docs/sdd/fases/FASE-01..0N-1.md):** Trabajan **estrictamente en orden secuencial** guiándose del PLAN_MAESTRO.md en lotes de **2 a 4 archivos** mediante **TDD (🔴 RED -> 🟢 GREEN -> 🔵 REFACTOR)**. Si surge una duda, la anotan en DECISIONES_PENDIENTES.md (DP-XX) y al resolverse crean la sub-fase **FASE-XXB.md + PROMPT-FASE-XXB.md**. Al cerrar su fase en verde, **es el propio Pez saliente quien registra hallazgos en RESULTADO-FASE-XX.md, actualiza ESTADO.md y crea la siguiente fase (FASE-XX+1.md y PROMPT-FASE-XX+1.md)**.
* **⏱️ Continuidad "Parar Hoy y Retomar Mañana" (Prompt Canónico de 7 Bloques):** Cada PROMPT-FASE-XX.md (bajo los 7 bloques de _PLANTILLA_PROMPT.md) y el tablero docs/sdd/plan/ESTADO.md están diseñados para que si el desarrollador decide parar por el día de hoy al cerrar una fase, mañana pueda abrir una sesión limpia y retomar donde lo dejó en menos de 30 segundos.
* **🛡️🐠 El Pez Dorado Auditor (Fase 0N / sdd:audit / sdd:drift):** Al concluir las fases constructivas, un Pez Dorado en contexto cero y solo lectura audita **1) Cero Drift (EGM)** contra ESPECIFICACION-*.md, **2) Pureza Arquitectónica (ules/)** y **3) Fronteras de Confianza (Cloudflare Security Audit)** emitiendo veredictos confirmed, 
eeds_validation o ejected en RESULTADO-FASE-0N.md.
* **Higiene de Cierre (sdd:finalizar):** Al completar todas las fases (🟢 COMPLETADA), conservar la Especificación en docs/sdd/specs/ y limpiar o archivar en docs/sdd/historico/ las fases, prompts y resultados transitorios.

### 2. Reglas de Arquitectura (Java (Spring Boot & Clean Architecture))
* **Dominio Puro:** domain/model y domain/usecase sin dependencias técnicas ni anotaciones de frameworks (cero Jackson, Spring o persistencia en el dominio).
* **Reactividad:** Spring WebFlux sin bloqueos (Mono/Flux), cero .block().
* **Serialización:** Jackson 3 (JsonMapper) en lugar de ObjectMapper.
* **Inmutabilidad:** Java ecord para modelos y DTOs.
<!-- BANCOLOMBIA:SKILL:java-sdd-workflow:END -->
