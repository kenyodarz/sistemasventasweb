package com.bykenyodarz.sistemasventasweb.venta.adapter.rest.`in`.v1

import com.bykenyodarz.sistemasventasweb.cliente.adapter.rest.`in`.dto.ClienteResponse
import com.bykenyodarz.sistemasventasweb.cliente.domain.Cliente
import com.bykenyodarz.sistemasventasweb.empleado.adapter.rest.`in`.dto.EmpleadoResponse
import com.bykenyodarz.sistemasventasweb.empleado.domain.Empleado
import com.bykenyodarz.sistemasventasweb.producto.adapter.rest.`in`.dto.ProductoResponse
import com.bykenyodarz.sistemasventasweb.shared.entrypoints.AbstractGenericRestController
import com.bykenyodarz.sistemasventasweb.venta.adapter.rest.`in`.dto.CreateVentaRequest
import com.bykenyodarz.sistemasventasweb.venta.adapter.rest.`in`.dto.DetalleVentaResponse
import com.bykenyodarz.sistemasventasweb.venta.adapter.rest.`in`.dto.RegistrarVentaRequest
import com.bykenyodarz.sistemasventasweb.venta.adapter.rest.`in`.dto.RegistrarVentaResponse
import com.bykenyodarz.sistemasventasweb.venta.adapter.rest.`in`.dto.VentaResponse
import com.bykenyodarz.sistemasventasweb.venta.domain.Venta
import com.bykenyodarz.sistemasventasweb.venta.port.`in`.ItemVentaCommand
import com.bykenyodarz.sistemasventasweb.venta.port.`in`.RegistrarVentaCommand
import com.bykenyodarz.sistemasventasweb.venta.port.`in`.VentaServiceAPI
import com.bykenyodarz.sistemasventasweb.venta.util.GenerarSerie
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

/**
 * Controlador REST para gestionar ventas en `/api/ventas`.
 *
 * Hereda el CRUD base de [AbstractGenericRestController], expone la generación de número
 * de serie correlativo y el registro atómico transaccional (`POST /api/ventas/registrar`).
 */
@RestController
@CrossOrigin(origins = ["*"], maxAge = 3600)
@RequestMapping("/api/ventas")
@Tag(name = "venta")
class VentasRestController(
    private val ventaServiceAPI: VentaServiceAPI
) : AbstractGenericRestController<Venta, Int, CreateVentaRequest, VentaResponse>(
    ventaServiceAPI,
    { req ->
        Venta(
            idVenta = req.idVenta,
            cliente = req.cliente?.let {
                Cliente(
                    idCliente = it.idCliente,
                    dni = it.dni,
                    nombres = it.nombres,
                    direccion = it.direccion,
                    estado = it.estado
                )
            },
            empleado = req.empleado?.let {
                Empleado(
                    idEmpleado = it.idEmpleado,
                    dni = it.dni,
                    nombres = it.nombres,
                    telefono = it.telefono,
                    estado = it.estado,
                    user = it.user
                )
            },
            numeroSerie = req.numeroSerie,
            fechaVentas = req.fechaVentas,
            monto = req.monto,
            estado = req.estado
        )
    },
    { entity ->
        VentaResponse(
            idVenta = entity.idVenta,
            cliente = entity.cliente?.let {
                ClienteResponse(
                    idCliente = it.idCliente,
                    dni = it.dni,
                    nombres = it.nombres,
                    direccion = it.direccion,
                    estado = it.estado
                )
            },
            empleado = entity.empleado?.let {
                EmpleadoResponse(
                    idEmpleado = it.idEmpleado,
                    dni = it.dni,
                    nombres = it.nombres,
                    telefono = it.telefono,
                    estado = it.estado,
                    user = it.user
                )
            },
            numeroSerie = entity.numeroSerie,
            fechaVentas = entity.fechaVentas,
            monto = entity.monto,
            estado = entity.estado
        )
    }
) {

    /**
     * Calcula el próximo número de serie de factura con formato de 8 dígitos (ej. `00000001`).
     *
     * @return `200 OK` con un objeto [GenerarSerie] conteniendo el valor numérico y formateado.
     */
    @GetMapping("/serie")
    fun obtenerNumeroSerie(): ResponseEntity<GenerarSerie> {
        val generarSerie = GenerarSerie()
        generarSerie.numeroSerie(ventaServiceAPI.findMAxNumeroSerie())
        return ResponseEntity.ok().body(generarSerie)
    }

    /**
     * Registra una venta completa (cabecera, detalles y descuento de stock) en una única transacción.
     *
     * Los errores de validación (`@Valid`), stock insuficiente (`400`) o entidades inexistentes (`404`)
     * son traducidos automáticamente a `ProblemDetail` (RFC 9457) por `GlobalExceptionHandler`.
     *
     * @param request Datos del cliente, empleado e ítems a vender.
     * @return `201 Created` con [RegistrarVentaResponse].
     */
    @PostMapping("/registrar")
    fun registrarVenta(@RequestBody @Valid request: RegistrarVentaRequest): ResponseEntity<RegistrarVentaResponse> {
        val command = RegistrarVentaCommand(
            idCliente = request.idCliente,
            idEmpleado = request.idEmpleado,
            items = request.items.map { ItemVentaCommand(idProducto = it.idProducto, cantidad = it.cantidad) }
        )
        val result = ventaServiceAPI.registrarVenta(command)
        val ventaResponse = toResponse(result.venta)
        val detallesResponse = result.detalles.map { detalle ->
            DetalleVentaResponse(
                idDetalleVenta = detalle.idDetalleVenta,
                venta = ventaResponse,
                producto = detalle.producto?.let { p ->
                    ProductoResponse(
                        idProducto = p.idProducto,
                        nombres = p.nombres,
                        precio = p.precio,
                        stock = p.stock,
                        estado = p.estado
                    )
                },
                cantidad = detalle.cantidad,
                precioVenta = detalle.precioVenta
            )
        }
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(RegistrarVentaResponse(venta = ventaResponse, detalles = detallesResponse))
    }
}
