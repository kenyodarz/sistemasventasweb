package com.bykenyodarz.sistemasventasweb.empleado.adapter.db

import com.bykenyodarz.sistemasventasweb.empleado.domain.Empleado

fun EmpleadoData.toDomain(): Empleado {
    return Empleado(
        idEmpleado = this.idEmpleado,
        dni = this.dni,
        nombres = this.nombres,
        telefono = this.telefono,
        estado = this.estado,
        user = this.user,
        passwordHash = this.passwordHash
    )
}

fun Empleado.toData(): EmpleadoData {
    val data = EmpleadoData()
    data.idEmpleado = this.idEmpleado
    data.dni = this.dni
    data.nombres = this.nombres
    data.telefono = this.telefono
    data.estado = this.estado
    data.user = this.user
    data.passwordHash = this.passwordHash
    return data
}
