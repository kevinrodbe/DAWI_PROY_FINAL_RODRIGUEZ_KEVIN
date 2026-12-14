import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable, InjectionToken, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { BulkDebtRequest, BulkDebtResult, Debt, DebtFilter, DebtRequest } from '../models/debt';

export interface DebtsApi {
  search(filter: DebtFilter): Observable<Debt[]>;
  create(request: DebtRequest): Observable<Debt>;
  createBulk(request: BulkDebtRequest): Observable<BulkDebtResult>;
}

@Injectable({ providedIn: 'root' })
export class HttpDebtsApi implements DebtsApi {
  private readonly http = inject(HttpClient);
  private readonly url = `${environment.apiUrl}/debts`;

  search(filter: DebtFilter): Observable<Debt[]> {
    let params = new HttpParams();
    if (filter.memberId !== null) {
      params = params.set('memberId', filter.memberId);
    }
    if (filter.status !== null) {
      params = params.set('status', filter.status);
    }
    return this.http.get<Debt[]>(this.url, { params });
  }

  create(request: DebtRequest): Observable<Debt> {
    return this.http.post<Debt>(this.url, request);
  }

  createBulk(request: BulkDebtRequest): Observable<BulkDebtResult> {
    return this.http.post<BulkDebtResult>(`${this.url}/bulk`, request);
  }
}

export const DEBTS_API = new InjectionToken<DebtsApi>('DEBTS_API', {
  providedIn: 'root',
  factory: () => inject(HttpDebtsApi),
});
