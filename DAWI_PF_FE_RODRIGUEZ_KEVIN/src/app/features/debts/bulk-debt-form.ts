import { Component, computed, inject, signal } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { catchError, of } from 'rxjs';
import { CONCEPTS_API } from '../../core/api/concepts-api';
import { DEBTS_API } from '../../core/api/debts-api';
import { STALLS_API } from '../../core/api/stalls-api';
import { BulkTarget } from '../../core/models/debt';
import { NOTIFIER } from '../../core/notifications/notifier';
import { currentPeriod } from '../../shared/dates';

@Component({
  selector: 'app-bulk-debt-form',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './bulk-debt-form.html',
})
export class BulkDebtForm {
  private readonly debtsApi = inject(DEBTS_API);
  private readonly notifier = inject(NOTIFIER);
  private readonly router = inject(Router);
  private readonly formBuilder = inject(FormBuilder);

  protected readonly concepts = toSignal(
    inject(CONCEPTS_API)
      .list()
      .pipe(catchError(() => of([]))),
    { initialValue: [] },
  );
  private readonly stalls = toSignal(
    inject(STALLS_API)
      .list()
      .pipe(catchError(() => of([]))),
    { initialValue: [] },
  );
  protected readonly memberStalls = computed(() =>
    this.stalls().filter((stall) => stall.ownerType === 'MEMBER'),
  );
  protected readonly selectedStalls = signal<ReadonlySet<number>>(new Set());
  protected readonly saving = signal(false);
  protected readonly form = this.formBuilder.group({
    conceptId: this.formBuilder.control<number | null>(null, Validators.required),
    period: this.formBuilder.nonNullable.control(currentPeriod(), Validators.required),
    amount: this.formBuilder.control<number | null>(null, [
      Validators.required,
      Validators.min(0.01),
    ]),
    target: this.formBuilder.nonNullable.control<BulkTarget>('ALL_MEMBER_STALLS'),
  });

  protected toggle(stallId: number): void {
    const selection = new Set(this.selectedStalls());
    if (!selection.delete(stallId)) {
      selection.add(stallId);
    }
    this.selectedStalls.set(selection);
  }

  protected save(): void {
    const { conceptId, period, amount, target } = this.form.getRawValue();
    const stallIds = target === 'SELECTED_STALLS' ? [...this.selectedStalls()] : [];
    if (this.form.invalid || (target === 'SELECTED_STALLS' && stallIds.length === 0)) {
      this.form.markAllAsTouched();
      this.notifier.error('Completa los datos y selecciona al menos un puesto');
      return;
    }
    this.saving.set(true);
    this.debtsApi
      .createBulk({ conceptId: conceptId!, period, amount: amount!, target, stallIds })
      .subscribe({
        next: ({ created, skipped }) => {
          this.notifier.success(`Deudas generadas: ${created}. Omitidas: ${skipped}.`);
          this.router.navigate(['/debts']);
        },
        error: () => this.saving.set(false),
      });
  }
}
