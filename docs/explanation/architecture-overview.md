# Arquitectura Interna y Flujos (`sistemasventasweb`)

Esta página reúne los diagramas de topología/stack (`stack-diagram`) y los diagramas interactivos de capas, secuencia y flujo de proceso (`Archify`).

---

## 1. Arquitectura y Stack Tecnológico (`stack-diagram`)

Diagrama autocontenido con logos oficiales, contenedores lógicos y flechas ortogonales (sin subir datos a servicios externos):

*   **[Abrir diagrama de Stack y Topología (`stack-architecture.html`)](../diagrams/stack-architecture.html)**

---

## 2. Diagramas Interactivos (`Archify`)

| Diagrama | Tipo | Qué muestra | Archivo interactivo |
| :--- | :--- | :--- | :--- |
| **Capas Internas** | `architecture` | Separación hexagonal (`entrypoints`, `application`, `domain`, `adapters`, `shared`, `aspect`) + Angular SPA + MySQL + Observabilidad. | [architecture_layers.html](../diagrams/architecture_layers.html) |
| **Secuencia Principal** | `sequence` | Flujo completo de **Registrar Venta** desde el navegador hasta MySQL y métricas Golden Signals. | [sequence_main.html](../diagrams/sequence_main.html) |
| **Flujo de Proceso** | `workflow` | Árbol de decisiones al procesar una venta (login, validación de cliente, stock, guardado y errores `ProblemDetail`). | [workflow_main.html](../diagrams/workflow_main.html) |

---

## 3. Documentación complementaria existente

*   [Guía detallada de API REST (`API_GUIDE.md`)](../API_GUIDE.md)
*   [Convenciones de nombres DDD (`ddd_naming_conventions.md`)](../ddd_naming_conventions.md)
*   [Observabilidad y Golden Signals (`observabilidad-senales-oro.md`)](../observabilidad-senales-oro.md)
*   [Pruebas de aceptación (`pruebas-aceptacion.md`)](../pruebas-aceptacion.md)
