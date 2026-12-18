# Modelos de Datos y DTOs

Resumen de las entidades del dominio y sus DTOs de entrada/salida en el backend.

## Entidades de Dominio (`domain/model/`)

| Entidad | Campos principales | Notas |
| :--- | :--- | :--- |
| `Cliente` | `idCliente`, `dni`, `nombres`, `direccion`, `estado` | Identificado por `dni` en búsquedas de venta. |
| `Empleado` | `idEmpleado`, `dni`, `nombres`, `telefono`, `estado`, `user` | Usado para validar acceso (`user` + `dni`). |
| `Producto` | `idProducto`, `nombres`, `precio`, `stock`, `estado` | `stock` se valida > 0 antes de vender. |
| `Venta` | `idVenta`, `cliente`, `empleado`, `numeroSerie`, `fechaVentas`, `monto`, `estado` | `numeroSerie` usa formato de 8 dígitos (`GenerarSerie`). |
| `DetalleVenta` | `idDetalleVenta`, `venta`, `producto`, `cantidad`, `precioVenta` | Relaciona una venta con cada producto vendido. |

## Validaciones de DTOs (`infrastructure/entrypoints/dto/`)

| DTO | Validaciones (`jakarta.validation`) |
| :--- | :--- |
| `CreateClienteRequest` | `dni`: `@NotBlank`, `@Size(min=1, max=10)`; `nombres`: `@NotBlank`; `estado`: `@Size(min=1, max=1)` |
| `CreateEmpleadoRequest` | `dni`: `@NotBlank`; `nombres`: `@NotBlank` |
| `CreateProductoRequest` | `nombres`: `@NotBlank`; `precio`: `@NotNull`; `stock`: `@NotNull`; `estado`: `@NotBlank` |
| `CreateVentaRequest` | Sin restricciones anotadas (acepta objetos anidados de cliente/empleado). |
| `CreateDetalleVentaRequest` | Sin restricciones anotadas (acepta objetos anidados de venta/producto). |

## Esquema de error estándar (`ProblemDetail` — RFC 9457)
| Campo | Tipo | Descripción |
| :--- | :--- | :--- |
| `type` | `URI` | Identificador del tipo de error (`about:blank` por defecto). |
| `title` | `String` | Título breve del error (ej. `"Error de validación"`). |
| `status` | `Int` | Código de estado HTTP (`400`, `404`, `500`). |
| `detail` | `String` | Explicación legible de lo ocurrido. |
| `timestamp` | `Instant` | Momento exacto del error. |
| `errors` | `Map<String, String>` | *(Solo en validación)* Detalle por campo inválido. |
