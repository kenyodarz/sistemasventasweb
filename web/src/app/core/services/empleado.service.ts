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

/**
 * Servicio Angular para comunicarse con `/api/empleados`.
 * Hereda el CRUD básico de {@link CommonService} y añade la validación de login.
 */
@Injectable({
  providedIn: 'root',
})
export class EmpleadoService extends CommonService<Empleado, number>{
  protected URL_API: string = `${API_URL}/empleados`;
  constructor(protected http: HttpClient) { super(http); }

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
