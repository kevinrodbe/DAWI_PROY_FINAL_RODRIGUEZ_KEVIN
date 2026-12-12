import { Component, inject } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { RouterLink } from '@angular/router';
import { catchError, of } from 'rxjs';
import { MEMBERS_API } from '../../core/api/members-api';

@Component({
  selector: 'app-member-list',
  imports: [RouterLink],
  templateUrl: './member-list.html',
})
export class MemberList {
  protected readonly members = toSignal(
    inject(MEMBERS_API)
      .list()
      .pipe(catchError(() => of([]))),
    { initialValue: [] },
  );
}
