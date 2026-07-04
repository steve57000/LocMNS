import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment.development';
import { User } from '../../models/user';

@Injectable({
  providedIn: 'root'
})
export class UserService {
  private readonly baseUrl = `${environment.apiUrl}/users`;

  constructor(private readonly http: HttpClient) {}

  /** Récupère la liste de tous les utilisateurs (admin) */
  listAll(): Observable<User[]> {
    return this.http.get<User[]>(this.baseUrl);
  }

  /** Récupère un utilisateur par son ID */
  getById(id: number): Observable<User> {
    return this.http.get<User>(`${this.baseUrl}/${id}`);
  }

  /** Crée un nouvel utilisateur */
  create(user: Partial<User>): Observable<User> {
    return this.http.post<User>(this.baseUrl, user);
  }

  /** Met à jour un utilisateur existant */
  update(id: number, user: Partial<User>): Observable<User> {
    return this.http.put<User>(`${this.baseUrl}/${id}`, user);
  }

  /** Supprime un utilisateur */
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }

  /**
   * Facultatif : recherche d’un utilisateur par email
   */
  findByEmail(email: string): Observable<User[]> {
    return this.http.get<User[]>(
      `${this.baseUrl}?email=${encodeURIComponent(email)}`
    );
  }
}
