# RESULTADO — FASE 01: Transacción Atómica de Venta (`POST /api/ventas/registrar`)

> **Ejecutada:** 2026-12-18 · **Rol:** 🐠 Pez Constructor (TDD) · **Estado final:** 🟢 COMPLETADA  
> **Especificación ejecutada:** `docs/sdd/fases/FASE-01-transaccion-atomica-venta.md`  
> **Archivos modificados:** 6 archivos (4 de producción + 2 de prueba TDD)

---

## 1. Objetivo de la Fase
Reemplazar la dependencia de 4 llamadas HTTP encadenadas por un único endpoint transaccional (`POST /api/ventas/registrar`) con validación *fail-fast* de existencia y stock, cálculo de serie correlativa y monto en servidor, y descuento de inventario atómico.

## 2. Qué se construyó / modificó (Evidencia del Ciclo TDD)
| Artefacto | Etapa TDD | Acción | Detalle |
| :--- | :---: | :---: | :--- |
| `src/test/.../venta/service/VentaServiceTest.kt` | `🔴 RED` | MODIFICADO | 3 nuevos tests: camino feliz con 2 ítems, stock insuficiente sin escritura y cliente inexistente. |
| `src/test/.../venta/adapter/rest/in/v1/VentasRestControllerTest.kt` | `🔴 RED` | MODIFICADO | Nuevo test para `POST /api/ventas/registrar` verificando `201 Created`. |
| `src/main/.../venta/port/in/VentaServiceAPI.kt` | `🟢 GREEN` | MODIFICADO | `ItemVentaCommand`, `RegistrarVentaCommand`, `RegistrarVentaResult` y firma `registrarVenta`. |
| `src/main/.../venta/service/VentaService.kt` | `🟢 GREEN` + `🔵 REFACTOR` | MODIFICADO | Implementación `@Transactional` inyectando únicamente puertos `port/out`, usando `GenerarSerie` y validación previa. |
| `src/main/.../venta/adapter/rest/in/dto/VentaDTOs.kt` | `🟢 GREEN` | MODIFICADO | `ItemVentaRequest`, `RegistrarVentaRequest` (validado con `@NotNull`, `@NotEmpty`, `@Positive`, `@Valid`) y `RegistrarVentaResponse`. |
| `src/main/.../venta/adapter/rest/in/v1/VentasRestController.kt` | `🟢 GREEN` + `🔵 REFACTOR` | MODIFICADO | Endpoint `POST /api/ventas/registrar` devolviendo `201 Created` con KDoc completo. |

### 2.1 Trazabilidad de Pruebas Unitarias (TDD)
| Archivo de Prueba | Escenario Spec Cubierto | Casos Antes | Casos Después | Transición TDD |
| :--- | :--- | :---: | :---: | :---: |
| `VentaServiceTest.kt` | Escenarios 1, 2 y 3 Given/When/Then | 6 | 9 | `🔴 RED` → `🟢 100% GREEN` |
| `VentasRestControllerTest.kt` | Contrato HTTP `201 Created` | 8 | 9 | `🔴 RED` → `🟢 100% GREEN` |

---

## 3. Decisiones Pendientes (`DP-XX`)
| ID | Estado | Efecto |
| :---: | :---: | :--- |
| **DP-01** | 🟢 RESUELTA | Reutilizado `GenerarSerie` y `DetalleVenta` dentro del módulo `venta/`. |
| **DP-02** | 🟢 RESUELTA | `IllegalArgumentException` (400) y `NoSuchElementException` (404) delegados a `GlobalExceptionHandler` (`ProblemDetail`). |
| **DP-03** | 🔴 ABIERTA | Sigue pendiente solo para Fase 04 (no bloquea Fase 02). |

---

## 4. Métricas Obtenidas
| Métrica | Antes | Después | Meta |
| :--- | :---: | :---: | :---: |
| Tests Totales (`.\mvnw.cmd clean test`) | 99 | **103** | 100% verde |
| Fallos / Errores / Skipped | 0 | **0** | 0 |

---

## 5. Veredictos del Pez Dorado Auditor
`N/A — Fase Constructiva TDD (sujeta a Fase 05)`.

---

## 6. Hallazgos Técnicos para el Siguiente Pez Dorado (`H-01..H-02`)
| ID | Hallazgo en el Código Real | Cómo se Inyectó en la Fase 02 |
| :---: | :--- | :--- |
| **H-01** | En `ProductoRestController.kt`, `actualizarStock` sigue expuesto como `GET /api/productos/actualizar/{id}/{cantidad}` y permite dejar `stock` negativo. | En `FASE-02`, crear `PATCH /api/productos/{id}/stock` validando `stock >= cantidadDescontar` y marcar el `GET` antiguo como `@Deprecated`. |
| **H-02** | `VentaService` ya usa `require(stockDisponible >= item.cantidad)` lanzando `IllegalArgumentException` traducida a `ProblemDetail 400`. | Reutilizar exactamente el mismo patrón y mensaje de error en `ProductoService` / `ProductoRestController`. |

---

## 7. Checklist de Calidad
- [x] Ciclo TDD ejecutado (`🔴 RED` -> `🟢 GREEN` -> `🔵 REFACTOR`).
- [x] `.\mvnw.cmd clean test` 100% en verde (103/103).
- [x] Solo se modificaron los 6 archivos autorizados.
- [x] Cero cambios al frontend Angular ni a endpoints existentes.

---

## 8. Relevo Autónomo al Cerrar
- [x] Creada `docs/sdd/fases/FASE-02-semantica-rest-stock.md`.
- [x] Creado `docs/sdd/prompts/PROMPT-FASE-02.md`.
- [x] `docs/sdd/plan/ESTADO.md` actualizado (`Fase 01`: `🟢 COMPLETADA`, `Fase 02`: `🟡 PENDIENTE`).
