import { HttpClient } from '@angular/common/http';
import { Injectable, InjectionToken, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Stall, StallRequest } from '../models/stall';

export interface StallsApi {
  list(): Observable<Stall[]>;
  get(id: number): Observable<Stall>;
  create(request: StallRequest): Observable<Stall>;
  update(id: number, request: StallRequest): Observable<Stall>;
}

@Injectable({ providedIn: 'root' })
export class HttpStallsApi implements StallsApi {
  private readonly http = inject(HttpClient);
  private readonly url = `${environment.apiUrl}/stalls`;

  list(): Observable<Stall[]> {
    return this.http.get<Stall[]>(this.url);
  }

  get(id: number): Observable<Stall> {
    return this.http.get<Stall>(`${this.url}/${id}`);
  }

  create(request: StallRequest): Observable<Stall> {
    return this.http.post<Stall>(this.url, request);
  }

  update(id: number, request: StallRequest): Observable<Stall> {
    return this.http.put<Stall>(`${this.url}/${id}`, request);
  }
}

export const STALLS_API = new InjectionToken<StallsApi>('STALLS_API', {
  providedIn: 'root',
  factory: () => inject(HttpStallsApi),
});
