import { Component, inject } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { RouterLink } from '@angular/router';
import { catchError, of } from 'rxjs';
import { STALLS_API } from '../../core/api/stalls-api';

@Component({
  selector: 'app-stall-list',
  imports: [RouterLink],
  templateUrl: './stall-list.html',
})
export class StallList {
  protected readonly stalls = toSignal(
    inject(STALLS_API)
      .list()
      .pipe(catchError(() => of([]))),
    { initialValue: [] },
  );
}
