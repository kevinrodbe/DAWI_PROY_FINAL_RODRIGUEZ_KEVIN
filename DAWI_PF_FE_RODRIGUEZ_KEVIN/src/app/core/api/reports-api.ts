import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable, InjectionToken, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { DailyCashReport, DebtReport } from '../models/report';

export interface ReportsApi {
  dailyCash(date: string): Observable<DailyCashReport>;
  debtsByMember(memberId: number | null): Observable<DebtReport>;
}

@Injectable({ providedIn: 'root' })
export class HttpReportsApi implements ReportsApi {
  private readonly http = inject(HttpClient);
  private readonly url = `${environment.apiUrl}/reports`;

  dailyCash(date: string): Observable<DailyCashReport> {
    return this.http.get<DailyCashReport>(`${this.url}/daily-cash`, {
      params: new HttpParams().set('date', date),
    });
  }

  debtsByMember(memberId: number | null): Observable<DebtReport> {
    const params =
      memberId === null ? new HttpParams() : new HttpParams().set('memberId', memberId);
    return this.http.get<DebtReport>(`${this.url}/debts-by-member`, { params });
  }
}

export const REPORTS_API = new InjectionToken<ReportsApi>('REPORTS_API', {
  providedIn: 'root',
  factory: () => inject(HttpReportsApi),
});
