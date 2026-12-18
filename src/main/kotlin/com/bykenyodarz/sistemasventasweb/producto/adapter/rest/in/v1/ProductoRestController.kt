package com.bykenyodarz.sistemasventasweb.producto.adapter.rest.`in`.v1

import com.bykenyodarz.sistemasventasweb.producto.port.`in`.ProductoServiceAPI
import com.bykenyodarz.sistemasventasweb.producto.domain.Producto
import com.bykenyodarz.sistemasventasweb.producto.adapter.rest.`in`.dto.ActualizarStockRequest
import com.bykenyodarz.sistemasventasweb.producto.adapter.rest.`in`.dto.CreateProductoRequest
import com.bykenyodarz.sistemasventasweb.producto.adapter.rest.`in`.dto.ProductoResponse
import com.bykenyodarz.sistemasventasweb.shared.entrypoints.AbstractGenericRestController
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

/**
 * Controlador REST para gestionar productos e inventario en `/api/productos`.
 *
 * Hereda el CRUD base de [AbstractGenericRestController] y añade operaciones para consultar
 * productos con stock disponible y descontar unidades vendidas.
 */
@RestController
@CrossOrigin(origins = ["*"], maxAge = 3600)
@RequestMapping("/api/productos")
@Tag(name = "producto")
class ProductoRestController(
    private val productoServiceAPI: ProductoServiceAPI
) : AbstractGenericRestController<Producto, Int, CreateProductoRequest, ProductoResponse>(
    productoServiceAPI,
    { req ->
        Producto(
            idProducto = req.idProducto,
            nombres = req.nombres,
            precio = req.precio,
            stock = req.stock,
            estado = req.estado
        )
    },
    { entity ->
        ProductoResponse(
            idProducto = entity.idProducto,
            nombres = entity.nombres,
            precio = entity.precio,
            stock = entity.stock,
            estado = entity.estado
        )
    }
) {

    /**
     * Consulta un producto únicamente si existe y tiene stock mayor a cero.
     *
     * @param id Identificador del producto.
     * @return `200 OK` con el [ProductoResponse], o `404 Not Found` si no existe o no tiene stock.
     */
    @GetMapping("/with-stock/{id}")
    fun findProductoWithStock(@PathVariable id: Int): ResponseEntity<*> {
        return when (val producto = productoServiceAPI.findProductoWithStock(id)) {
            null -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Producto inexistente o sin stock")
            else -> ResponseEntity.ok().body(toResponse(producto))
        }
    }

    /**
     * Descuenta unidades del stock de un producto usando el verbo semántico `PATCH`.
     *
     * Valida que el producto exista (`NoSuchElementException` -> `ProblemDetail 404`) y que el
     * stock resultante nunca sea negativo (`IllegalArgumentException` -> `ProblemDetail 400`).
     *
     * @param id Identificador del producto a actualizar.
     * @param request Cantidad positiva de unidades a descontar.
     * @return `200 OK` con el [ProductoResponse] actualizado.
     */
    @PatchMapping("/{id}/stock")
    fun descontarStock(
        @PathVariable id: Int,
        @RequestBody @Valid request: ActualizarStockRequest
    ): ResponseEntity<ProductoResponse> {
        val producto = productoServiceAPI.getById(id)
            ?: throw NoSuchElementException("Producto no encontrado con ID $id")
        val stockDisponible = producto.stock ?: 0
        require(stockDisponible >= request.cantidadDescontar) {
            "Stock insuficiente para '${producto.nombres}' (disponible: $stockDisponible, solicitado: ${request.cantidadDescontar})"
        }
        producto.stock = stockDisponible - request.cantidadDescontar
        val updatedProducto = productoServiceAPI.save(producto)
        return ResponseEntity.ok().body(toResponse(updatedProducto))
    }

    /**
     * Descuenta la cantidad vendida del stock actual de un producto y guarda el cambio.
     *
     * @param id Identificador del producto a actualizar.
     * @param cantidad Número de unidades a restar del stock.
     * @return `200 OK` con el producto actualizado, o `404 Not Found` si no existe.
     */
    @Deprecated(
        message = "Usar PATCH /api/productos/{id}/stock en su lugar.",
        replaceWith = ReplaceWith("descontarStock(id, ActualizarStockRequest(cantidad))")
    )
    @GetMapping("/actualizar/{id}/{cantidad}")
    fun actualizarStock(@PathVariable id: Int, @PathVariable cantidad: Int): ResponseEntity<*> {
        return when (val producto = productoServiceAPI.getById(id)) {
            null -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Producto inexistente o sin stock")
            else -> {
                producto.stock = producto.stock?.minus(cantidad)
                val updatedProducto = productoServiceAPI.save(producto)
                ResponseEntity.ok().body(toResponse(updatedProducto))
            }
        }
    }
}
