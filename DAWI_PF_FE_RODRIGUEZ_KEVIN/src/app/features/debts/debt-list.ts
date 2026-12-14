import { CurrencyPipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { FormBuilder, ReactiveFormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { catchError, of, startWith, switchMap } from 'rxjs';
import { DEBTS_API } from '../../core/api/debts-api';
import { MEMBERS_API } from '../../core/api/members-api';
import { Debt, DebtFilter, DebtStatus } from '../../core/models/debt';

@Component({
  selector: 'app-debt-list',
  imports: [ReactiveFormsModule, RouterLink, CurrencyPipe],
  templateUrl: './debt-list.html',
})
export class DebtList {
  private readonly debtsApi = inject(DEBTS_API);
  private readonly formBuilder = inject(FormBuilder);

  protected readonly filter = this.formBuilder.group({
    memberId: this.formBuilder.control<number | null>(null),
    status: this.formBuilder.control<DebtStatus | null>('PENDING'),
  });
  protected readonly members = toSignal(
    inject(MEMBERS_API)
      .list()
      .pipe(catchError(() => of([]))),
    { initialValue: [] },
  );
  protected readonly debts = signal<Debt[]>([]);

  constructor() {
    this.filter.valueChanges
      .pipe(
        startWith(this.filter.value),
        switchMap(() =>
          this.debtsApi
            .search(this.filter.getRawValue() as DebtFilter)
            .pipe(catchError(() => of([]))),
        ),
      )
      .subscribe((debts) => this.debts.set(debts));
  }
}
