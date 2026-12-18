# PROMPT PARA EJECUCIÓN — FASE 03: Migraciones Versionadas con Flyway

> Copia el siguiente texto y ejecútalo en una sesión limpia (hoy o al retomar mañana en 30 segundos).

---

```text
Actúa como un desarrollador senior en Kotlin 2.4.0, Spring Boot 4.1.0, JDK 25, MySQL 8+, Flyway y arquitectura hexagonal modular.

Operas como el Pez Dorado (Goldfish) de la FASE 03 en estricto orden secuencial y con memoria fresca. Vamos a ejecutar la FASE 03 del Plan Maestro de Modernización Integral del Backend del proyecto sistemasventasweb:

1. Lee obligatoriamente en cascada:
   - docs/sdd/plan/ESTADO.md (verifica que FASE 02 esté 🟢 COMPLETADA y FASE 03 sea el turno activo)
   - docs/sdd/plan/DECISIONES_PENDIENTES.md
   - docs/sdd/plan/PLAN_MAESTRO.md
   - docs/sdd/fases/FASE-03-migraciones-flyway.md y docs/sdd/resultados/RESULTADO-FASE-02.md (H-01)
   - src/main/resources/query.sql y los 5 archivos *Data.kt

2. Control de Decisiones Bloqueantes:
   - DP-03 solo bloquea la Fase 04, NO bloquea la Fase 03.

3. Ejecuta las tareas T-01...T-05 de FASE-03-migraciones-flyway.md:
   - Añade Flyway (flyway-core + flyway-mysql o starter de Boot 4.1) en pom.xml.
   - Crea src/main/resources/db/migration/V1__init_schema.sql alineado con los @Table/@Column reales de *Data.kt.
   - Crea src/main/resources/db/migration/V2__seed_data.sql basado en query.sql.
   - Habilita spring.flyway en src/main/resources/application.yml con baseline-on-migrate: true.

4. Restricciones:
   - Modifica EXCLUSIVAMENTE los 4 archivos listados en FASE-03-migraciones-flyway.md.
   - No elimines query.sql todavía ni modifiques el frontend Angular.

5. Valida localmente:
   - .\mvnw.cmd clean test (100% en verde, 106/106 tests).

6. Relevo Autónomo:
   - Crea docs/sdd/resultados/RESULTADO-FASE-03.md.
   - Actualiza docs/sdd/plan/ESTADO.md (Fase 03 🟢 COMPLETADA; Fase 04 🔴 BLOQUEADA si DP-03 sigue abierta o 🟡 PENDIENTE si ya se resolvió).
   - Prepara docs/sdd/fases/FASE-04-seguridad-jwt.md y docs/sdd/prompts/PROMPT-FASE-04.md (7 bloques).

7. Presenta el resumen, el estado de DP-03 y el mensaje de commit sugerido:
   `feat(db): incorporar migraciones versionadas con Flyway`
```
