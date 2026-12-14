import { Component, computed, inject, signal } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { catchError, of } from 'rxjs';
import { CONCEPTS_API } from '../../core/api/concepts-api';
import { DEBTS_API } from '../../core/api/debts-api';
import { MEMBERS_API } from '../../core/api/members-api';
import { STALLS_API } from '../../core/api/stalls-api';
import { NOTIFIER } from '../../core/notifications/notifier';
import { currentPeriod } from '../../shared/dates';

@Component({
  selector: 'app-debt-form',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './debt-form.html',
})
export class DebtForm {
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
  protected readonly members = toSignal(
    inject(MEMBERS_API)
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
  protected readonly saving = signal(false);
  protected readonly form = this.formBuilder.group({
    conceptId: this.formBuilder.control<number | null>(null, Validators.required),
    chargeTo: this.formBuilder.nonNullable.control<'STALL' | 'MEMBER'>('STALL'),
    stallId: this.formBuilder.control<number | null>(null),
    memberId: this.formBuilder.control<number | null>(null),
    period: this.formBuilder.nonNullable.control(currentPeriod(), Validators.required),
    amount: this.formBuilder.control<number | null>(null, [
      Validators.required,
      Validators.min(0.01),
    ]),
  });

  protected save(): void {
    const { conceptId, chargeTo, stallId, memberId, period, amount } = this.form.getRawValue();
    const byStall = chargeTo === 'STALL';
    const target = byStall ? stallId : memberId;
    if (this.form.invalid || target === null) {
      this.form.markAllAsTouched();
      this.notifier.error('Completa todos los datos de la deuda');
      return;
    }
    this.saving.set(true);
    this.debtsApi
      .create({
        conceptId: conceptId!,
        stallId: byStall ? stallId : null,
        memberId: byStall ? null : memberId,
        period,
        amount: amount!,
      })
      .subscribe({
        next: () => {
          this.notifier.success('Deuda generada');
          this.router.navigate(['/debts']);
        },
        error: () => this.saving.set(false),
      });
  }
}
