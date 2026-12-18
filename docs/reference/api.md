# Referencia de API REST

Resumen rápido de todos los recursos expuestos por el backend (`http://localhost:8080`). Para ejemplos completos de JSON, `ProblemDetail` y comandos `curl`, consulta [Guía detallada de API REST](../API_GUIDE.md).

## CRUD común (`AbstractGenericRestController`)

| Método | Ruta | Descripción |
| :--- | :--- | :--- |
| `GET` | `{base}/all` | Lista todos los registros. |
| `GET` | `{base}/{id}` | Obtiene un registro por ID (`404` si no existe). |
| `POST` | `{base}/save` | Crea o actualiza un registro (`201 Created` o `400 Bad Request`). |
| `DELETE` | `{base}/{id}` | **Recomendado.** Elimina un registro por ID. |
| `GET` | `{base}/delete/{id}` | **@Deprecated.** Alias temporal por compatibilidad. |

## Endpoints específicos por recurso

| Recurso | Método y Ruta | Propósito |
| :--- | :--- | :--- |
| Clientes | `GET /api/clientes/dni/{dni}` | Busca un cliente por documento de identidad. |
| Empleados | `GET /api/empleados/validar/{user}/{dni}` | Valida credenciales básicas de inicio de sesión. |
| Productos | `GET /api/productos/with-stock/{id}` | Devuelve el producto solo si existe y tiene stock > 0. |
| Productos | `GET /api/productos/actualizar/{id}/{cantidad}` | Descuenta `cantidad` unidades del stock. |
| Ventas | `GET /api/ventas/serie` | Calcula el próximo número de serie de 8 dígitos. |
| Detalle | *(solo CRUD común en `/api/detalle`)* | Gestiona los ítems de cada venta. |

## Observabilidad y Swagger

| Método | Ruta | Propósito |
| :--- | :--- | :--- |
| `GET` | `/swagger-ui/index.html` | Consola interactiva OpenAPI / Swagger UI. |
| `GET` | `/actuator/health` | Estado de salud de la aplicación y MySQL. |
| `GET` | `/actuator/info` | Información de la aplicación. |
| `GET` | `/actuator/prometheus` | Métricas en formato Prometheus (Golden Signals). |
