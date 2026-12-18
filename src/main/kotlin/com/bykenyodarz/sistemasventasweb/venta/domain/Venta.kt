package com.bykenyodarz.sistemasventasweb.venta.domain

import java.time.LocalDate
import com.bykenyodarz.sistemasventasweb.cliente.domain.Cliente
import com.bykenyodarz.sistemasventasweb.empleado.domain.Empleado

data class Venta(
    var idVenta: Int? = null,
    var cliente: Cliente? = null,
    var empleado: Empleado? = null,
    var numeroSerie: String? = null,
    var fechaVentas: LocalDate? = null,
    var monto: Double? = null,
    var estado: String? = null
)
