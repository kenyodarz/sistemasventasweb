package com.bykenyodarz.sistemasventasweb.producto.service

import com.bykenyodarz.sistemasventasweb.producto.domain.Producto
import com.bykenyodarz.sistemasventasweb.producto.port.`in`.ProductoServiceAPI
import com.bykenyodarz.sistemasventasweb.producto.port.out.ProductoRepository
import com.bykenyodarz.sistemasventasweb.shared.application.AbstractCrudServiceOperations
import org.springframework.stereotype.Service
import jakarta.transaction.Transactional

/**
 * Implementación de los casos de uso para [Producto].
 *
 * Hereda el CRUD genérico de [AbstractCrudServiceOperations] y agrega la consulta
 * filtrada por disponibilidad de inventario a través de [ProductoRepository].
 */
@Service
class ProductoService(
    private val productoRepository: ProductoRepository
) : AbstractCrudServiceOperations<Producto, Int>(productoRepository), ProductoServiceAPI {

    /**
     * Obtiene un producto solo si existe y cuenta con stock mayor que cero.
     *
     * @param id Identificador del producto.
     * @return El [Producto] disponible o `null` si no existe o está agotado.
     */
    @Transactional
    override fun findProductoWithStock(id: Int): Producto? {
        return productoRepository.findProductoWithStock(id)
    }
}
