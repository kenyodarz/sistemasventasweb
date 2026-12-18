package com.bykenyodarz.sistemasventasweb.venta.domain
import com.bykenyodarz.sistemasventasweb.producto.domain.Producto

data class DetalleVenta(
    var idDetalleVenta: Int? = null,
    var venta: Venta? = null,
    var producto: Producto? = null,
    var cantidad: Int? = null,
    var precioVenta: Double? = null
)
