# RESULTADO — FASE 03: Migraciones Versionadas de Base de Datos con Flyway

> **Ejecutada:** 2026-12-18 · **Rol:** 🐠 Pez Constructor · **Estado final:** 🟢 COMPLETADA  
> **Especificación ejecutada:** `docs/sdd/fases/FASE-03-migraciones-flyway.md`  
> **Archivos modificados/creados:** 4 archivos

---

## 1. Objetivo de la Fase
Incorporar migraciones de base de datos versionadas e idempotentes con Flyway (`12.4.0`, gestionado por Spring Boot `4.1.0`), alineando el esquema con las entidades JPA reales (`*Data.kt`) y migrando los datos semilla desde `query.sql`.

## 2. Qué se construyó / modificó
| Artefacto | Acción | Detalle |
| :--- | :---: | :--- |
| `pom.xml` | MODIFICADO | Añadidas dependencias `org.flywaydb:flyway-core` y `org.flywaydb:flyway-mysql` (`12.4.0`). |
| `src/main/resources/application.yml` | MODIFICADO | Configurado `spring.flyway` con `enabled: ${FLYWAY_ENABLED:true}`, `baseline-on-migrate: true` y `locations: classpath:db/migration`. |
| `src/main/resources/db/migration/V1__init_schema.sql` | CREADO | Esquema inicial `CREATE TABLE IF NOT EXISTS` en `utf8mb4_unicode_ci`, corrigiendo `cliente.Dni` a `VARCHAR(10) NOT NULL` con `UNIQUE KEY uk_cliente_dni`. |
| `src/main/resources/db/migration/V2__seed_data.sql` | CREADO | Datos semilla idempotentes (`INSERT IGNORE INTO`) para `cliente`, `empleado` y `producto`. |

---

## 3. Métricas Obtenidas
| Métrica | Antes | Después | Meta |
| :--- | :---: | :---: | :---: |
| Tests Totales (`.\mvnw.cmd clean test`) | 106 | **106** | 100% verde |
| Fallos / Errores / Skipped | 0 | **0** | 0 |

---

## 4. Decisiones Pendientes (`DP-XX`)
| ID | Estado | Efecto |
| :---: | :---: | :--- |
| **DP-03** | 🔴 ABIERTA | **Bloquea inicio de la Fase 04** (Spring Security + JWT). Requiere decisión explícita del usuario. |

---

## 5. Relevo Autónomo al Cerrar
- [x] `docs/sdd/plan/ESTADO.md` actualizado (`Fase 03`: `🟢 COMPLETADA`, `Fase 04`: `🔴 BLOQUEADA` por `DP-03`).
- [ ] `FASE-04` se creará una vez que el usuario resuelva `DP-03`.
