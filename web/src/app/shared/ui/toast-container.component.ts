import { Component, inject } from '@angular/core';
import { NotificationService, ToastSeverity } from './notification.service';

/**
 * Contenedor global de notificaciones toast estilizado con Tailwind CSS.
 */
@Component({
  selector: 'app-toast-container',
  standalone: true,
  template: `
    <div class="fixed top-4 right-4 z-50 flex flex-col gap-2 w-80 max-w-[calc(100vw-2rem)] pointer-events-none">
      @for (toast of notificationService.toasts(); track toast.id) {
        <div
          role="alert"
          class="pointer-events-auto rounded-lg border px-4 py-3 shadow-lg transition-all flex items-start justify-between gap-3"
          [class]="getClasses(toast.severity)"
        >
          <div class="min-w-0">
            @if (toast.summary) {
              <p class="text-sm font-semibold leading-tight">{{ toast.summary }}</p>
            }
            @if (toast.detail) {
              <p class="text-xs mt-1 opacity-90 break-words">{{ toast.detail }}</p>
            }
          </div>
          <button
            type="button"
            aria-label="Cerrar notificación"
            class="text-current opacity-60 hover:opacity-100 text-sm font-bold leading-none cursor-pointer"
            (click)="notificationService.remove(toast.id!)"
          >
            ×
          </button>
        </div>
      }
    </div>
  `,
})
export class ToastContainerComponent {
  readonly notificationService = inject(NotificationService);

  getClasses(severity?: ToastSeverity): string {
    switch (severity) {
      case 'success':
        return 'bg-emerald-50 border-emerald-200 text-emerald-900';
      case 'warn':
        return 'bg-amber-50 border-amber-200 text-amber-900';
      case 'error':
        return 'bg-rose-50 border-rose-200 text-rose-900';
      default:
        return 'bg-sky-50 border-sky-200 text-sky-900';
    }
  }
}
