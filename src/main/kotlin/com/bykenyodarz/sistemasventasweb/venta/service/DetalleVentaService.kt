package com.bykenyodarz.sistemasventasweb.venta.service

import com.bykenyodarz.sistemasventasweb.venta.domain.DetalleVenta
import com.bykenyodarz.sistemasventasweb.venta.port.`in`.DetalleVentaServiceAPI
import com.bykenyodarz.sistemasventasweb.venta.port.out.DetalleVentaRepository
import com.bykenyodarz.sistemasventasweb.shared.application.AbstractCrudServiceOperations
import org.springframework.stereotype.Service

/**
 * Implementación de los casos de uso para [DetalleVenta].
 *
 * Delega todas las operaciones CRUD estándar en [AbstractCrudServiceOperations]
 * usando el puerto [DetalleVentaRepository].
 */
@Service
class DetalleVentaService(
    private val detalleVentaRepository: DetalleVentaRepository
) : AbstractCrudServiceOperations<DetalleVenta, Int>(detalleVentaRepository), DetalleVentaServiceAPI
