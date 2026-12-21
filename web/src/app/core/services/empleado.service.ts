// Angular
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
// Servicio Generico
import { CommonService } from './common.service';
// Variable de Entorno
import { API_URL } from "src/environments/environment";
// Modelo
import { Empleado } from "src/app/core/models/empleado";
import { Observable } from 'rxjs';

export interface LoginResponse {
  token: string;
  type: string;
  username: string;
  expiresInMs: number;
  idEmpleado?: number;
  nombres?: string;
}

/**
 * Servicio Angular para comunicarse con `/api/empleados` y `/api/auth/login`.
 * Hereda el CRUD básico de {@link CommonService}.
 */
@Injectable({
  providedIn: 'root',
})
export class EmpleadoService extends CommonService<Empleado, number>{
  protected URL_API: string = `${API_URL}/empleados`;
  constructor(protected http: HttpClient) { super(http); }

  /**
   * Autentica al empleado contra `POST /api/auth/login` y devuelve el JWT Bearer.
   * @param credenciales Objeto con `username` y `password`.
   */
  login(credenciales: { username: string; password: string }): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${API_URL}/auth/login`, credenciales);
  }

  /**
   * Valida las credenciales de inicio de sesión (`GET /api/empleados/validar/{user}/{dni}`).
   * @param credenciales Objeto con las propiedades `username` y `password` (DNI).
   * @returns Observable con los datos del empleado autenticado.
   */
  validarEmpleado(credenciales: any):Observable<Empleado>{
    return this.http.get<Empleado>(
      `${this.URL_API}/validar/${credenciales.username}/${credenciales.password}`
    );
  }
}
