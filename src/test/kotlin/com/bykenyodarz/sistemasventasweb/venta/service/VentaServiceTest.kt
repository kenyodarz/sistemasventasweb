package com.bykenyodarz.sistemasventasweb.venta.service

import com.bykenyodarz.sistemasventasweb.cliente.domain.Cliente
import com.bykenyodarz.sistemasventasweb.cliente.port.out.ClienteRepository
import com.bykenyodarz.sistemasventasweb.empleado.domain.Empleado
import com.bykenyodarz.sistemasventasweb.empleado.port.out.EmpleadoRepository
import com.bykenyodarz.sistemasventasweb.producto.domain.Producto
import com.bykenyodarz.sistemasventasweb.producto.port.out.ProductoRepository
import com.bykenyodarz.sistemasventasweb.venta.domain.DetalleVenta
import com.bykenyodarz.sistemasventasweb.venta.domain.Venta
import com.bykenyodarz.sistemasventasweb.venta.port.`in`.ItemVentaCommand
import com.bykenyodarz.sistemasventasweb.venta.port.`in`.RegistrarVentaCommand
import com.bykenyodarz.sistemasventasweb.venta.port.out.DetalleVentaRepository
import com.bykenyodarz.sistemasventasweb.venta.port.out.VentaRepository
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mockito.*

class VentaServiceTest {

    private lateinit var repository: VentaRepository
    private lateinit var detalleVentaRepository: DetalleVentaRepository
    private lateinit var clienteRepository: ClienteRepository
    private lateinit var empleadoRepository: EmpleadoRepository
    private lateinit var productoRepository: ProductoRepository
    private lateinit var service: VentaService

    @BeforeEach
    fun setUp() {
        repository = mock(VentaRepository::class.java)
        detalleVentaRepository = mock(DetalleVentaRepository::class.java)
        clienteRepository = mock(ClienteRepository::class.java)
        empleadoRepository = mock(EmpleadoRepository::class.java)
        productoRepository = mock(ProductoRepository::class.java)
        service = VentaService(
            repository,
            detalleVentaRepository,
            clienteRepository,
            empleadoRepository,
            productoRepository
        )
    }

    @Test
    fun testGetAll() {
        val venta = Venta(idVenta = 1, numeroSerie = "00000001")
        `when`(repository.getAll()).thenReturn(listOf(venta))

        val result = service.getAll()
        assertEquals(1, result.size)
        assertEquals(venta, result[0])
        verify(repository).getAll()
    }

    @Test
    fun testGetByIdFound() {
        val venta = Venta(idVenta = 1)
        `when`(repository.getById(1)).thenReturn(venta)

        val result = service.getById(1)
        assertNotNull(result)
        assertEquals(venta, result)
        verify(repository).getById(1)
    }

    @Test
    fun testGetByIdNotFound() {
        `when`(repository.getById(1)).thenReturn(null)

        val result = service.getById(1)
        assertNull(result)
        verify(repository).getById(1)
    }

    @Test
    fun testSave() {
        val venta = Venta(idVenta = 1)
        `when`(repository.save(venta)).thenReturn(venta)

        val result = service.save(venta)
        assertEquals(venta, result)
        verify(repository).save(venta)
    }

    @Test
    fun testDelete() {
        doNothing().`when`(repository).deleteById(1)

        service.deleteById(1)
        verify(repository).deleteById(1)
    }

    @Test
    fun testFindMaxNumeroSerie() {
        `when`(repository.findMAxNumeroSerie()).thenReturn(15)

        val result = service.findMAxNumeroSerie()
        assertEquals(15, result)
        verify(repository).findMAxNumeroSerie()
    }

    @Test
    fun `registrarVenta camino feliz calcula serie monto persiste detalles y descuenta stock`() {
        val cliente = Cliente(idCliente = 1, dni = "111", nombres = "Ana")
        val empleado = Empleado(idEmpleado = 2, dni = "222", nombres = "Carlos", user = "emp01")
        val prod1 = Producto(idProducto = 10, nombres = "Mouse", precio = 20.0, stock = 5, estado = "1")
        val prod2 = Producto(idProducto = 20, nombres = "Teclado", precio = 50.0, stock = 3, estado = "1")

        `when`(clienteRepository.getById(1)).thenReturn(cliente)
        `when`(empleadoRepository.getById(2)).thenReturn(empleado)
        `when`(productoRepository.getById(10)).thenReturn(prod1)
        `when`(productoRepository.getById(20)).thenReturn(prod2)
        `when`(repository.findMAxNumeroSerie()).thenReturn(7)
        `when`(repository.save(anyNonNullVenta())).thenAnswer { it.arguments[0] as Venta }
        `when`(detalleVentaRepository.save(anyNonNullDetalle())).thenAnswer { it.arguments[0] as DetalleVenta }
        `when`(productoRepository.save(anyNonNullProducto())).thenAnswer { it.arguments[0] as Producto }

        val command = RegistrarVentaCommand(
            idCliente = 1,
            idEmpleado = 2,
            items = listOf(
                ItemVentaCommand(idProducto = 10, cantidad = 2),
                ItemVentaCommand(idProducto = 20, cantidad = 1)
            )
        )

        val result = service.registrarVenta(command)

        assertEquals("00000008", result.venta.numeroSerie)
        assertEquals(90.0, result.venta.monto)
        assertEquals("1", result.venta.estado)
        assertEquals(2, result.detalles.size)
        assertEquals(3, prod1.stock)
        assertEquals(2, prod2.stock)
        verify(repository).save(anyNonNullVenta())
        verify(detalleVentaRepository, times(2)).save(anyNonNullDetalle())
        verify(productoRepository, times(2)).save(anyNonNullProducto())
    }

    @Test
    fun `registrarVenta con stock insuficiente lanza IllegalArgumentException sin persistir nada`() {
        val cliente = Cliente(idCliente = 1, dni = "111", nombres = "Ana")
        val empleado = Empleado(idEmpleado = 2, dni = "222", nombres = "Carlos", user = "emp01")
        val prod1 = Producto(idProducto = 10, nombres = "Mouse", precio = 20.0, stock = 5, estado = "1")
        val prod2 = Producto(idProducto = 20, nombres = "Teclado", precio = 50.0, stock = 1, estado = "1")

        `when`(clienteRepository.getById(1)).thenReturn(cliente)
        `when`(empleadoRepository.getById(2)).thenReturn(empleado)
        `when`(productoRepository.getById(10)).thenReturn(prod1)
        `when`(productoRepository.getById(20)).thenReturn(prod2)

        val command = RegistrarVentaCommand(
            idCliente = 1,
            idEmpleado = 2,
            items = listOf(
                ItemVentaCommand(idProducto = 10, cantidad = 2),
                ItemVentaCommand(idProducto = 20, cantidad = 4)
            )
        )

        assertThrows(IllegalArgumentException::class.java) {
            service.registrarVenta(command)
        }
        assertEquals(5, prod1.stock)
        assertEquals(1, prod2.stock)
        verify(repository, never()).save(anyNonNullVenta())
        verify(detalleVentaRepository, never()).save(anyNonNullDetalle())
        verify(productoRepository, never()).save(anyNonNullProducto())
    }

    @Test
    fun `registrarVenta con cliente inexistente lanza NoSuchElementException`() {
        `when`(clienteRepository.getById(99)).thenReturn(null)

        val command = RegistrarVentaCommand(
            idCliente = 99,
            idEmpleado = 2,
            items = listOf(ItemVentaCommand(idProducto = 10, cantidad = 1))
        )

        assertThrows(NoSuchElementException::class.java) {
            service.registrarVenta(command)
        }
        verify(repository, never()).save(anyNonNullVenta())
    }

    private fun anyNonNullVenta(): Venta {
        any<Venta>()
        return Venta()
    }

    private fun anyNonNullDetalle(): DetalleVenta {
        any<DetalleVenta>()
        return DetalleVenta()
    }

    private fun anyNonNullProducto(): Producto {
        any<Producto>()
        return Producto()
    }
}
