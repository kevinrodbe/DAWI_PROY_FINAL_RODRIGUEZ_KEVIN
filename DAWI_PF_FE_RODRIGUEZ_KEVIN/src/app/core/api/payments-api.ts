import { HttpClient } from '@angular/common/http';
import { Injectable, InjectionToken, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Payment, PaymentRequest } from '../models/payment';

export interface PaymentsApi {
  pay(request: PaymentRequest): Observable<Payment>;
}

@Injectable({ providedIn: 'root' })
export class HttpPaymentsApi implements PaymentsApi {
  private readonly http = inject(HttpClient);
  private readonly url = `${environment.apiUrl}/payments`;

  pay(request: PaymentRequest): Observable<Payment> {
    return this.http.post<Payment>(this.url, request);
  }
}

export const PAYMENTS_API = new InjectionToken<PaymentsApi>('PAYMENTS_API', {
  providedIn: 'root',
  factory: () => inject(HttpPaymentsApi),
});
