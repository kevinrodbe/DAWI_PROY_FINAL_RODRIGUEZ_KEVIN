import { CurrencyPipe, DatePipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { catchError, filter, of, startWith, switchMap } from 'rxjs';
import { REPORTS_API } from '../../core/api/reports-api';
import { DailyCashReport as Report } from '../../core/models/report';
import { currentDate } from '../../shared/dates';

@Component({
  selector: 'app-daily-cash-report',
  imports: [ReactiveFormsModule, CurrencyPipe, DatePipe],
  templateUrl: './daily-cash-report.html',
})
export class DailyCashReport {
  private readonly reportsApi = inject(REPORTS_API);

  protected readonly date = new FormControl(currentDate(), { nonNullable: true });
  protected readonly report = signal<Report | null>(null);

  constructor() {
    this.date.valueChanges
      .pipe(
        startWith(this.date.value),
        filter(Boolean),
        switchMap((date) => this.reportsApi.dailyCash(date).pipe(catchError(() => of(null)))),
      )
      .subscribe((report) => this.report.set(report));
  }

  protected print(): void {
    window.print();
  }
}
