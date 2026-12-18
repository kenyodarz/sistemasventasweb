package com.bykenyodarz.sistemasventasweb.empleado.port.`in`

import com.bykenyodarz.sistemasventasweb.empleado.domain.Empleado
import com.bykenyodarz.sistemasventasweb.shared.domain.GenericServiceAPI

interface EmpleadoServiceAPI : GenericServiceAPI<Empleado, Int> {
    fun findEmpleadoByUserAndDni(user: String, dni: String): Empleado?
}
