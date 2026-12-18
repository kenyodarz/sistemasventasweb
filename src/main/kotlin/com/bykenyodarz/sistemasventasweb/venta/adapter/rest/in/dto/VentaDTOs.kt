package com.bykenyodarz.sistemasventasweb.venta.adapter.rest.`in`.dto

import com.bykenyodarz.sistemasventasweb.cliente.adapter.rest.`in`.dto.ClienteResponse
import com.bykenyodarz.sistemasventasweb.cliente.adapter.rest.`in`.dto.CreateClienteRequest
import com.bykenyodarz.sistemasventasweb.empleado.adapter.rest.`in`.dto.CreateEmpleadoRequest
import com.bykenyodarz.sistemasventasweb.empleado.adapter.rest.`in`.dto.EmpleadoResponse
import jakarta.validation.Valid
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.time.LocalDate

data class CreateVentaRequest(
    var idVenta: Int? = null,
    var cliente: CreateClienteRequest? = null,
    var empleado: CreateEmpleadoRequest? = null,
    var numeroSerie: String? = null,
    var fechaVentas: LocalDate? = null,
    var monto: Double? = null,
    var estado: String? = null
)

data class VentaResponse(
    val idVenta: Int?,
    val cliente: ClienteResponse?,
    val empleado: EmpleadoResponse?,
    val numeroSerie: String?,
    val fechaVentas: LocalDate?,
    val monto: Double?,
    val estado: String?
)

/**
 * Ítem individual dentro de la solicitud de registro atómico de venta.
 */
data class ItemVentaRequest(
    @field:NotNull
    @field:Positive
    val idProducto: Int,

    @field:NotNull
    @field:Positive
    val cantidad: Int
)

/**
 * Solicitud HTTP para registrar una venta completa en una única transacción (`POST /api/ventas/registrar`).
 */
data class RegistrarVentaRequest(
    @field:NotNull
    @field:Positive
    val idCliente: Int,

    @field:NotNull
    @field:Positive
    val idEmpleado: Int,

    @field:NotEmpty
    @field:Valid
    val items: List<ItemVentaRequest>
)

/**
 * Respuesta HTTP con la cabecera de venta y los detalles creados atómicamente.
 */
data class RegistrarVentaResponse(
    val venta: VentaResponse,
    val detalles: List<DetalleVentaResponse>
)
