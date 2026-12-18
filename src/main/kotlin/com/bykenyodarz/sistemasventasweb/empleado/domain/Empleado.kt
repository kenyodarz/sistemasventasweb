package com.bykenyodarz.sistemasventasweb.empleado.domain

data class Empleado(
    var idEmpleado: Int? = null,
    var dni: String? = null,
    var nombres: String? = null,
    var telefono: String? = null,
    var estado: String? = null,
    var user: String? = null,
    var passwordHash: String? = null
)
