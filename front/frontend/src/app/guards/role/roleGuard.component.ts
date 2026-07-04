import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, RouterStateSnapshot, Router } from '@angular/router';
import { Observable } from 'rxjs';
import { AuthService } from '../../services/auth/auth.service';
import { map, take } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class RoleGuard implements CanActivate {

  constructor(private readonly authService: AuthService, private readonly router: Router) { }

  canActivate(
    route: ActivatedRouteSnapshot,
    state: RouterStateSnapshot
  ): Observable<boolean> {
    const requiredRoleLevel = route.data['requiredRoleLevel'] as number;

    return this.authService.currentUser$.pipe(
      take(1),
      map(user => {
        if (user && (user.roleLevel !== undefined) && user.roleLevel >= requiredRoleLevel) {
          // L'utilisateur a un niveau de rôle suffisant
          return true;
        }
        // Sinon, rediriger vers accueil
        this.router.navigate(['/accueil']);
        return false;
      })
    );
  }
}
