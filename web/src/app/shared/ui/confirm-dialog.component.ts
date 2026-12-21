import { Component, inject } from '@angular/core';
import { ConfirmService } from './confirm.service';

/**
 * Diálogo modal global de confirmación estilizado con Tailwind CSS.
 */
@Component({
  selector: 'app-confirm-dialog',
  standalone: true,
  template: `
    @if (confirmService.current(); as req) {
      <div class="fixed inset-0 z-50 flex items-center justify-center bg-slate-900/50 backdrop-blur-xs p-4">
        <div role="dialog" aria-modal="true" class="w-full max-w-md rounded-xl bg-white p-6 shadow-2xl border border-slate-200">
          <h3 class="text-lg font-semibold text-slate-900">{{ req.header }}</h3>
          <p class="mt-2 text-sm text-slate-600">{{ req.message }}</p>
          <div class="mt-6 flex justify-end gap-2">
            <button
              type="button"
              class="rounded-lg border border-slate-300 bg-white px-4 py-2 text-sm font-medium text-slate-700 hover:bg-slate-50 cursor-pointer"
              (click)="confirmService.reject()"
            >
              {{ req.rejectLabel }}
            </button>
            <button
              type="button"
              class="rounded-lg bg-rose-600 px-4 py-2 text-sm font-medium text-white hover:bg-rose-700 cursor-pointer"
              (click)="confirmService.accept()"
            >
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
