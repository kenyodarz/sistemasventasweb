package com.bykenyodarz.sistemasventasweb.venta.service

import com.bykenyodarz.sistemasventasweb.cliente.port.out.ClienteRepository
import com.bykenyodarz.sistemasventasweb.empleado.port.out.EmpleadoRepository
import com.bykenyodarz.sistemasventasweb.producto.domain.Producto
import com.bykenyodarz.sistemasventasweb.producto.port.out.ProductoRepository
import com.bykenyodarz.sistemasventasweb.shared.application.AbstractCrudServiceOperations
import com.bykenyodarz.sistemasventasweb.venta.domain.DetalleVenta
import com.bykenyodarz.sistemasventasweb.venta.domain.Venta
import com.bykenyodarz.sistemasventasweb.venta.port.`in`.RegistrarVentaCommand
import com.bykenyodarz.sistemasventasweb.venta.port.`in`.RegistrarVentaResult
import com.bykenyodarz.sistemasventasweb.venta.port.`in`.VentaServiceAPI
import com.bykenyodarz.sistemasventasweb.venta.port.out.DetalleVentaRepository
import com.bykenyodarz.sistemasventasweb.venta.port.out.VentaRepository
import com.bykenyodarz.sistemasventasweb.venta.util.GenerarSerie
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service
import java.time.LocalDate

/**
 * Implementación de los casos de uso para [Venta].
 *
 * Hereda el CRUD genérico de [AbstractCrudServiceOperations] y orquesta únicamente
 * puertos de dominio (`port/out`) para mantener la arquitectura hexagonal modular.
 */
@Service
class VentaService(
    private val ventaRepository: VentaRepository,
    private val detalleVentaRepository: DetalleVentaRepository,
    private val clienteRepository: ClienteRepository,
    private val empleadoRepository: EmpleadoRepository,
    private val productoRepository: ProductoRepository
) : AbstractCrudServiceOperations<Venta, Int>(ventaRepository), VentaServiceAPI {

    /**
     * Obtiene el número de serie más alto registrado en ventas.
     *
     * @return Último número de serie entero para calcular el siguiente correlativo.
     */
    @Transactional
    override fun findMAxNumeroSerie(): Int {
        return ventaRepository.findMAxNumeroSerie()
    }

    /**
     * Registra la cabecera de venta, sus detalles y el descuento de stock de forma atómica.
     *
     * Valida **todos** los ítems antes de realizar cualquier escritura en la base de datos.
     * Si algún producto no existe o no cuenta con stock suficiente, lanza una excepción que
     * provoca el rollback automático de la transacción.
     *
     * @param command Comando con cliente, empleado e ítems solicitados.
     * @return [RegistrarVentaResult] con la venta y detalles guardados.
     */
    @Transactional
    override fun registrarVenta(command: RegistrarVentaCommand): RegistrarVentaResult {
        require(command.items.isNotEmpty()) { "La venta debe incluir al menos un producto" }

        val cliente = clienteRepository.getById(command.idCliente)
            ?: throw NoSuchElementException("Cliente no encontrado con ID ${command.idCliente}")
        val empleado = empleadoRepository.getById(command.idEmpleado)
            ?: throw NoSuchElementException("Empleado no encontrado con ID ${command.idEmpleado}")

        // Validación previa de todos los ítems antes de persistir (fail-fast)
        val productosValidados: List<Pair<Producto, Int>> = command.items.map { item ->
            require(item.cantidad > 0) {
                "La cantidad para el producto ${item.idProducto} debe ser mayor a cero"
            }
            val producto = productoRepository.getById(item.idProducto)
                ?: throw NoSuchElementException("Producto no encontrado con ID ${item.idProducto}")
            val stockDisponible = producto.stock ?: 0
            require(stockDisponible >= item.cantidad) {
                "Stock insuficiente para '${producto.nombres}' (disponible: $stockDisponible, solicitado: ${item.cantidad})"
            }
            producto to item.cantidad
        }

        val generarSerie = GenerarSerie()
        generarSerie.numeroSerie(ventaRepository.findMAxNumeroSerie())

        val montoTotal = productosValidados.sumOf { (producto, cantidad) ->
            (producto.precio ?: 0.0) * cantidad
        }

        val ventaGuardada = ventaRepository.save(
            Venta(
                cliente = cliente,
                empleado = empleado,
                numeroSerie = generarSerie.numero,
                fechaVentas = LocalDate.now(),
                monto = montoTotal,
                estado = "1"
            )
        )

        val detallesGuardados = productosValidados.map { (producto, cantidad) ->
            producto.stock = (producto.stock ?: 0) - cantidad
            productoRepository.save(producto)
            detalleVentaRepository.save(
                DetalleVenta(
                    venta = ventaGuardada,
                    producto = producto,
                    cantidad = cantidad,
                    precioVenta = producto.precio ?: 0.0
                )
            )
        }

        return RegistrarVentaResult(venta = ventaGuardada, detalles = detallesGuardados)
    }
}
