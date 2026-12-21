import { Injectable, signal } from '@angular/core';

export type ToastSeverity = 'success' | 'info' | 'warn' | 'error';

export interface ToastMessage {
  id?: number;
  severity?: ToastSeverity;
  summary?: string;
  detail?: string;
  life?: number;
}

/**
 * Servicio ligero de notificaciones toast basado en Angular Signals.
 * Reemplaza a `MessageService` de PrimeNG sin dependencias externas (100% MIT).
 */
@Injectable({ providedIn: 'root' })
export class NotificationService {
  private nextId = 1;
  readonly toasts = signal<ToastMessage[]>([]);

  /** Muestra un nuevo mensaje toast y lo oculta automáticamente tras `life` ms. */
  add(message: ToastMessage): void {
    const id = this.nextId++;
    const toast: ToastMessage = {
      severity: 'info',
      life: 4000,
      ...message,
      id,
    };
    this.toasts.update((list) => [...list, toast]);
    if (toast.life && toast.life > 0) {
      setTimeout(() => this.remove(id), toast.life);
    }
  }

  /** Elimina un toast por su identificador. */
  remove(id: number): void {
    this.toasts.update((list) => list.filter((t) => t.id !== id));
  }

  /** Limpia todas las notificaciones visibles. */
  clear(): void {
    this.toasts.set([]);
  }
}
