// Angular
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
// Servicio Generico
import { CommonService } from './common.service';
// Variable de Entorno
import { API_URL } from "src/environments/environment";
// Modelo
import { Venta } from "src/app/core/models/venta";
import { Observable } from 'rxjs';

export interface RegistrarVentaPayload {
  idCliente: number;
  idEmpleado: number;
  items: { idProducto: number; cantidad: number }[];
}

export interface RegistrarVentaResponse {
  venta: Venta;
  detalles: any[];
}

/**
 * Servicio Angular para comunicarse con `/api/ventas`.
 * Hereda el CRUD básico de {@link CommonService}, solicita serie y registra ventas atómicas.
 */
@Injectable({
  providedIn: 'root',
})
export class VentaService extends CommonService<Venta, number>{
  protected URL_API: string = `${API_URL}/ventas`;
  constructor(protected http: HttpClient) { super(http); }

  /**
   * Solicita el siguiente número de serie formateado (`GET /api/ventas/serie`).
   * @returns Observable con el objeto `{ dato, numero }` generado por el backend.
   */
  obtenerSerie():Observable<any>{
    return this.http.get<any>(`${this.URL_API}/serie`)
  }

  /**
   * Registra cabecera, detalles y descuento de stock en una única transacción (`POST /api/ventas/registrar`).
   */
  registrarVenta(payload: RegistrarVentaPayload): Observable<RegistrarVentaResponse> {
    return this.http.post<RegistrarVentaResponse>(`${this.URL_API}/registrar`, payload);
  }
}
