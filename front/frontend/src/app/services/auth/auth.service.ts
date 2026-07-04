import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import {
  BehaviorSubject,
  Observable,
  of,
  throwError
} from 'rxjs';
import {
  tap,
  switchMap,
  catchError
} from 'rxjs/operators';
import { Router } from '@angular/router';
import { environment } from '../../../environments/environment.development';
import { CurrentUser } from '../../models/currentUser';
import { LoginResponse } from '../../models/login-response';
import { JwtService } from '../jwt/jwt.service';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly TOKEN_KEY = 'access_token';

  private currentUserSubject: BehaviorSubject<CurrentUser | null>;
  public currentUser$: Observable<CurrentUser | null>;

  constructor(
    private readonly http: HttpClient,
    private readonly router: Router,
    private readonly jwtService: JwtService
  ) {

    this.currentUserSubject = new BehaviorSubject<CurrentUser | null>(null);
    this.currentUser$       = this.currentUserSubject.asObservable();

    // 2) Si token présent et non expiré, rafraîchit le profil complet
    const token = localStorage.getItem(this.TOKEN_KEY);
    if (token && !this.jwtService.isTokenExpired()) {
      this.loadCurrentUser().subscribe({
        error: () => this.logout()
      });
    }
  }

  login(email: string, password: string): Observable<CurrentUser> {
    return this.http
      .post<LoginResponse>(
        `${environment.apiUrl}/auth/login`,
        { email, password }
      )
      .pipe(
        tap(res => localStorage.setItem(this.TOKEN_KEY, res.accessToken)),
        tap(() => this.currentUserSubject.next(this.buildUserFromToken())),
        switchMap(() => this.loadCurrentUser()!),
        catchError(() => throwError(() => new Error('Identifiants invalides')))
      );
  }

  signup(payload: any): Observable<CurrentUser> {
    return this.http
      .post<LoginResponse>(
        `${environment.apiUrl}/auth/register`,
        payload
      )
      .pipe(
        tap(res => localStorage.setItem(this.TOKEN_KEY, res.accessToken)),
        tap(() => this.currentUserSubject.next(this.buildUserFromToken())),
        switchMap(() => this.loadCurrentUser()!),
        catchError(() => throwError(() => new Error('Erreur lors de l’inscription')))
      );
  }

  loadCurrentUser(): Observable<CurrentUser> {
    const token = localStorage.getItem(this.TOKEN_KEY);
    if (!token || this.jwtService.isTokenExpired()) {
      // En cas d’absence ou d’expiration, on remet l’utilisateur minimal
      this.currentUserSubject.next(this.buildUserFromToken());
      return of(this.buildUserFromToken());
    }
    return this.http
      .get<CurrentUser>(`${environment.apiUrl}/auth/me`)
      .pipe(
        tap(user => this.currentUserSubject.next(user)),
        catchError(err => {
          this.currentUserSubject.next(this.buildUserFromToken());
          return throwError(() => err);
        })
      );
  }

  logout(): void {
    localStorage.removeItem(this.TOKEN_KEY);
    this.currentUserSubject.next(null);
    this.router.navigate(['/connexion']);
  }

  isAuthenticated(): boolean {
    const token = localStorage.getItem(this.TOKEN_KEY);
    return !!token && !this.jwtService.isTokenExpired();
  }

  /** Construit toujours un CurrentUser valide, même si le token manque ou est expiré */
  private buildUserFromToken(): CurrentUser {
    const decoded = this.jwtService.getDecodedToken();
    const id = decoded?.sub != null ? Number(decoded.sub) : 0;
    return {
      id,
      firstName: '',
      lastName: '',
      fullName: '',
      roleLabel: '',
      roleLevel: 0
    };
  }
}
