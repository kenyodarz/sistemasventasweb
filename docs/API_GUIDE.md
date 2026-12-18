# Guía de API REST — `sistemasventasweb`

Esta guía explica **todos los endpoints** del backend de forma simple y práctica, pensada para que cualquier estudiante de primer año pueda entender qué pedir, qué enviar y qué esperar de vuelta.

---

## Conceptos básicos (en 1 minuto)

*   **URL base local**: `http://localhost:8080`
*   **API REST**: Forma ordenada de pedir y enviar datos entre el navegador (frontend) y el servidor (backend) usando direcciones URL y verbos HTTP:
    *   `GET`: **Consultar / leer** información.
    *   `POST`: **Crear o guardar** un registro (también actualiza si envías un `id` existente).
    *   `DELETE`: **Eliminar** un registro.
*   **JSON**: Formato de texto parecido a un diccionario (`{ "clave": "valor" }`) en el que viajan los datos.
*   **Swagger UI (interactivo)**: Puedes probar estos endpoints desde el navegador en [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html).
*   **Códigos de estado HTTP más usados aquí**:
    *   `200 OK`: Todo salió bien.
    *   `201 Created`: Se guardó/creó un recurso nuevo.
    *   `400 Bad Request`: Algún dato enviado es inválido o falta un campo obligatorio.
    *   `404 Not Found`: No existe el registro buscado.
    *   `500 Internal Server Error`: Error inesperado en el servidor.

---

## Formato de errores

### 1. Errores globales (`ProblemDetail` — RFC 9457)
Cuando ocurre una excepción no controlada por un endpoint, `GlobalExceptionHandler` responde con un formato estándar de error:

```json
{
  "type": "about:blank",
  "title": "Error de validación",
  "status": 400,
  "detail": "La solicitud contiene errores de validación",
  "timestamp": "2026-12-18T21:40:00Z",
  "errors": {
    "dni": "El campo dni no debe estar vacío"
  }
}
```

### 2. Errores de validación en `POST /save`
Los controladores que heredan de `AbstractGenericRestController` validan el DTO con `BindingResult` y devuelven un `400 Bad Request` con un mapa campo → mensaje:

```json
{
  "dni": "El campo dni no debe estar vacío",
  "nombres": "El campo nombres no debe estar vacío"
}
```

---

## Endpoints comunes (CRUD genérico)

Los 5 recursos (`/api/clientes`, `/api/empleados`, `/api/productos`, `/api/ventas`, `/api/detalle`) heredan estos endpoints de `AbstractGenericRestController`:

| Método | Ruta | Qué hace | Éxito | Errores |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `{base}/all` | Devuelve la lista completa de registros. | `200 OK` (array JSON) | `500` |
| `GET` | `{base}/{id}` | Busca un registro por su ID numérico (`Int`). | `200 OK` (objeto JSON) | `404` (`"Recurso no encontrado"`) |
| `POST` | `{base}/save` | Crea un registro nuevo (o actualiza si incluyes su ID). | `201 Created` (objeto guardado) | `400` (validación) / `500` |
| `DELETE` | `{base}/{id}` | **Recomendado.** Elimina un registro por ID y devuelve el objeto eliminado. | `200 OK` (objeto eliminado) | `404` |
| `GET` | `{base}/delete/{id}` | **@Deprecated.** Alias temporal por compatibilidad antigua. Usa `DELETE /{id}`. | `200 OK` | `404` |

---

## 1. Clientes — `/api/clientes`

Además del CRUD genérico, permite buscar clientes por DNI.

### Campos de `CreateClienteRequest` (`POST /api/clientes/save`)
| Campo | Tipo | Obligatorio | Reglas |
| :--- | :--- | :--- | :--- |
| `idCliente` | `Int?` | No | Enviar solo para actualizar |
| `dni` | `String` | Sí | No vacío, entre 1 y 10 caracteres |
| `nombres` | `String` | Sí | No vacío |
| `direccion` | `String?` | No | — |
| `estado` | `String?` | No | Si se envía, longitud exacta de 1 carácter (ej. `"1"`) |

#### `POST /api/clientes/save`
```bash
curl -X POST http://localhost:8080/api/clientes/save \
  -H "Content-Type: application/json" \
  -d '{
    "dni": "11111111",
    "nombres": "Ana Pérez",
    "direccion": "Av. Central 123",
    "estado": "1"
  }'
```
Respuesta `201 Created`:
```json
{
  "idCliente": 1,
  "dni": "11111111",
  "nombres": "Ana Pérez",
  "direccion": "Av. Central 123",
  "estado": "1"
}
```

#### `GET /api/clientes/dni/{dni}`
Busca un cliente por su documento.
*   **Parámetro de ruta**: `dni` (`String`).
*   **Éxito (`200 OK`)**: `ClienteResponse`.
*   **Error (`404 Not Found`)**: `"Cliente no Encontrado"`.

```bash
curl http://localhost:8080/api/clientes/dni/11111111
```

#### `DELETE /api/clientes/{id}`
Elimina un cliente por ID.
```bash
curl -X DELETE http://localhost:8080/api/clientes/1
```

---

## 2. Empleados — `/api/empleados`

Además del CRUD genérico, permite validar credenciales básicas (usuario + DNI) usadas en el login.

### Campos de `CreateEmpleadoRequest` (`POST /api/empleados/save`)
| Campo | Tipo | Obligatorio | Reglas |
| :--- | :--- | :--- | :--- |
| `idEmpleado` | `Int?` | No | Enviar solo para actualizar |
| `dni` | `String` | Sí | No vacío |
| `nombres` | `String` | Sí | No vacío |
| `telefono` | `String?` | No | — |
| `estado` | `String?` | No | — |
| `user` | `String?` | No | Nombre de usuario para login |

#### `GET /api/empleados/validar/{user}/{dni}`
Valida si existe un empleado con ese usuario y DNI.
*   **Parámetros de ruta**: `user` (`String`), `dni` (`String`).
*   **Éxito (`200 OK`)**: `EmpleadoResponse`.
*   **Error (`404 Not Found`)**: `"Usuario no Encontrado"`.

```bash
curl http://localhost:8080/api/empleados/validar/emp01/44444444
```
Respuesta `200 OK`:
```json
{
  "idEmpleado": 1,
  "dni": "44444444",
  "nombres": "Carlos Gómez",
  "telefono": "999888777",
  "estado": "1",
  "user": "emp01"
}
```

---

## 3. Productos — `/api/productos`

Además del CRUD genérico, ofrece consulta con stock disponible y actualización de inventario.

### Campos de `CreateProductoRequest` (`POST /api/productos/save`)
| Campo | Tipo | Obligatorio | Reglas |
| :--- | :--- | :--- | :--- |
| `idProducto` | `Int?` | No | Enviar solo para actualizar |
| `nombres` | `String` | Sí | No vacío |
| `precio` | `Double` | Sí | No nulo |
| `stock` | `Int` | Sí | No nulo |
| `estado` | `String` | Sí | No vacío |

#### `GET /api/productos/with-stock/{id}`
Devuelve el producto **solo si existe y tiene stock > 0**.
*   **Parámetro de ruta**: `id` (`Int`).
*   **Éxito (`200 OK`)**: `ProductoResponse`.
*   **Error (`404 Not Found`)**: `"Producto inexistente o sin stock"`.

```bash
curl http://localhost:8080/api/productos/with-stock/1
```

#### `GET /api/productos/actualizar/{id}/{cantidad}`
Resta `cantidad` al stock actual del producto y guarda el nuevo valor en la base de datos.
*   **Parámetros de ruta**: `id` (`Int`), `cantidad` (`Int`).
*   **Éxito (`200 OK`)**: `ProductoResponse` con el stock actualizado.
*   **Error (`404 Not Found`)**: `"Producto inexistente o sin stock"`.

```bash
curl http://localhost:8080/api/productos/actualizar/1/2
```
Respuesta `200 OK`:
```json
{
  "idProducto": 1,
  "nombres": "Mouse Óptico",
  "precio": 25.5,
  "stock": 8,
  "estado": "1"
}
```

---

## 4. Ventas — `/api/ventas`

Además del CRUD genérico, genera el siguiente número de serie correlativo.

### Campos de `CreateVentaRequest` (`POST /api/ventas/save`)
| Campo | Tipo | Descripción |
| :--- | :--- | :--- |
| `idVenta` | `Int?` | Opcional (enviar solo para actualizar) |
| `cliente` | `CreateClienteRequest?` | Objeto cliente asociado |
| `empleado` | `CreateEmpleadoRequest?` | Objeto empleado que registró la venta |
| `numeroSerie` | `String?` | Serie de 8 dígitos (ej. `"00000001"`) |
| `fechaVentas` | `LocalDate?` | Fecha en formato ISO `YYYY-MM-DD` |
| `monto` | `Double?` | Total de la venta |
| `estado` | `String?` | Estado (ej. `"1"`) |

#### `GET /api/ventas/serie`
Calcula el próximo número de serie incrementando el máximo registrado y rellenando con ceros a la izquierda hasta 8 dígitos (`GenerarSerie`).

```bash
curl http://localhost:8080/api/ventas/serie
```
Respuesta `200 OK`:
```json
{
  "dato": 1,
  "numero": "00000001"
}
```

---

## 5. Detalle de Venta — `/api/detalle`

Usa únicamente los endpoints CRUD genéricos (`/all`, `/{id}`, `/save`, `DELETE /{id}` y el deprecado `GET /delete/{id}`).

### Campos de `CreateDetalleVentaRequest` (`POST /api/detalle/save`)
| Campo | Tipo | Descripción |
| :--- | :--- | :--- |
| `idDetalleVenta` | `Int?` | Opcional |
| `venta` | `CreateVentaRequest?` | Cabecera de la venta |
| `producto` | `CreateProductoRequest?` | Producto vendido |
| `cantidad` | `Int?` | Unidades vendidas |
| `precioVenta` | `Double?` | Precio unitario aplicado |

```bash
curl -X POST http://localhost:8080/api/detalle/save \
  -H "Content-Type: application/json" \
  -d '{
    "venta": { "idVenta": 1 },
    "producto": { "idProducto": 1, "nombres": "Mouse Óptico", "precio": 25.5, "stock": 10, "estado": "1" },
    "cantidad": 2,
    "precioVenta": 25.5
  }'
```

---

## Endpoints de Observabilidad (Actuator)

| Método | Ruta | Para qué sirve |
| :--- | :--- | :--- |
| `GET` | `/actuator/health` | Verifica si el servidor y la base de datos están activos. |
| `GET` | `/actuator/info` | Información básica de la aplicación. |
| `GET` | `/actuator/prometheus` | Métricas en formato Prometheus (incluye Golden Signals: `http_requests_total`, `http_requests_errors_total`, `http_requests_latency_seconds`, `http_requests_active`). |
