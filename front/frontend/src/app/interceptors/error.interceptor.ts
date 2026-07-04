import { Injectable } from '@angular/core';
import {
  HttpInterceptor, HttpRequest, HttpHandler,
  HttpEvent, HTTP_INTERCEPTORS, HttpErrorResponse
} from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { NotificationService } from '../services/notification/notification.service';

@Injectable()
export class ErrorInterceptor implements HttpInterceptor {
  constructor(private notification: NotificationService) {}

  intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    return next.handle(req).pipe(
      catchError((err: HttpErrorResponse) => {
        if (![401].includes(err.status)) {
          // Toast générique selon le code
          if (err.status === 403) {
            this.notification.error('Accès refusé.', 'Erreur 403');
          } else if (err.status === 404) {
            this.notification.error('Ressource non trouvée.', 'Erreur 404');
          } else if (err.status >= 500) {
            this.notification.error('Erreur serveur, réessayez plus tard.', `Erreur ${err.status}`);
          } else {
            this.notification.error(err.message || 'Une erreur est survenue.', `Erreur ${err.status}`);
          }
        }
        return throwError(() => err);
      })
    );
  }
}

export const ERROR_INTERCEPTOR_PROVIDER = {
  provide: HTTP_INTERCEPTORS,
  useClass: ErrorInterceptor,
  multi: true
};
