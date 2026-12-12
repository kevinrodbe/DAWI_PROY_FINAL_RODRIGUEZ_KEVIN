import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { catchError, throwError } from 'rxjs';
import { NOTIFIER } from '../notifications/notifier';

const UNREACHABLE_MESSAGE = 'No se pudo conectar con el servidor';

export const apiErrorInterceptor: HttpInterceptorFn = (request, next) => {
  const notifier = inject(NOTIFIER);
  return next(request).pipe(
    catchError((error: HttpErrorResponse) => {
      notifier.error(error.error?.message ?? UNREACHABLE_MESSAGE);
      return throwError(() => error);
    }),
  );
};
