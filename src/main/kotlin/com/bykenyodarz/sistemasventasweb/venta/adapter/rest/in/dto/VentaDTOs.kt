package com.bykenyodarz.sistemasventasweb.venta.adapter.rest.`in`.dto

import java.time.LocalDate
import com.bykenyodarz.sistemasventasweb.cliente.adapter.rest.`in`.dto.CreateClienteRequest
import com.bykenyodarz.sistemasventasweb.cliente.adapter.rest.`in`.dto.ClienteResponse
import com.bykenyodarz.sistemasventasweb.empleado.adapter.rest.`in`.dto.CreateEmpleadoRequest
import com.bykenyodarz.sistemasventasweb.empleado.adapter.rest.`in`.dto.EmpleadoResponse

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
