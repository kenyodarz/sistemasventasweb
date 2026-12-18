package com.bykenyodarz.sistemasventasweb.producto.port.out

import com.bykenyodarz.sistemasventasweb.producto.domain.Producto
import com.bykenyodarz.sistemasventasweb.shared.domain.GenericServiceAPI

interface ProductoRepository : GenericServiceAPI<Producto, Int> {
    fun findProductoWithStock(id: Int): Producto?
}
