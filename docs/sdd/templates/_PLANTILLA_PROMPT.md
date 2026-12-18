# PLANTILLA OBLIGATORIA: PROMPT PARA EJECUCIÓN DE FASE (CANÓNICO — PEZ DORADO SECUENCIAL CON TDD, SUB-FASES XXB & RETOMA INTER-DÍA)

> **PROPÓSITO:** Esta plantilla define la estructura EXACTA e INQUEBRANTABLE que el Elefante (solo para `PROMPT-FASE-01.md`) y luego **cada Pez Dorado al cerrar su fase** (para `PROMPT-FASE-02.md..0N.md` o sub-fases `PROMPT-FASE-XXB.md`) DEBE utilizar para generar `docs/sdd/prompts/PROMPT-FASE-XX.md` y presentarlo en el chat.
>
> 🐠 **RELEVO AUTÓNOMO ENTRE PECES (SIN EL ELEFANTE), TDD Y CONTINUIDAD "PARAR HOY Y RETOMAR MAÑANA":**
> 1. **El Elefante ya no interviene después de crear la `FASE-01`:** Cada Pez Dorado (`Goldfish`) trabaja en **estricto orden secuencial** guiándose del `PLAN_MAESTRO.md`, actualiza `ESTADO.md`, registra hallazgos en `RESULTADO-FASE-XX.md` o dudas en `DECISIONES_PENDIENTES.md`, y **él mismo crea la siguiente fase (`FASE-XX+1.md` o la sub-fase `FASE-XXB.md`) y su prompt**.
> 2. **Desarrollo guiado por TDD (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`):** Para máxima precisión con contexto cero, el Pez Dorado escribe primero el test que falla (`🔴 RED`), luego la implementación mínima (`🟢 GREEN`) y finalmente refactoriza contra `rules/` (`🔵 REFACTOR`).
> 3. **Parar Hoy y Retomar Mañana en 30s:** Si el desarrollador decide parar por hoy al cerrar la fase, mañana abre una sesión limpia, pega este prompt y retoma exactamente donde lo dejó.

---

# PROMPT PARA EJECUCIÓN — FASE [XX / XXB]: [Nombre Descriptivo de la Fase]

> Copia el siguiente texto y ejecútalo como instrucción para el agente de IA en una sesión limpia (hoy o al retomar mañana).

---

```text
Actúa como un desarrollador experto guiado por TDD (o Auditor de Seguridad y Arquitectura Goldfish si esta es la Fase 0N de auditoría) en [Stack y Versión, ej. Angular 22 / Java 21 Spring Boot 4.x / Python 3.12 / Flutter 3.x / Elixir OTP], arquitectura limpia, [Buenas prácticas del stack, ej. TypeScript estricto y Signals / Reactive WebFlux / Pydantic v2] y los estándares corporativos de Bancolombia.

Operas como el Pez Dorado (Goldfish) de la FASE [XX] en estricto orden secuencial y con memoria fresca (el Elefante ya se retiró; tu guía maestra son los artefactos en docs/sdd/). Vamos a ejecutar la FASE [XX] del Plan Maestro de [Nombre de la Iniciativa] del proyecto [Nombre del Proyecto/Microservicio]:

1. Lee obligatoriamente en cascada antes de iniciar cualquier cambio (Protocolo de Retome en 30 Segundos):
   - docs/sdd/plan/ESTADO.md (verifica que la fase previa esté 🟢 COMPLETADA y que la FASE [XX] sea el turno activo)
   - docs/sdd/plan/DECISIONES_PENDIENTES.md
   - docs/sdd/specs/ESPECIFICACION-[iniciativa].md (EL QUÉ permanente y criterios Given/When/Then)
   - docs/sdd/plan/PLAN_MAESTRO.md (EL CÓMO Y CON QUÉ global)
   - docs/sdd/fases/FASE-[XX]-[nombre].md y el resultado previo docs/sdd/resultados/RESULTADO-FASE-[XX-1].md (para incorporar hallazgos H-XX dejados por el Pez anterior)
   - rules/[stack]-rules.md (y references/goldfish-auditor-and-security.md si esta fase es de auditoría)
   - COMMIT_MESSAGE_CONVENTION.md (o COMMIT_RULES.md)

2. Control de Decisiones Bloqueantes y Sub-fases (FASE-[XX]B):
   - Si existen decisiones en docs/sdd/plan/DECISIONES_PENDIENTES.md en estado 🔴 ABIERTA que bloqueen esta fase, o si la fase anterior no está en 🟢 COMPLETADA, DETENTE de inmediato y consulta al usuario.
   - Si durante la ejecución surge una duda funcional o de contrato no cubierta en la Spec, NO adivines: regístrala como nueva DP-XX en DECISIONES_PENDIENTES.md; si parte de la fase requiere esa respuesta, deja preparada o crea la sub-fase `FASE-[XX]B` y su `PROMPT-FASE-[XX]B.md` al resolverse la duda.

3. Ejecuta quirúrgicamente las tareas técnicas T-01...T-NN de docs/sdd/fases/FASE-[XX]-[nombre].md aplicando estrictamente el ciclo TDD (🔴 RED -> 🟢 GREEN -> 🔵 REFACTOR):
   - [Detalle T-01 (🔴 RED — Test-First): Ruta exacta del archivo de prueba a crear/modificar primero con los escenarios Given/When/Then. Verificar que falla antes de implementar la lógica]
   - [Detalle T-02 (🟢 GREEN — Implementación Mínima): Ruta exacta de los 2 a 4 archivos de producción y responsabilidad puntual para hacer pasar los tests de T-01 al 100% en verde]
   - [Detalle T-03 (🔵 REFACTOR — Pureza Arquitectónica): Limpieza, tipado inmutable, integraciones y cumplimiento estricto de rules/ manteniendo los tests en verde]
   *(Nota: Si es la Fase 0N del Pez Dorado Auditor, ejecuta en solo lectura: T-01 Lente 1 EGM Drift Check + Auditoría de Cobertura TDD real, T-02 Lente 2 Pureza Arquitectónica rules/, T-03 Lente 3 Cloudflare Security Audit con veredictos confirmed / needs_validation / rejected).*

4. Asegúrate de cumplir con todas las restricciones de arquitectura, TDD, seguridad y contención:
   - Prohibido escribir lógica de producción sin antes tener su test unitario escrito en el paso 🔴 RED.
   - Modificar EXCLUSIVAMENTE los archivos autorizados en la fase (máximo 2 a 4 archivos de lógica; o solo lectura si eres el Pez Dorado Auditor). Prohibido tocar código fuera de alcance.
   - [Restricciones técnicas del stack heredadas de rules/, ej. inyección con inject(), señales reactivas, cero any, estructuras inmutables, cero .block()].
   - Respetar las fronteras de confianza (trust boundaries), cero exposición de PII/secretos en logs y manejo defensivo de errores.
   - No agregar dependencias externas sin justificación y respetar las reglas Git (no cambiar de rama ni hacer commits automáticos).

5. Ejecuta y valida localmente el ciclo TDD:
   - [Comando de ejecución de pruebas unitarias para comprobar 🔴 RED -> 🟢 GREEN, ej. ./gradlew test / npm test / flutter test / pytest / mix test]
   - [Comando de compilación y validación arquitectónica en 🔵 REFACTOR, ej. ./gradlew build validateStructure / npm run build / poetry run check]
   - Verificar que el 100% de las pruebas estén en verde (cobertura >= 90%) y la compilación esté libre de errores.

6. Aplica la Regla del Doble Artefacto y Relevo Autónomo entre Peces (Sin el Elefante — Listo para Parar Hoy o Continuar Mañana):
   - Genera docs/sdd/resultados/RESULTADO-FASE-[XX].md siguiendo obligatoriamente docs/sdd/templates/_PLANTILLA_RESULTADO.md, documentando las métricas TDD reales, cualquier hallazgo técnico (H-01..H-NN) que deba conocer el siguiente Pez y los veredictos si es Fase Auditora.
   - Actualiza docs/sdd/plan/ESTADO.md cambiando la FASE [XX] a 🟢 COMPLETADA (y actualizando DECISIONES_PENDIENTES.md si se resolvió o abrió alguna DP-XX).
   - Guiándote de docs/sdd/plan/PLAN_MAESTRO.md y de los hallazgos descubiertos en esta fase, TÚ MISMO (como Pez saliente) debes crear la siguiente fase en disco:
     * Si quedó un remanente por una decisión DP-XX recién resuelta, crea la sub-fase `docs/sdd/fases/FASE-[XX]B-[nombre].md` y `docs/sdd/prompts/PROMPT-FASE-[XX]B.md`.
     * En flujo normal, crea `docs/sdd/fases/FASE-[XX+1]-[nombre].md` (siguiendo docs/sdd/templates/_PLANTILLA_FASE.md con sus pasos TDD 🔴 RED -> 🟢 GREEN -> 🔵 REFACTOR) y su correspondiente `docs/sdd/prompts/PROMPT-FASE-[XX+1].md` para que el siguiente Pez Dorado pueda ejecutarlo hoy o mañana al retomar en 30 segundos.

7. Presenta en el chat el resumen de lo implementado, el prompt canónico de 7 bloques recién creado para la siguiente fase y el mensaje de commit bajo la convención corporativa:
   `[tipo]([scope]): [descripción imperativa en español y minúsculas]`
```

---

## 📋 Anatomía de los 7 Bloques Inquebrantables del Prompt Canónico

| Bloque | Nombre | Contenido Exigido |
| :---: | :--- | :--- |
| **B-1** | **Rol TDD y Aislamiento Goldfish** | Define el perfil senior guiado por TDD y declara que opera como el Pez Dorado secuencial de la Fase `XX` (sin intervención del Elefante). |
| **B-2** | **Lectura Obligatoria en Cascada (Retome en 30s)** | Lista taxativa de archivos a leer (`ESTADO.md`, `DECISIONES_PENDIENTES.md`, `ESPECIFICACION-*.md`, `PLAN_MAESTRO.md`, `FASE-XX.md`, `RESULTADO-FASE-XX-1.md`, `rules/` y convención de commits). |
| **B-3** | **Check de Bloqueos (`DP-XX`) y Sub-fases (`FASE-XXB`)** | Instrucción de parada ante `DP-XX` en `🔴 ABIERTA` y protocolo para registrar nuevas dudas y ramificar en una sub-fase `FASE-XXB` sin adivinar. |
| **B-4** | **Tareas Técnicas en Ciclo TDD (`T-01..T-NN`)** | Enumeración explícita dividida en **`T-01 (🔴 RED: Test-First)`**, **`T-02 (🟢 GREEN: Implementación Mínima)`** y **`T-03 (🔵 REFACTOR: Pureza rules/)`** con rutas exactas. |
| **B-5** | **Restricciones de Arquitectura, TDD, Seguridad y Contención** | Prohibición de código sin test previo, regla de 2 a 4 archivos, fronteras de confianza y tipado estricto. |
| **B-6** | **Comandos de Validación TDD** | Comandos reales para verificar la transición `🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR` al 100% verde. |
| **B-7** | **Relevo Autónomo (Doble Artefacto Stop & Resume) y Commit** | `RESULTADO-FASE-XX.md` (con hallazgos `H-XX`), actualización de `ESTADO.md` y creación autónoma por este Pez de `FASE-XX+1.md` (o `FASE-XXB.md`) + su `PROMPT` listo para hoy o mañana. |
