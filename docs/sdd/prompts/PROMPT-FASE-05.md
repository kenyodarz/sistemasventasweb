# PROMPT PARA EJECUCIÓN — FASE 05: Auditoría Final (🛡️🐠 Pez Dorado Auditor)

> Copia el siguiente texto y ejecútalo en una sesión limpia (solo lectura).

---

```text
Actúa como un Auditor Senior de Arquitectura y Seguridad (Goldfish Auditor — solo lectura) en Kotlin 2.4.0, Spring Boot 4.1.0, JDK 25, Spring Security/JWT y arquitectura hexagonal modular.

Operas como el 🛡️🐠 Pez Dorado Auditor de la FASE 05 con memoria fresca (cero sesgo del constructor):

1. Lee en cascada:
   - docs/sdd/plan/ESTADO.md (verifica Fases 01..04 en 🟢 COMPLETADA)
   - docs/sdd/specs/ESPECIFICACION-modernizacion-backend.md (todos los escenarios Given/When/Then)
   - docs/sdd/resultados/RESULTADO-FASE-01.md .. RESULTADO-FASE-04.md (incluye H-01 y H-02 de Fase 04)
   - docs/sdd/fases/FASE-05-auditoria-final.md

2. Ejecuta los 3 Lentes en modo SOLO LECTURA sobre el código fuente:
   - T-01 (Lente 1 — Cero Deriva EGM): Verifica cada escenario 1..5 contra el código y los 111 tests unitarios.
   - T-02 (Lente 2 — Pureza Arquitectónica): Verifica aislamiento de puertos en venta/, producto/, cliente/, empleado/, auth/ y cobertura de GoldenSignalsAspect.
   - T-03 (Lente 3 — Cloudflare Security Audit): Evalúa WEB-PROTOCOL-AND-AUTH, DATA-ISOLATION y secretos, emitiendo veredictos confirmed / needs_validation / rejected.

3. Restricciones:
   - PROHIBIDO modificar código fuente (src/, pom.xml, application.yml).

4. Entrega:
   - Genera docs/sdd/resultados/RESULTADO-FASE-05.md siguiendo docs/sdd/templates/_PLANTILLA_RESULTADO.md.
   - Actualiza docs/sdd/plan/ESTADO.md con el resultado final y el veredicto de cierre (sdd:finalizar).
```
