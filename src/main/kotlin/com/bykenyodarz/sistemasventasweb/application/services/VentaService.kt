package com.bykenyodarz.sistemasventasweb.application.services

import com.bykenyodarz.sistemasventasweb.domain.model.Venta
import com.bykenyodarz.sistemasventasweb.domain.ports.VentaRepository
import com.bykenyodarz.sistemasventasweb.shared.application.AbstractCrudServiceOperations
import org.springframework.stereotype.Service
import jakarta.transaction.Transactional

/**
 * Implementación de los casos de uso para [Venta].
 *
 * Hereda el CRUD genérico de [AbstractCrudServiceOperations] y consulta el último número
 * de serie registrado mediante [VentaRepository].
 */
@Service
class VentaService(
    private val ventaRepository: VentaRepository
) : AbstractCrudServiceOperations<Venta, Int>(ventaRepository), VentaServiceAPI {

    /**
     * Obtiene el número de serie más alto registrado en ventas.
     *
     * @return Último número de serie entero para calcular el siguiente correlativo.
     */
    @Transactional
    override fun findMAxNumeroSerie(): Int {
        return ventaRepository.findMAxNumeroSerie()
    }
}
