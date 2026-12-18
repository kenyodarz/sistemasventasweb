package com.bykenyodarz.sistemasventasweb.venta.adapter.db

import com.bykenyodarz.sistemasventasweb.venta.domain.DetalleVenta
import com.bykenyodarz.sistemasventasweb.venta.port.out.DetalleVentaRepository
import com.bykenyodarz.sistemasventasweb.shared.infrastructure.AbstractAdapterOperations
import org.springframework.stereotype.Repository

@Repository
class DetalleVentaDataRepository(
    repository: SpringDataDetalleVentaRepository
) : AbstractAdapterOperations<DetalleVenta, DetalleVentaData, Int, SpringDataDetalleVentaRepository>(
    repository,
    { data -> data.toDomain() },
    { domain -> domain.toData() }
), DetalleVentaRepository
