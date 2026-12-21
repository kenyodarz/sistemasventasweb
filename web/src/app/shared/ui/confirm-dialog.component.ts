import { Component, inject } from '@angular/core';
import { ConfirmService } from './confirm.service';

/**
 * Diálogo modal global de confirmación estilizado con tokens globales y Tailwind CSS.
 */
@Component({
  selector: 'app-confirm-dialog',
  standalone: true,
  template: `
    @if (confirmService.current(); as req) {
      <div class="animate-fade-in fixed inset-0 z-50 flex items-center justify-center bg-brand/50 backdrop-blur-xs p-4">
        <div role="dialog" aria-modal="true" class="animate-panel-in w-full max-w-md surface-card p-6 shadow-2xl">
          <h3 class="text-lg font-semibold text-ink">{{ req.header }}</h3>
          <p class="mt-2 text-sm text-ink-muted">{{ req.message }}</p>
          <div class="mt-6 flex justify-end gap-2">
            <button type="button" class="btn btn-outline" (click)="confirmService.reject()">
              {{ req.rejectLabel }}
            </button>
            <button type="button" class="btn btn-error" (click)="confirmService.accept()">
              {{ req.acceptLabel }}
            </button>
          </div>
        </div>
      </div>
    }
  `,
})
export class ConfirmDialogComponent {
  readonly confirmService = inject(ConfirmService);
}
