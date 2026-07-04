import { Injectable, Injector } from '@angular/core';
import {
  HttpInterceptor,
  HttpRequest,
  HttpHandler,
  HttpEvent,
  HTTP_INTERCEPTORS,
  HttpErrorResponse
} from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { NotificationService } from '../services/notification/notification.service';
import { JwtService } from '../services/jwt/jwt.service';
import { Router } from '@angular/router';
import {AuthService} from '../services/auth/auth.service';

@Injectable()
export class AuthInterceptor implements HttpInterceptor {
  constructor(
    private injector: Injector,
    private jwtService: JwtService,
    private notification: NotificationService,
    private router: Router
  ) {}

  intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    // Récupère le token brut
    const raw = localStorage.getItem('access_token') || '';
    const token = raw.startsWith('Bearer ') ? raw.slice(7) : raw;

    // Vérifie si c'est un appel d'authentification
    const isAuthCall = req.url.endsWith('/auth/login') || req.url.endsWith('/auth/register');

    // Si le token est expiré et qu'on n'est pas en train de s'authentifier
    if (token && !isAuthCall && this.jwtService.isTokenExpired()) {
      this.notification.error(
        'Votre session a expiré, veuillez vous reconnecter.',
        'Session expirée'
      );
      // Récupération lazy de AuthService pour éviter la DI circulaire
      const authService = this.injector.get(AuthService);
      authService.logout();
      this.router.navigate(['/connexion']);
      return throwError(() => new Error('Session expirée'));
    }

    // Ajoute l'entête Authorization si on a un token
    const authReq = token
      ? req.clone({ setHeaders: { Authorization: `Bearer ${token}` } })
      : req;

    return next.handle(authReq).pipe(
      catchError((err: HttpErrorResponse) => {
        // Gestion des 401 non liées à la connexion
        if (err.status === 401 && !isAuthCall) {
          this.notification.error(
            'Votre session a expiré, veuillez vous reconnecter.',
            'Session expirée'
          );
          const authService = this.injector.get(AuthService);
          authService.logout();
          this.router.navigate(['/connexion']);
        }
        return throwError(() => err);
      })
    );
  }
}

export const HTTP_INTERCEPTOR_PROVIDER = {
  provide: HTTP_INTERCEPTORS,
  useClass: AuthInterceptor,
  multi: true
};
