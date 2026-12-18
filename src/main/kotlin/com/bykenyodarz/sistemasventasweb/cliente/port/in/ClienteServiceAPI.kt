package com.bykenyodarz.sistemasventasweb.cliente.port.`in`

import com.bykenyodarz.sistemasventasweb.cliente.domain.Cliente
import com.bykenyodarz.sistemasventasweb.shared.domain.GenericServiceAPI

interface ClienteServiceAPI : GenericServiceAPI<Cliente, Int> {
    fun findByDni(dni: String): Cliente?
}
