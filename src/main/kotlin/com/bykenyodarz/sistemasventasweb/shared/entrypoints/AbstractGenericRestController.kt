package com.bykenyodarz.sistemasventasweb.shared.entrypoints

import com.bykenyodarz.sistemasventasweb.shared.domain.GenericServiceAPI
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.BindingResult
import org.springframework.validation.FieldError
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import java.io.Serializable
import java.util.function.Consumer
import jakarta.validation.Valid

/**
 * Controlador REST base que evita repetir las operaciones CRUD (listar, buscar, guardar y eliminar)
 * en cada entidad del sistema.
 *
 * Cada controlador específico (`ClienteRestController`, `ProductoRestController`, etc.) hereda
 * de esta clase y solo define cómo convertir entre DTOs y modelos de dominio.
 *
 * @param E Tipo del modelo de dominio (por ejemplo, `Cliente`).
 * @param ID Tipo del identificador único (por ejemplo, `Int`).
 * @param REQ Tipo del DTO de entrada recibido en JSON al guardar.
 * @param RES Tipo del DTO de salida devuelto en JSON al cliente.
 * @property serviceAPI Servicio genérico encargado de la lógica de negocio.
 * @property toEntity Función que convierte un DTO de entrada ([REQ]) en un modelo de dominio ([E]).
 * @property toResponse Función que convierte un modelo de dominio ([E]) en un DTO de salida ([RES]).
 */
abstract class AbstractGenericRestController<E : Any, ID : Serializable, REQ : Any, RES : Any>(
    protected val serviceAPI: GenericServiceAPI<E, ID>,
    protected val toEntity: (REQ) -> E,
    protected val toResponse: (E) -> RES
) {

    /**
     * Convierte los errores de validación de [BindingResult] en un mapa legible `campo -> mensaje`.
     *
     * @param result Resultado de validar el cuerpo JSON con `@Valid`.
     * @return Respuesta HTTP `400 Bad Request` con los errores encontrados.
     */
    protected fun validar(result: BindingResult): ResponseEntity<*> {
        val errores: MutableMap<String, Any> = HashMap()
        with(result) {
            fieldErrors.forEach(Consumer { err: FieldError ->
                "El campo ${err.field} ${err.defaultMessage}".also { errores[err.field] = it }
            })
        }
        return ResponseEntity.badRequest().body<Map<String, Any>>(errores)
    }

    /**
     * Lista todos los registros disponibles.
     *
     * @return Respuesta HTTP `200 OK` con la lista de DTOs de salida.
     */
    @GetMapping("/all")
    open fun getAll(): ResponseEntity<List<RES>> {
        val list = serviceAPI.getAll().map(toResponse)
        return ResponseEntity.ok().body(list)
    }

    /**
     * Busca un único registro por su identificador.
     *
     * @param id Identificador del recurso a consultar.
     * @return Respuesta HTTP `200 OK` con el recurso encontrado o `404 Not Found` si no existe.
     */
    @GetMapping("/{id}")
    open fun getOne(@PathVariable id: ID): ResponseEntity<*> {
        val entity = serviceAPI.getById(id) ?: return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Recurso no encontrado")
        return ResponseEntity.ok().body(toResponse(entity))
    }

    /**
     * Crea un registro nuevo o actualiza uno existente si el DTO incluye su identificador.
     *
     * @param request Datos enviados en el cuerpo JSON de la petición.
     * @param result Resultado de validación automática de campos (`@NotBlank`, `@NotNull`, etc.).
     * @return `201 Created` con el recurso guardado, o `400 Bad Request` si hay errores de validación.
     */
    @PostMapping("/save")
    open fun save(@RequestBody @Valid request: REQ, result: BindingResult): ResponseEntity<*> {
        if (result.hasErrors()) {
            return validar(result)
        }
        val entity = toEntity(request)
        val savedEntity = serviceAPI.save(entity)
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(savedEntity))
    }

    /**
     * Elimina un registro por su identificador usando el verbo HTTP estándar `DELETE`.
     *
     * @param id Identificador del recurso a eliminar.
     * @return `200 OK` con el recurso eliminado, o `404 Not Found` si no existe.
     */
    @DeleteMapping("/{id}")
    open fun deleteById(@PathVariable id: ID): ResponseEntity<Any> {
        val entity = serviceAPI.getById(id) ?: return ResponseEntity(HttpStatus.NOT_FOUND)
        serviceAPI.deleteById(id)
        return ResponseEntity.ok().body(toResponse(entity) as Any)
    }

    /**
     * Alias temporal heredado para eliminar por `GET /delete/{id}`.
     * Se recomienda usar [deleteById] (`DELETE /{id}`).
     */
    @Deprecated(
        message = "Usar DELETE /{id} en su lugar. Se mantiene temporalmente por compatibilidad con el frontend.",
        replaceWith = ReplaceWith("deleteById(id)")
    )
    @GetMapping("/delete/{id}")
    open fun delete(@PathVariable id: ID): ResponseEntity<Any> = deleteById(id)
}
