import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { TokenStorageService } from '../services/token-storage.service';

/**
 * Interceptor funcional HTTP que adjunta el header `Authorization: Bearer <token>`
 * en todas las peticiones salientes cuando existe un JWT en `sessionStorage`,
 * excluyendo la ruta pública de autenticación (`/api/auth/login`).
 */
export const authInterceptor: HttpInterceptorFn = (req, next) => {
  if (req.url.includes('/api/auth/login')) {
    return next(req);
  }
  const tokenStorage = inject(TokenStorageService);
  const token = tokenStorage.obtenerToken();
  if (!token) {
    return next(req);
  }
  const authReq = req.clone({
    setHeaders: {
      Authorization: `Bearer ${token}`,
    },
  });
  return next(authReq);
};
