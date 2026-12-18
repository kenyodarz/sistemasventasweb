package com.bykenyodarz.sistemasventasweb.cliente.service

import com.bykenyodarz.sistemasventasweb.cliente.domain.Cliente
import com.bykenyodarz.sistemasventasweb.cliente.port.`in`.ClienteServiceAPI
import com.bykenyodarz.sistemasventasweb.cliente.port.out.ClienteRepository
import com.bykenyodarz.sistemasventasweb.shared.application.AbstractCrudServiceOperations
import org.springframework.stereotype.Service
import jakarta.transaction.Transactional

/**
 * Implementación de los casos de uso para [Cliente].
 *
 * Hereda el CRUD genérico de [AbstractCrudServiceOperations] y delega en el puerto
 * [ClienteRepository] sin acoplarse directamente a JPA ni a MySQL.
 */
@Service
class ClienteService(
    private val clienteRepository: ClienteRepository
) : AbstractCrudServiceOperations<Cliente, Int>(clienteRepository), ClienteServiceAPI {

    /**
     * Busca un cliente por su DNI dentro de una transacción.
     *
     * @param dni Documento de identidad del cliente.
     * @return El [Cliente] encontrado o `null` si no existe.
     */
    @Transactional
    override fun findByDni(dni: String): Cliente? {
        return clienteRepository.findByDni(dni)
    }
}
