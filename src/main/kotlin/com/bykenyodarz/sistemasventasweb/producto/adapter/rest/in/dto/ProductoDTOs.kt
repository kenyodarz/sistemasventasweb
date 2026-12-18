package com.bykenyodarz.sistemasventasweb.producto.adapter.rest.`in`.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive

data class CreateProductoRequest(
    var idProducto: Int? = null,

    @field:NotBlank
    var nombres: String? = null,

    @field:NotNull
    var precio: Double? = null,

    @field:NotNull
    var stock: Int? = null,

    @field:NotBlank
    var estado: String? = null
)

data class ProductoResponse(
    val idProducto: Int?,
    val nombres: String?,
    val precio: Double?,
    val stock: Int?,
    val estado: String?
)

/**
 * Solicitud HTTP para descontar stock de un producto (`PATCH /api/productos/{id}/stock`).
 *
 * @property cantidadDescontar Unidades positivas a descontar del inventario actual.
 */
data class ActualizarStockRequest(
    @field:NotNull
    @field:Positive
    val cantidadDescontar: Int
)
