package com.bykenyodarz.sistemasventasweb.empleado.port.out

import com.bykenyodarz.sistemasventasweb.empleado.domain.Empleado
import com.bykenyodarz.sistemasventasweb.shared.domain.GenericServiceAPI

interface EmpleadoRepository : GenericServiceAPI<Empleado, Int> {
    fun findEmpleadoByUserAndDni(user: String, dni: String): Empleado?
    fun findByUser(user: String): Empleado?
}
