import { CurrencyPipe, DatePipe } from '@angular/common';
import { Component, computed, inject, signal } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { catchError, of, switchMap, tap } from 'rxjs';
import { DEBTS_API } from '../../core/api/debts-api';
import { MEMBERS_API } from '../../core/api/members-api';
import { PAYMENTS_API } from '../../core/api/payments-api';
import { Debt } from '../../core/models/debt';
import { Payment } from '../../core/models/payment';
import { NOTIFIER } from '../../core/notifications/notifier';

@Component({
  selector: 'app-payment-page',
  imports: [ReactiveFormsModule, CurrencyPipe, DatePipe],
  templateUrl: './payment-page.html',
})
export class PaymentPage {
  private readonly debtsApi = inject(DEBTS_API);
  private readonly paymentsApi = inject(PAYMENTS_API);
  private readonly notifier = inject(NOTIFIER);

  protected readonly members = toSignal(
    inject(MEMBERS_API)
      .list()
      .pipe(catchError(() => of([]))),
    { initialValue: [] },
  );
  protected readonly memberId = new FormControl<number | null>(null);
  protected readonly debts = signal<Debt[]>([]);
  protected readonly selectedIds = signal<ReadonlySet<number>>(new Set());
  protected readonly receipt = signal<Payment | null>(null);
  protected readonly paying = signal(false);
  protected readonly total = computed(
    () =>
      this.debts()
        .filter((debt) => this.selectedIds().has(debt.id))
        .reduce((sum, debt) => sum + Math.round(debt.amount * 100), 0) / 100,
  );

  constructor() {
    this.memberId.valueChanges
      .pipe(
        tap(() => this.receipt.set(null)),
        switchMap((memberId) => this.findPending(memberId)),
      )
      .subscribe((debts) => this.show(debts));
  }

  protected toggle(debtId: number): void {
    const selection = new Set(this.selectedIds());
    if (!selection.delete(debtId)) {
      selection.add(debtId);
    }
    this.selectedIds.set(selection);
  }

  protected toggleAll(): void {
    const everySelected = this.selectedIds().size === this.debts().length;
    this.selectedIds.set(new Set(everySelected ? [] : this.debts().map((debt) => debt.id)));
  }

  protected pay(): void {
    const memberId = this.memberId.value!;
    this.paying.set(true);
    this.paymentsApi.pay({ memberId, debtIds: [...this.selectedIds()] }).subscribe({
      next: (payment) => {
        this.paying.set(false);
        this.receipt.set(payment);
        this.notifier.success('Pago registrado');
        this.reload(memberId);
      },
      error: () => {
        this.paying.set(false);
        this.reload(memberId);
      },
    });
  }

  protected print(): void {
    window.print();
  }

  private reload(memberId: number): void {
    this.findPending(memberId).subscribe((debts) => this.show(debts));
  }

  private findPending(memberId: number | null) {
    if (memberId === null) {
      return of([]);
    }
    return this.debtsApi.search({ memberId, status: 'PENDING' }).pipe(catchError(() => of([])));
  }

  private show(debts: Debt[]): void {
    this.debts.set(debts);
    this.selectedIds.set(new Set());
  }
}
