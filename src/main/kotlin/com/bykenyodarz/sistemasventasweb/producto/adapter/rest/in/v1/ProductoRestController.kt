package com.bykenyodarz.sistemasventasweb.producto.adapter.rest.`in`.v1

import com.bykenyodarz.sistemasventasweb.producto.port.`in`.ProductoServiceAPI
import com.bykenyodarz.sistemasventasweb.producto.domain.Producto
import com.bykenyodarz.sistemasventasweb.producto.adapter.rest.`in`.dto.CreateProductoRequest
import com.bykenyodarz.sistemasventasweb.producto.adapter.rest.`in`.dto.ProductoResponse
import com.bykenyodarz.sistemasventasweb.shared.entrypoints.AbstractGenericRestController
import io.swagger.v3.oas.annotations.tags.Tag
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
     * Descuenta la cantidad vendida del stock actual de un producto y guarda el cambio.
     *
     * @param id Identificador del producto a actualizar.
     * @param cantidad Número de unidades a restar del stock.
     * @return `200 OK` con el producto actualizado, o `404 Not Found` si no existe.
     */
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
