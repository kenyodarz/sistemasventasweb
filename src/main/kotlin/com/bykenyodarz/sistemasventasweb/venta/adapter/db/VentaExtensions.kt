package com.bykenyodarz.sistemasventasweb.venta.adapter.db

import com.bykenyodarz.sistemasventasweb.venta.domain.Venta
import com.bykenyodarz.sistemasventasweb.cliente.adapter.db.toDomain
import com.bykenyodarz.sistemasventasweb.cliente.adapter.db.toData
import com.bykenyodarz.sistemasventasweb.empleado.adapter.db.toDomain
import com.bykenyodarz.sistemasventasweb.empleado.adapter.db.toData

fun VentaData.toDomain(): Venta {
    return Venta(
        idVenta = this.idVenta,
        cliente = this.cliente?.toDomain(),
        empleado = this.empleado?.toDomain(),
        numeroSerie = this.numeroSerie,
        fechaVentas = this.fechaVentas,
        monto = this.monto,
        estado = this.estado
    )
}

fun Venta.toData(): VentaData {
    val data = VentaData()
    data.idVenta = this.idVenta
    data.cliente = this.cliente?.toData()
    data.empleado = this.empleado?.toData()
    data.numeroSerie = this.numeroSerie
    data.fechaVentas = this.fechaVentas
    data.monto = this.monto
    data.estado = this.estado
    return data
}
