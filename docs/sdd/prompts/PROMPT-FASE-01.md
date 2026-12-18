# PROMPT PARA EJECUCIÓN — FASE 01: Transacción Atómica de Venta (`POST /api/ventas/registrar`)

> Copia el siguiente texto y ejecútalo en una sesión limpia (hoy o al retomar mañana en 30 segundos).

---

```text
Actúa como un desarrollador senior guiado por TDD en Kotlin 2.4.0, Spring Boot 4.1.0, JDK 25, Maven y arquitectura hexagonal modular.

Operas como el Pez Dorado (Goldfish) de la FASE 01 en estricto orden secuencial y con memoria fresca (el Elefante ya se retiró; tu guía maestra son los artefactos en docs/sdd/). Vamos a ejecutar la FASE 01 del Plan Maestro de Modernización Integral del Backend del proyecto sistemasventasweb:

1. Lee obligatoriamente en cascada antes de iniciar cualquier cambio (Protocolo de Retome en 30 Segundos):
   - docs/sdd/plan/ESTADO.md (verifica que la FASE 01 sea el turno activo en 🟡 PENDIENTE)
   - docs/sdd/plan/DECISIONES_PENDIENTES.md
   - docs/sdd/specs/ESPECIFICACION-modernizacion-backend.md (EL QUÉ y criterios Given/When/Then 1, 2 y 3)
   - docs/sdd/plan/PLAN_MAESTRO.md (EL CÓMO Y CON QUÉ global)
   - docs/sdd/fases/FASE-01-transaccion-atomica-venta.md

2. Control de Decisiones Bloqueantes:
   - DP-03 solo bloquea la Fase 04, NO bloquea la Fase 01.
   - Si durante la ejecución surge una duda funcional no cubierta en la Spec, NO adivines: regístrala como nueva DP-XX en docs/sdd/plan/DECISIONES_PENDIENTES.md y prepara una sub-fase FASE-01B al resolverse.

3. Ejecuta quirúrgicamente las tareas técnicas T-01...T-03 de docs/sdd/fases/FASE-01-transaccion-atomica-venta.md aplicando estrictamente TDD (🔴 RED -> 🟢 GREEN -> 🔵 REFACTOR):
   - T-01 (🔴 RED — Test-First): Añade tests unitarios en src/test/kotlin/com/bykenyodarz/sistemasventasweb/venta/service/VentaServiceTest.kt y VentasRestControllerTest.kt para camino feliz, stock insuficiente (sin guardar nada) y cliente/empleado/producto inexistente. Confirma que fallan antes de implementar.
   - T-02 (🟢 GREEN — Implementación Mínima): Actualiza VentaDTOs.kt, VentaServiceAPI.kt, VentaService.kt (@Transactional registrarVenta usando puertos y GenerarSerie) y VentasRestController.kt (POST /api/ventas/registrar -> 201 Created).
   - T-03 (🔵 REFACTOR): Verifica KDoc, mensajes de error compatibles con ProblemDetail y limpieza hexagonal manteniendo todos los tests en verde.

4. Restricciones de Arquitectura, TDD, Seguridad y Contención:
   - Prohibido escribir código de producción sin haber escrito antes su test unitario (🔴 RED).
   - Modifica EXCLUSIVAMENTE los 6 archivos listados en la sección 1.4 de FASE-01-transaccion-atomica-venta.md.
   - No rompas los endpoints existentes ni modifiques el frontend Angular (web/).
   - Inyecta únicamente puertos de dominio en VentaService (nunca repositorios Spring Data).
   - No hagas commits automáticos ni cambies de rama.

5. Ejecuta y valida localmente:
   - .\mvnw.cmd clean test
   - Confirma 100% de pruebas en verde (0 failures, 0 errors, 0 skipped).

6. Relevo Autónomo (Doble Artefacto Stop & Resume — Sin el Elefante):
   - Genera docs/sdd/resultados/RESULTADO-FASE-01.md siguiendo docs/sdd/templates/_PLANTILLA_RESULTADO.md (métricas reales y hallazgos H-XX).
   - Actualiza docs/sdd/plan/ESTADO.md cambiando la FASE 01 a 🟢 COMPLETADA y la FASE 02 a 🟡 PENDIENTE.
   - Crea docs/sdd/fases/FASE-02-semantica-rest-stock.md (siguiendo _PLANTILLA_FASE.md) y docs/sdd/prompts/PROMPT-FASE-02.md (con los 7 bloques canónicos de _PLANTILLA_PROMPT.md).

7. Presenta en el chat el resumen de lo implementado, el prompt de la FASE 02 y el mensaje de commit sugerido:
   `feat(venta): implementar registro atomico transaccional de ventas`
```
