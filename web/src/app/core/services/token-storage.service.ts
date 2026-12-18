import { Injectable } from '@angular/core';

const TOKEN_KEY = 'auth-token'
const USER_KEY = 'auth-user'

/**
 * Servicio encargado de guardar, leer y limpiar los datos de sesión en `sessionStorage`
 * (se borran automáticamente al cerrar la pestaña del navegador).
 */
@Injectable({
  providedIn: 'root',
})
export class TokenStorageService {
  constructor() {}

  /** Elimina todos los datos de sesión almacenados (cierre de sesión). */
  signOut() {
    window.sessionStorage.clear();
  }

  /**
   * Guarda el token de sesión en `sessionStorage`.
   * @param token Cadena de autenticación a almacenar.
   */
  guardarToken(token: string): void {
    window.sessionStorage.removeItem(TOKEN_KEY);
    window.sessionStorage.setItem(TOKEN_KEY, token);
  }

  /**
   * Recupera el token de sesión almacenado.
   * @returns Token actual o `null` si no hay sesión.
   */
  obtenerToken(): string {
    return window.sessionStorage.getItem(TOKEN_KEY);
  }

  /**
   * Guarda los datos del empleado logueado serializados como JSON.
   * @param user Objeto empleado devuelto por el backend.
   */
  guardarUsuario(user: any): void {
    window.sessionStorage.removeItem(USER_KEY);
    window.sessionStorage.setItem(USER_KEY, JSON.stringify(user));
  }

  /**
   * Recupera los datos del empleado logueado desde `sessionStorage`.
   * @returns Objeto usuario parseado o `null` si no existe.
   */
  obtenerUsuario() {
    return JSON.parse(sessionStorage.getItem(USER_KEY));
  }
}
