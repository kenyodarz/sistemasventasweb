# ESPECIFICACIÓN DE FUNCIONALIDAD — Modernización Integral del Backend (`sistemasventasweb`)

> **Módulo:** `sistemasventasweb` (Spring Boot `4.1.0`, Kotlin `2.4.0`, JDK `25`, Maven, MySQL `8+`, Arquitectura Hexagonal Modular)  
> **Versión:** 1.0.0  
> **Fecha:** 2026-12-18  
> **Estado:** 🟢 IMPLEMENTADA (auditada en `RESULTADO-FASE-05.md`)  
> **Reglas de Arquitectura Aplicadas:** Arquitectura Hexagonal Modular (`cliente/`, `empleado/`, `producto/`, `venta/`, `shared/`, `config/`, `aspect/`)  
> **Plan Maestro Asociado (`EL CÓMO`):** `docs/sdd/plan/PLAN_MAESTRO.md`

---

## 1. Propósito Funcional y Alcance (`EL QUÉ`)

### 1.1 Contexto y Comportamiento Esperado
Con la migración a arquitectura hexagonal modular completada (`fb666b5`), observabilidad Golden Signals corregida y manejo global de errores `ProblemDetail` (`88564e9`), esta iniciativa completa la modernización funcional y de seguridad del backend para que sirva como referencia sólida de producción.

### 1.2 Objetivos Funcionales y Reglas de Negocio
1. **Venta Atómica Transaccional (`POST /api/ventas/registrar`):** Registrar la cabecera de la venta, generar el número de serie correlativo de 8 dígitos, guardar todos los ítems de detalle y descontar stock en una **única transacción**; si cualquier ítem no existe o no tiene stock suficiente, se revierte todo (`rollback`) sin alterar la base de datos.
2. **Semántica REST de Inventario (`PATCH /api/productos/{id}/stock`):** Permitir actualizar stock con validación estricta de que el stock resultante nunca sea negativo (`>= 0`).
3. **Migraciones Versionadas (Flyway):** Gestionar esquema y datos semilla de MySQL mediante scripts versionados reproducibles.
4. **Autenticación y Autorización Real (Spring Security + JWT):** Reemplazar el login abierto por `POST /api/auth/login` con contraseñas protegidas con BCrypt y filtro JWT *stateless*, manteniendo públicos `/api/auth/login`, `/swagger-ui/**`, `/v3/api-docs/**` y `/actuator/health`.

### 1.3 Límites y Fuera de Alcance (Out of Scope)
* Cambios en el frontend Angular (se abordarán en una iniciativa SDD posterior una vez cerrados los contratos del backend).
* Pasarelas de pago, facturación electrónica fiscal o multi-sucursal.
* Migración a WebFlux / programación reactiva (el proyecto permanece en Spring MVC + JPA).

---

## 2. Contratos de Comunicación e Integración

### 2.1 Endpoints Objetivo
```text
POST   /api/ventas/registrar           # Registro atómico de venta + detalles + descuento de stock
PATCH  /api/productos/{id}/stock       # Ajuste validado de inventario (no negativo)
POST   /api/auth/login                 # Autenticación con BCrypt -> emite JWT
```

### 2.2 Estructuras de Datos y Contratos (DTOs)
```kotlin
// Entrada: RegistrarVentaRequest
data class RegistrarVentaRequest(
    val idCliente: Int,
    val idEmpleado: Int,
    val items: List<ItemVentaRequest>
)

data class ItemVentaRequest(
    val idProducto: Int,
    val cantidad: Int
)

// Salida: RegistrarVentaResponse (reutiliza VentaResponse + detalles)
data class RegistrarVentaResponse(
    val venta: VentaResponse,
    val detalles: List<DetalleVentaResponse>
)

// Entrada: ActualizarStockRequest
data class ActualizarStockRequest(
    val cantidadDescontar: Int
)
```

---

## 3. Flujo de Comportamiento y Alineación con Arquitectura

### 3.1 Diagrama de Secuencia — Registro Atómico de Venta
```mermaid
sequenceDiagram
    autonumber
    actor Client as Angular SPA / Cliente HTTP
    participant Ctrl as VentasRestController
    participant Svc as VentaService (@Transactional)
    participant ProdRepo as ProductoRepository (Port)
    participant VentaRepo as VentaRepository (Port)
    participant DetRepo as DetalleVentaRepository (Port)

    Client->>Ctrl: POST /api/ventas/registrar
    Ctrl->>Svc: registrarVenta(command)
    Svc->>ProdRepo: validar existencia y stock >= cantidad por cada ítem
    alt Stock insuficiente o producto inexistente
        Svc-->>Ctrl: IllegalArgumentException / NoSuchElementException
        Ctrl-->>Client: ProblemDetail 400 / 404 (sin cambios en BD)
    else Todo válido
        Svc->>VentaRepo: findMAxNumeroSerie() + save(venta)
        Svc->>DetRepo: save(detalles)
        Svc->>ProdRepo: save(productos con stock descontado)
        Svc-->>Ctrl: RegistrarVentaResult
        Ctrl-->>Client: 201 Created (RegistrarVentaResponse)
    end
```

### 3.2 Reglas de Gobernanza del Proyecto
* **Pureza Modular:** Cada módulo (`cliente/`, `empleado/`, `producto/`, `venta/`) expone puertos en `port/in/` y `port/out/` y aísla JPA/HTTP en `adapter/`.
* **Manejo de Errores:** Toda excepción de negocio se traduce a `ProblemDetail` (RFC 9457) mediante `GlobalExceptionHandler`.
* **Observabilidad:** `GoldenSignalsAspect` mide automáticamente todo nuevo endpoint bajo `..adapter.rest.in..*`.
* **Seguridad:** Cero contraseñas en texto plano y cero secretos hardcodeados en `application.yml` para entornos no locales.

---

## 4. Criterios de Aceptación (Given / When / Then)

1. **Escenario 1 — Registro atómico exitoso (Camino Feliz):**
   * **Given:** Existe un cliente, un empleado y dos productos con stock suficiente (`>= cantidad`).
   * **When:** Se invoca `POST /api/ventas/registrar` con ambos ítems.
   * **Then:** Se retorna `201 Created` con el número de serie de 8 dígitos, monto total calculado en servidor, detalles persistidos y stock descontado en ambos productos.
2. **Escenario 2 — Stock insuficiente (Rollback total):**
   * **Given:** El primer ítem tiene stock suficiente pero el segundo no.
   * **When:** Se invoca `POST /api/ventas/registrar`.
   * **Then:** Se lanza `IllegalArgumentException` (respondida como `ProblemDetail 400`) y **ninguna** venta, detalle ni descuento de stock se guarda.
3. **Escenario 3 — Producto o cliente inexistente:**
   * **Given:** El `idCliente`, `idEmpleado` o algún `idProducto` no existe.
   * **When:** Se invoca `POST /api/ventas/registrar`.
   * **Then:** Se lanza `NoSuchElementException` (respondida como `ProblemDetail 404`).
4. **Escenario 4 — Validación de `PATCH /api/productos/{id}/stock`:**
   * **Given:** Un producto con stock `5`.
   * **When:** Se intenta descontar `6`.
   * **Then:** Se rechaza con `ProblemDetail 400` sin dejar stock negativo.
5. **Escenario 5 — Autenticación JWT:**
   * **Given:** Un empleado registrado con contraseña hasheada en BCrypt.
   * **When:** Envía credenciales válidas a `POST /api/auth/login`.
   * **Then:** Recibe un JWT válido que autoriza llamadas a `/api/**`.
