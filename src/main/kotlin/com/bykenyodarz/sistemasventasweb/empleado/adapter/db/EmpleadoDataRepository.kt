package com.bykenyodarz.sistemasventasweb.empleado.adapter.db

import com.bykenyodarz.sistemasventasweb.empleado.domain.Empleado
import com.bykenyodarz.sistemasventasweb.empleado.port.out.EmpleadoRepository
import com.bykenyodarz.sistemasventasweb.shared.infrastructure.AbstractAdapterOperations
import org.springframework.stereotype.Repository

@Repository
class EmpleadoDataRepository(
    repository: SpringDataEmpleadoRepository
) : AbstractAdapterOperations<Empleado, EmpleadoData, Int, SpringDataEmpleadoRepository>(
    repository,
    { data -> data.toDomain() },
    { domain -> domain.toData() }
), EmpleadoRepository {

    override fun findEmpleadoByUserAndDni(user: String, dni: String): Empleado? {
        val optional = repository.findEmpleadoByUserAndDni(user, dni)
        return optional.map { data -> data.toDomain() }.orElse(null)
    }

    override fun findByUser(user: String): Empleado? {
        val optional = repository.findByUser(user)
        return optional.map { data -> data.toDomain() }.orElse(null)
    }
}
