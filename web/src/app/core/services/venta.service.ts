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

/**
 * Servicio Angular para comunicarse con `/api/ventas`.
 * Hereda el CRUD básico de {@link CommonService} y permite solicitar el número de serie.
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
}
