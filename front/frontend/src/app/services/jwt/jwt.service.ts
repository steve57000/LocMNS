import { Injectable } from '@angular/core';
import { jwtDecode } from 'jwt-decode';
import { JwtPayload } from '../../models/jwt-payload';

@Injectable({ providedIn: 'root' })
export class JwtService {
  private readonly TOKEN_KEY = 'access_token';

  constructor() {}

  /**
   * Récupère et nettoie le token stocké (sans préfixe "Bearer ").
   */
  private getRawToken(): string | null {
    const raw = localStorage.getItem(this.TOKEN_KEY);
    return raw ? raw.replace(/^Bearer\s+/i, '') : null;
  }

  /**
   * Décode le JWT et retourne son payload typé, ou null si invalide.
   */
  public getDecodedToken(): JwtPayload | null {
    const token = this.getRawToken();
    if (!token) {
      return null;
    }
    try {
      return jwtDecode<JwtPayload>(token);
    } catch (error) {
      console.error('Invalid JWT:', token, error);
      return null;
    }
  }

  /**
   * Extrait l'ID utilisateur depuis le claim `sub`.
   */
  public getUserId(): number | null {
    const decoded = this.getDecodedToken();
    return decoded?.sub != null ? +decoded.sub : null;
  }

  /**
   * Vérifie si le token est expiré (ou absent) en comparant `exp` avec le timestamp courant.
   */
  public isTokenExpired(): boolean {
    const decoded = this.getDecodedToken();
    if (!decoded) {
      return true;
    }
    return decoded.exp * 1000 < Date.now();
  }
}
