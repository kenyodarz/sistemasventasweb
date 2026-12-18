// Angular
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
// Servicio Generico
import { CommonService } from './common.service';
// Variable de Entorno
import { API_URL } from 'src/environments/environment';
// Modelo
import { Cliente } from 'src/app/core/models/cliente';
import { Observable } from 'rxjs';
/**
 * Servicio Angular para comunicarse con `/api/clientes`.
 * Hereda el CRUD básico de {@link CommonService} y agrega la búsqueda por DNI.
 */
@Injectable({
  providedIn: 'root',
})
export class ClienteService extends CommonService<Cliente, number> {
  protected URL_API: string = `${API_URL}/clientes`;
  constructor(protected http: HttpClient) {
    super(http);
  }

  /**
   * Busca un cliente usando su número de DNI (`GET /api/clientes/dni/{dni}`).
   * @param dni Documento de identidad del cliente.
   * @returns Observable con el cliente encontrado.
   */
  encontrarClientePorDNI(dni: string): Observable<Cliente> {
    return this.http.get<Cliente>(`${this.URL_API}/dni/${dni}`);
  }
}
