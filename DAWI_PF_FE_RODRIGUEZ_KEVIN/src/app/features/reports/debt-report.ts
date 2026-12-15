import { CurrencyPipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { catchError, of, startWith, switchMap } from 'rxjs';
import { MEMBERS_API } from '../../core/api/members-api';
import { REPORTS_API } from '../../core/api/reports-api';
import { DebtReport as Report } from '../../core/models/report';

@Component({
  selector: 'app-debt-report',
  imports: [ReactiveFormsModule, CurrencyPipe],
  templateUrl: './debt-report.html',
})
export class DebtReport {
  private readonly reportsApi = inject(REPORTS_API);

  protected readonly members = toSignal(
    inject(MEMBERS_API)
      .list()
      .pipe(catchError(() => of([]))),
    { initialValue: [] },
  );
  protected readonly memberId = new FormControl<number | null>(null);
  protected readonly report = signal<Report | null>(null);

  constructor() {
    this.memberId.valueChanges
      .pipe(
        startWith(this.memberId.value),
        switchMap((memberId) =>
          this.reportsApi.debtsByMember(memberId).pipe(catchError(() => of(null))),
        ),
      )
      .subscribe((report) => this.report.set(report));
  }

  protected print(): void {
    window.print();
  }
}
