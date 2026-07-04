import { Injectable } from '@angular/core';
import {
  CanActivate,
  ActivatedRouteSnapshot,
  RouterStateSnapshot,
  Router
} from '@angular/router';
import { AuthService } from '../../services/auth/auth.service';
import { NotificationService } from '../../services/notification/notification.service';

@Injectable({ providedIn: 'root' })
export class AuthGuard implements CanActivate {

  constructor(
    private readonly auth: AuthService,
    private readonly notif: NotificationService,
    private readonly router: Router
  ) {}

  canActivate(
    route: ActivatedRouteSnapshot,
    state: RouterStateSnapshot
  ): boolean {
    // test synchrone sur la présence + validité du token
    if (!this.auth.isAuthenticated()) {
      this.notif.error(
        'Vous devez être connecté pour accéder à cette page.',
        'Accès refusé'
      );
      this.router.navigate(['/connexion']);
      return false;
    }
    return true;
  }
}
