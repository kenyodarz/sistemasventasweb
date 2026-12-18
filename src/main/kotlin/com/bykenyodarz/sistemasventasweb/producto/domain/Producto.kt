package com.bykenyodarz.sistemasventasweb.producto.domain

data class Producto(
    var idProducto: Int? = null,
    var nombres: String? = null,
    var precio: Double? = null,
    var stock: Int? = null,
    var estado: String? = null
)
