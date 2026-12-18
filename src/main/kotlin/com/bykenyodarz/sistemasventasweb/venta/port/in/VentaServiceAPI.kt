package com.bykenyodarz.sistemasventasweb.venta.port.`in`

import com.bykenyodarz.sistemasventasweb.shared.domain.GenericServiceAPI
import com.bykenyodarz.sistemasventasweb.venta.domain.DetalleVenta
import com.bykenyodarz.sistemasventasweb.venta.domain.Venta

/**
 * Ítem solicitado para el registro atómico de una venta.
 *
 * @property idProducto Identificador del producto a vender.
 * @property cantidad Unidades solicitadas del producto.
 */
data class ItemVentaCommand(
    val idProducto: Int,
    val cantidad: Int
)

/**
 * Comando de entrada del caso de uso de registro atómico de venta.
 *
 * @property idCliente Identificador del cliente comprador.
 * @property idEmpleado Identificador del empleado que registra la venta.
 * @property items Lista no vacía de productos y cantidades a vender.
 */
data class RegistrarVentaCommand(
    val idCliente: Int,
    val idEmpleado: Int,
    val items: List<ItemVentaCommand>
)

/**
 * Resultado del registro atómico de venta con su cabecera y detalles persistidos.
 */
data class RegistrarVentaResult(
    val venta: Venta,
    val detalles: List<DetalleVenta>
)

interface VentaServiceAPI : GenericServiceAPI<Venta, Int> {
    fun findMAxNumeroSerie(): Int

    /**
     * Registra cabecera de venta, detalles y descuento de stock en una única transacción.
     *
     * @param command Datos de cliente, empleado e ítems a vender.
     * @return Venta persistida junto con sus renglones de detalle.
     * @throws NoSuchElementException Si el cliente, empleado o algún producto no existe.
     * @throws IllegalArgumentException Si no hay ítems, alguna cantidad es <= 0 o el stock es insuficiente.
     */
    fun registrarVenta(command: RegistrarVentaCommand): RegistrarVentaResult
}
