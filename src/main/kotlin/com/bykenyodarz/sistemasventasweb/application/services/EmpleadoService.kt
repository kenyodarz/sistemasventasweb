package com.bykenyodarz.sistemasventasweb.application.services

import com.bykenyodarz.sistemasventasweb.domain.model.Empleado
import com.bykenyodarz.sistemasventasweb.domain.ports.EmpleadoRepository
import com.bykenyodarz.sistemasventasweb.shared.application.AbstractCrudServiceOperations
import org.springframework.stereotype.Service
import jakarta.transaction.Transactional

/**
 * Implementación de los casos de uso para [Empleado].
 *
 * Hereda el CRUD genérico de [AbstractCrudServiceOperations] y expone la validación de acceso
 * por usuario y DNI a través del puerto [EmpleadoRepository].
 */
@Service
class EmpleadoService(
    private val empleadoRepository: EmpleadoRepository
) : AbstractCrudServiceOperations<Empleado, Int>(empleadoRepository), EmpleadoServiceAPI {

    /**
     * Busca un empleado que coincida con el usuario y DNI proporcionados.
     *
     * @param user Nombre de usuario registrado.
     * @param dni Documento de identidad del empleado.
     * @return El [Empleado] encontrado o `null` si no coincide.
     */
    @Transactional
    override fun findEmpleadoByUserAndDni(user: String, dni: String): Empleado? {
        return empleadoRepository.findEmpleadoByUserAndDni(user, dni)
    }
}
