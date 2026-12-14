import { HttpClient } from '@angular/common/http';
import { Injectable, InjectionToken, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { ChargeConcept, ChargeConceptRequest } from '../models/charge-concept';

export interface ConceptsApi {
  list(): Observable<ChargeConcept[]>;
  create(request: ChargeConceptRequest): Observable<ChargeConcept>;
  update(id: number, request: ChargeConceptRequest): Observable<ChargeConcept>;
}

@Injectable({ providedIn: 'root' })
export class HttpConceptsApi implements ConceptsApi {
  private readonly http = inject(HttpClient);
  private readonly url = `${environment.apiUrl}/charge-concepts`;

  list(): Observable<ChargeConcept[]> {
    return this.http.get<ChargeConcept[]>(this.url);
  }

  create(request: ChargeConceptRequest): Observable<ChargeConcept> {
    return this.http.post<ChargeConcept>(this.url, request);
  }

  update(id: number, request: ChargeConceptRequest): Observable<ChargeConcept> {
    return this.http.put<ChargeConcept>(`${this.url}/${id}`, request);
  }
}

export const CONCEPTS_API = new InjectionToken<ConceptsApi>('CONCEPTS_API', {
  providedIn: 'root',
  factory: () => inject(HttpConceptsApi),
});
