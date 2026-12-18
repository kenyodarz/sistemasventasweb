package com.bykenyodarz.sistemasventasweb.producto.port.`in`

import com.bykenyodarz.sistemasventasweb.producto.domain.Producto
import com.bykenyodarz.sistemasventasweb.shared.domain.GenericServiceAPI

interface ProductoServiceAPI : GenericServiceAPI<Producto, Int> {
    fun findProductoWithStock(id: Int): Producto?
}
