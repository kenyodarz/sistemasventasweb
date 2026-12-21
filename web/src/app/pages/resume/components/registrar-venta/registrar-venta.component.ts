import { ChangeDetectorRef, Component, OnInit } from '@angular/core';

import { RouterModule, Router } from '@angular/router';
import {
  FormsModule,
  ReactiveFormsModule,
  UntypedFormBuilder,
} from '@angular/forms';

// Servicios UI propios (100% MIT / Tailwind)
import { NotificationService } from 'src/app/shared/ui/notification.service';
import { ConfirmService } from 'src/app/shared/ui/confirm.service';

// Servicios
import { ClienteService } from 'src/app/core/services/cliente.service';
import { ProductoService } from 'src/app/core/services/producto.service';
import { VentaService } from 'src/app/core/services/venta.service';
import { DetalleVentaService } from 'src/app/core/services/detalle-venta.service';
import { TokenStorageService } from 'src/app/core/services/token-storage.service';

// Modelos
import { Cliente } from 'src/app/core/models/cliente';
import { Producto } from 'src/app/core/models/producto';
import { Venta } from 'src/app/core/models/venta';
import { DetalleVenta } from 'src/app/core/models/detalle-venta';
import { Empleado } from 'src/app/core/models/empleado';
import { NuevaVenta } from 'src/app/core/models/nueva-venta';

@Component({
  selector: 'app-registrar-venta',
  standalone: true,
  templateUrl: './registrar-venta.component.html',
  styleUrls: ['./registrar-venta.component.css'],
  imports: [RouterModule, FormsModule, ReactiveFormsModule],
})
export class RegistrarVentaComponent implements OnInit {
  cliente: Cliente = null;
  producto: Producto = new Producto();
  ventasNuevas: NuevaVenta[] = [];
  dni: string = '';
  idProducto: number;
  nombreCliente = '';
  total: number = 0;
  cantidadProducto: number = 0;
  numeroSerie: string;

  constructor(
    private readonly clienteService: ClienteService,
    private readonly productoService: ProductoService,
    private readonly ventaService: VentaService,
    private readonly detalleVentaService: DetalleVentaService,
    private readonly router: Router,
    private readonly fb: UntypedFormBuilder,
    private readonly messageService: NotificationService,
    private readonly confirmationService: ConfirmService,
    private readonly token: TokenStorageService,
    private readonly cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.obtenerNumeroSerie();
  }

  /**
   * Realiza la búsqueda de un cliente utilizando su número de DNI.
   * Si la consulta es exitosa, guarda el cliente y actualiza el formulario.
   * En caso de error, muestra una notificación toast y limpia los datos.
   *
   * @param dni El número de Documento Nacional de Identidad del cliente.
   */
  buscarClientePorDNI(dni: string) {
    this.clienteService.encontrarClientePorDNI(dni).subscribe({
      next: (cliente: Cliente) => {
        this.cliente = cliente;
        this.dni = cliente.dni;
        this.nombreCliente = cliente.nombres;
        this.cdr.markForCheck();
      },
      error: (err) => {
        this.messageService.add({
          severity: 'error',
          summary: '¡¡¡Error!!!',
          detail: err.error.message,
        });
        this.dni = '';
        this.nombreCliente = '';
        this.cliente = null;
        this.cdr.markForCheck();
      }
    });
  }

  /**
   * Obtiene la información de un producto por su ID, validando que tenga stock disponible.
   * Si el producto cuenta con existencias, inicializa la cantidad de compra en 1.
   *
   * @param id El ID del producto a buscar.
   */
  obtenerProducto(id: number) {
    if (id !== null && id !== 0) {
      this.productoService.obtenerProductoConStock(id).subscribe({
        next: (producto) => {
          this.producto = producto;
          this.idProducto = producto.idProducto;
          if (producto.stock > 0) {
            this.cantidadProducto = 1;
          }
          this.cdr.markForCheck();
        },
        error: (err: any) => {
          this.messageService.add({
            severity: 'error',
            summary: '¡¡¡Error!!!',
            detail: err.error,
          });
          this.idProducto = null;
          this.producto = new Producto();
          this.cdr.markForCheck();
        }
      });
    }
  }

  obtenerNumeroSerie() {
    this.ventaService.obtenerSerie().subscribe((w) => {
      this.numeroSerie = w.numero;
      this.cdr.markForCheck();
    });
  }

  /**
   * Añade el producto seleccionado a la lista de ventas temporales.
   * Calcula el subtotal basándose en el precio y la cantidad, actualiza el monto total,
   * y limpia el producto seleccionado para la próxima entrada.
   */
  onAgregarProducto() {
    let nuevaVenta: NuevaVenta = new NuevaVenta();
    nuevaVenta.id = this.producto.idProducto;
    nuevaVenta.idProducto = this.producto;
    nuevaVenta.descriptionP = this.producto.nombres;
    nuevaVenta.precio = this.producto.precio;
    nuevaVenta.cantidad = this.cantidadProducto;
    nuevaVenta.subtotal = this.producto.precio * this.cantidadProducto;
    this.ventasNuevas.push(nuevaVenta);
    this.producto = new Producto();
    this.calcularTotal();
    this.idProducto = null;
  }

  onEliminar(ventaNueva) {
    this.ventasNuevas.splice(
      this.ventasNuevas.findIndex((e) => e.id === ventaNueva.id),
      1
    );
    this.calcularTotal();
  }

  calcularTotal() {
    this.total = 0;
    this.ventasNuevas.forEach((e) => {
      this.total += e.subtotal;
    });
  }

  /**
   * Procesa el registro final de la venta en el backend.
   * Asocia el cliente, el empleado que realiza la venta, el número de serie
   * y el monto acumulado. Al guardarse, añade los detalles de la venta y
   * actualiza el stock físico de cada producto.
   */
  onGenerarVenta() {
    const empleado: Empleado = this.token.obtenerUsuario();
    const payload = {
      idCliente: this.cliente.idCliente,
      idEmpleado: empleado.idEmpleado,
      items: this.ventasNuevas.map((nv) => ({
        idProducto: nv.idProducto.idProducto,
        cantidad: nv.cantidad,
      })),
    };
    this.ventaService.registrarVenta(payload).subscribe({
      next: (res) => {
        this.messageService.add({
          severity: 'success',
          summary: '¡¡¡Exito!!!',
          detail: `Guardado correctamente ${res.venta.numeroSerie}`,
        });
        this.router.navigateByUrl('/resume/home');
      },
      error: (err) => {
        this.messageService.add({
          severity: 'error',
          summary: '¡¡¡Error!!!',
          detail: err.error?.detail ?? err.error ?? 'No se pudo registrar la venta',
        });
      },
    });
  }

  agregarDetalleVente(venta: Venta) {
    this.ventasNuevas.forEach((nuevaVenta) => {
      let detalleVenta = new DetalleVenta();
      detalleVenta.cantidad = nuevaVenta.cantidad;
      detalleVenta.precioVenta = nuevaVenta.subtotal;
      detalleVenta.producto = nuevaVenta.idProducto;
      detalleVenta.venta = venta;
      this.detalleVentaService
        .save(detalleVenta)
        .subscribe((detalleVenta: DetalleVenta) => {
          this.actualizarStock(detalleVenta);
        });
    });
  }

  actualizarStock(detalleVenta: DetalleVenta) {
    this.productoService
      .actualizarStock(detalleVenta.producto.idProducto, detalleVenta.cantidad)
      .subscribe((producto: Producto) => {
        this.messageService.add({
          severity: 'info',
          summary: 'Agregado',
          detail: `Agregado correctamente ${producto.nombres}`,
        });
      });
  }
}
