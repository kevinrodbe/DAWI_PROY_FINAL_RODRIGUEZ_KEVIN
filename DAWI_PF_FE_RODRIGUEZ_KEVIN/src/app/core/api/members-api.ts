import { HttpClient } from '@angular/common/http';
import { Injectable, InjectionToken, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Member, MemberRequest } from '../models/member';

export interface MembersApi {
  list(): Observable<Member[]>;
  get(id: number): Observable<Member>;
  create(request: MemberRequest): Observable<Member>;
  update(id: number, request: MemberRequest): Observable<Member>;
}

@Injectable({ providedIn: 'root' })
export class HttpMembersApi implements MembersApi {
  private readonly http = inject(HttpClient);
  private readonly url = `${environment.apiUrl}/members`;

  list(): Observable<Member[]> {
    return this.http.get<Member[]>(this.url);
  }

  get(id: number): Observable<Member> {
    return this.http.get<Member>(`${this.url}/${id}`);
  }

  create(request: MemberRequest): Observable<Member> {
    return this.http.post<Member>(this.url, request);
  }

  update(id: number, request: MemberRequest): Observable<Member> {
    return this.http.put<Member>(`${this.url}/${id}`, request);
  }
}

export const MEMBERS_API = new InjectionToken<MembersApi>('MEMBERS_API', {
  providedIn: 'root',
  factory: () => inject(HttpMembersApi),
});
