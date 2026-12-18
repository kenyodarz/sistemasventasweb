# FASE 03 — Migraciones Versionadas de Base de Datos con Flyway

> **Rol Agéntico:** 🐠 Pez Dorado Constructor  
> **Creada por:** 🐠 Pez Dorado de la FASE 02 al cerrar su turno  
> **Estado:** 🟡 PENDIENTE · **Orden Secuencial (Depende de):** FASE 02 (`🟢 COMPLETADA`, 106/106 tests) · **Riesgo:** Medio  
> **Commit al cerrar:** `feat(db): incorporar migraciones versionadas con Flyway`  
> **Siguiente fase en la cadena:** `FASE-04-seguridad-jwt.md` (requiere resolver `DP-03` antes de arrancar)

---

## 1. CONTEXTO
Las fases 01 y 02 dejaron listos `POST /api/ventas/registrar` y `PATCH /api/productos/{id}/stock` (**106/106 tests en verde**). El hallazgo `H-01` confirmó la existencia de `src/main/resources/query.sql` manual.

### 1.1 Archivos involucrados (4 archivos)
| Ruta | Rol | Acción |
| :--- | :---: | :--- |
| `pom.xml` | Dependencia Flyway | MODIFICAR |
| `src/main/resources/application.yml` | Configuración `spring.flyway` | MODIFICAR |
| `src/main/resources/db/migration/V1__init_schema.sql` | Esquema inicial exacto según `*Data.kt` | CREAR |
| `src/main/resources/db/migration/V2__seed_data.sql` | Datos semilla desde `query.sql` | CREAR |

---

## 2. INSTRUCCIONES TÉCNICAS
* **T-01:** Inspeccionar `src/main/resources/query.sql` y las anotaciones `@Table`/`@Column` de los 5 archivos `*Data.kt`.
* **T-02:** Añadir `spring-boot-starter-flyway` (o `flyway-core` + `flyway-mysql` compatible con Spring Boot `4.1.0`) en `pom.xml`.
* **T-03:** Crear `V1__init_schema.sql` y `V2__seed_data.sql` con `CREATE TABLE IF NOT EXISTS` y datos semilla idempotentes.
* **T-04:** Configurar `spring.flyway.enabled: true` y `baseline-on-migrate: true` en `application.yml`.
* **T-05:** Validar con `.\mvnw.cmd clean test` (106/106 en verde).

---

## 3. ORDEN DE EJECUCIÓN
| Paso | Acción | Resultado |
| :---: | :--- | :--- |
| **P-01** | Leer `ESTADO.md`, `DECISIONES_PENDIENTES.md`, `PLAN_MAESTRO.md`, `RESULTADO-FASE-02.md` y `query.sql` | Confirmar turno activo |
| **P-02** | Ejecutar `T-01..T-05` | Migraciones listas y build en verde |
| **P-03** | Escribir `RESULTADO-FASE-03.md`, actualizar `ESTADO.md` y preparar `FASE-04` (verificando `DP-03`) | Relevo listo |
