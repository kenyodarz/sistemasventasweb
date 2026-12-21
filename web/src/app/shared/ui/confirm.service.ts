import { Injectable, signal } from '@angular/core';

export interface ConfirmOptions {
  header?: string;
  message: string;
  acceptLabel?: string;
  rejectLabel?: string;
  accept?: () => void;
  reject?: () => void;
}

/**
 * Servicio ligero de confirmación modal basado en Angular Signals.
 * Reemplaza a `ConfirmationService` de PrimeNG sin dependencias externas (100% MIT).
 */
@Injectable({ providedIn: 'root' })
export class ConfirmService {
  readonly current = signal<ConfirmOptions | null>(null);

  /** Abre el diálogo modal de confirmación con las opciones indicadas. */
  confirm(options: ConfirmOptions): void {
    this.current.set({
      header: 'Confirmación',
      acceptLabel: 'Sí',
      rejectLabel: 'No',
      ...options,
    });
  }

  /** Ejecuta la acción de aceptación y cierra el diálogo. */
  accept(): void {
    const req = this.current();
    this.current.set(null);
    req?.accept?.();
  }

  /** Ejecuta la acción de cancelación y cierra el diálogo. */
  reject(): void {
    const req = this.current();
    this.current.set(null);
    req?.reject?.();
  }
}
