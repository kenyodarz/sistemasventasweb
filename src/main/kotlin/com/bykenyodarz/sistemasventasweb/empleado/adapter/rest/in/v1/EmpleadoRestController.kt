package com.bykenyodarz.sistemasventasweb.empleado.adapter.rest.`in`.v1

import com.bykenyodarz.sistemasventasweb.empleado.port.`in`.EmpleadoServiceAPI
import com.bykenyodarz.sistemasventasweb.empleado.domain.Empleado
import com.bykenyodarz.sistemasventasweb.empleado.adapter.rest.`in`.dto.CreateEmpleadoRequest
import com.bykenyodarz.sistemasventasweb.empleado.adapter.rest.`in`.dto.EmpleadoResponse
import com.bykenyodarz.sistemasventasweb.shared.entrypoints.AbstractGenericRestController
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

/**
 * Controlador REST para gestionar empleados en `/api/empleados`.
 *
 * Hereda el CRUD base de [AbstractGenericRestController] y expone la validación de acceso
 * por usuario y DNI utilizada en la pantalla de login.
 */
@RestController
@CrossOrigin(origins = ["*"], maxAge = 3600)
@RequestMapping("/api/empleados")
@Tag(name = "empleado")
class EmpleadoRestController(
    private val empleadoServiceAPI: EmpleadoServiceAPI
) : AbstractGenericRestController<Empleado, Int, CreateEmpleadoRequest, EmpleadoResponse>(
    empleadoServiceAPI,
    { req ->
        Empleado(
            idEmpleado = req.idEmpleado,
            dni = req.dni,
            nombres = req.nombres,
            telefono = req.telefono,
            estado = req.estado,
            user = req.user
        )
    },
    { entity ->
        EmpleadoResponse(
            idEmpleado = entity.idEmpleado,
            dni = entity.dni,
            nombres = entity.nombres,
            telefono = entity.telefono,
            estado = entity.estado,
            user = entity.user
        )
    }
) {

    /**
     * Valida si existe un empleado registrado con el usuario y DNI indicados.
     *
     * @param user Nombre de usuario del empleado.
     * @param dni Documento de identidad usado como clave básica de acceso.
     * @return `200 OK` con el [EmpleadoResponse], o `404 Not Found` si no coincide.
     */
    @GetMapping("/validar/{user}/{dni}")
    fun validarEmpleado(@PathVariable user: String, @PathVariable dni: String): ResponseEntity<*> {
        return when (val empleado = empleadoServiceAPI.findEmpleadoByUserAndDni(user, dni)) {
            null -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario no Encontrado")
            else -> ResponseEntity.ok().body(toResponse(empleado))
        }
    }
}
