import { HttpClient, HttpHeaders } from '@angular/common/http';
// RxJS
import { Observable } from 'rxjs';

/**
 * Servicio HTTP genérico que evita repetir las llamadas CRUD (`all`, `{id}`, `save`, `DELETE {id}`)
 * en cada servicio Angular (`ClienteService`, `ProductoService`, etc.).
 *
 * @typeParam E Tipo de modelo de datos que maneja el servicio (ej. `Cliente`).
 * @typeParam ID Tipo del identificador único (ej. `number`).
 */
export class CommonService<E, ID> {
  /** URL base del recurso en el backend (ej. `http://localhost:8080/api/clientes`). */
  protected URL_API: string;
  constructor(protected http: HttpClient) {}

  /**
   * Obtiene todos los registros del recurso (`GET {URL_API}/all`).
   * @returns Observable con el arreglo de elementos devuelto por el backend.
   */
  getAll(): Observable<E[]> {
    return this.http.get<E[]>(`${this.URL_API}/all`);
  }

  /**
   * Consulta un único registro por su ID (`GET {URL_API}/{id}`).
   * @param id Identificador del registro buscado.
   * @returns Observable con el elemento encontrado.
   */
  getOne(id: ID): Observable<E> {
    return this.http.get<E>(`${this.URL_API}/${id}`);
  }

  /**
   * Crea un nuevo registro o actualiza uno existente (`POST {URL_API}/save`).
   * @param entity Objeto con los datos a guardar en formato JSON.
   * @returns Observable con el registro guardado tal como lo devuelve el servidor.
   */
  save(entity: E): Observable<E> {
    let headers = new HttpHeaders();
    headers = headers.set('Content-Type', 'application/json');
    return this.http.post<E>(`${this.URL_API}/save`, JSON.stringify(entity), {
      headers: headers,
    });
  }

  /**
   * Elimina un registro por su ID (`DELETE {URL_API}/{id}`).
   * @param id Identificador del registro a eliminar.
   * @returns Observable con el registro eliminado.
   */
  delete(id: ID): Observable<E> {
    return this.http.delete<E>(`${this.URL_API}/${id}`);
  }
}
