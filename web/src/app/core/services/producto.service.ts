// Angular
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
// Servicio Generico
import { CommonService } from './common.service';
// Variable de Entorno
import { API_URL } from "src/environments/environment";
// Modelo
import { Producto } from "src/app/core/models/producto";
import { Observable } from 'rxjs';

/**
 * Servicio Angular para comunicarse con `/api/productos`.
 * Hereda el CRUD básico de {@link CommonService} y añade consultas de inventario.
 */
@Injectable({
  providedIn: 'root',
})
export class ProductoService extends CommonService<Producto, number> {
  protected URL_API: string = `${API_URL}/productos`;
  constructor(protected http: HttpClient) {
    super(http);
  }

  /**
   * Obtiene un producto únicamente si existe y tiene stock disponible (`GET /api/productos/with-stock/{id}`).
   * @param id Identificador del producto.
   * @returns Observable con el producto disponible.
   */
  obtenerProductoConStock(id: number): Observable<Producto> {
    return this.http.get<Producto>(`${this.URL_API}/with-stock/${id}`);
  }

  /**
   * Descuenta unidades del stock usando el endpoint semántico `PATCH /api/productos/{id}/stock`.
   */
  descontarStock(id: number, cantidadDescontar: number): Observable<Producto> {
    return this.http.patch<Producto>(`${this.URL_API}/${id}/stock`, { cantidadDescontar });
  }

  /**
   * Descuenta unidades del stock de un producto (`GET /api/productos/actualizar/{id}/{cantidad}`).
   * @deprecated Usar {@link descontarStock}.
   */
  actualizarStock(id: number, cantidad: number): Observable<Producto> {
    return this.http.get<Producto>(`${this.URL_API}/actualizar/${id}/${cantidad}`)
  }
}
