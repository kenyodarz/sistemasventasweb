# RESULTADO — FASE 02: Semántica REST de Inventario (`PATCH /api/productos/{id}/stock`)

> **Ejecutada:** 2026-12-18 · **Rol:** 🐠 Pez Constructor (TDD) · **Estado final:** 🟢 COMPLETADA  
> **Especificación ejecutada:** `docs/sdd/fases/FASE-02-semantica-rest-stock.md`  
> **Archivos modificados:** 3 archivos (2 de producción + 1 de prueba TDD)

---

## 1. Objetivo de la Fase
Incorporar `PATCH /api/productos/{id}/stock` con validación estricta de stock no negativo (`>= 0`) y deprecar `GET /api/productos/actualizar/{id}/{cantidad}` sin romper compatibilidad hacia atrás.

## 2. Qué se construyó / modificó (Evidencia TDD)
| Artefacto | Etapa TDD | Acción | Detalle |
| :--- | :---: | :---: | :--- |
| `src/test/.../producto/adapter/rest/in/v1/ProductoRestControllerTest.kt` | `🔴 RED` | MODIFICADO | 3 nuevos tests: descuento exitoso (`200 OK`), stock insuficiente (`IllegalArgumentException`) y producto inexistente (`NoSuchElementException`). |
| `src/main/.../producto/adapter/rest/in/dto/ProductoDTOs.kt` | `🟢 GREEN` | MODIFICADO | DTO `ActualizarStockRequest(@NotNull @Positive val cantidadDescontar: Int)`. |
| `src/main/.../producto/adapter/rest/in/v1/ProductoRestController.kt` | `🟢 GREEN` + `🔵 REFACTOR` | MODIFICADO | `@PatchMapping("/{id}/stock")` validado + `@Deprecated` en `GET /actualizar/{id}/{cantidad}`. |

### 2.1 Trazabilidad de Pruebas Unitarias
| Archivo de Prueba | Escenario Cubierto | Casos Antes | Casos Después | Transición TDD |
| :--- | :--- | :---: | :---: | :---: |
| `ProductoRestControllerTest.kt` | Escenario 4 (`stock >= cantidad`) | 12 | **15** | `🔴 RED` → `🟢 100% GREEN` |

---

## 3. Métricas Obtenidas
| Métrica | Antes | Después | Meta |
| :--- | :---: | :---: | :---: |
| Tests Totales (`.\mvnw.cmd clean test`) | 103 | **106** | 100% verde |
| Fallos / Errores / Skipped | 0 | **0** | 0 |

---

## 4. Hallazgos Técnicos para el Siguiente Pez Dorado (`H-01`)
| ID | Hallazgo | Acción para Fase 03 |
| :---: | :--- | :--- |
| **H-01** | Existe `src/main/resources/query.sql` con el SQL manual inicial del proyecto. | Usarlo junto con los `*Data.kt` para redactar `V1__init_schema.sql` y `V2__seed_data.sql` con Flyway. |

---

## 5. Relevo Autónomo al Cerrar
- [x] Creada `docs/sdd/fases/FASE-03-migraciones-flyway.md`.
- [x] Creado `docs/sdd/prompts/PROMPT-FASE-03.md`.
- [x] `docs/sdd/plan/ESTADO.md` actualizado (`Fase 02`: `🟢 COMPLETADA`, `Fase 03`: `🟡 PENDIENTE`).
