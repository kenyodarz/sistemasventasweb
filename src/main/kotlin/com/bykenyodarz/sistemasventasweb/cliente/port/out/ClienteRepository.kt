package com.bykenyodarz.sistemasventasweb.cliente.port.out

import com.bykenyodarz.sistemasventasweb.cliente.domain.Cliente
import com.bykenyodarz.sistemasventasweb.shared.domain.GenericServiceAPI

interface ClienteRepository : GenericServiceAPI<Cliente, Int> {
    fun findByDni(dni: String): Cliente?
}
