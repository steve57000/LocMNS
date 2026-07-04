import {Loan, LoanStatus} from '../../models/loan';
import {Observable} from 'rxjs';
import {HttpClient, HttpParams} from '@angular/common/http';
import {environment} from '../../../environments/environment';
import {LoanRequestDto} from '../../models/loan-request.dto';
import {Injectable} from '@angular/core';

@Injectable({ providedIn: 'root' })
export class LoanService {
  private base = `${environment.apiUrl}/loans`;
  private readonly baseUrlEquipments = `${environment.apiUrl}/equipments`;

  constructor(private http: HttpClient) {}

  // Créer une demande
  requestLoan(dto: LoanRequestDto): Observable<Loan> {
    return this.http.post<Loan>(this.base, dto);
  }

  // Lister toutes / filtrer par statut
  listLoans(status?: LoanStatus): Observable<Loan[]> {
    let params = new HttpParams();
    if (status) { params = params.set('status', status); }
    return this.http.get<Loan[]>(this.base, { params });
  }

  // Récupérer un prêt
  getLoan(id: number): Observable<Loan> {
    return this.http.get<Loan>(`${this.base}/${id}`);
  }

  // Valider
  approveLoan(id: number): Observable<Loan> {
    return this.http.put<Loan>(`${this.base}/${id}/approve`, {});
  }

  // Refuser
  rejectLoan(id: number): Observable<Loan> {
    return this.http.put<Loan>(`${this.base}/${id}/reject`, {});
  }

  // Mettre à jour (ex : pour marquer en ONGOING ou COMPLETED)
  updateLoan(id: number, payload: Partial<Loan>): Observable<Loan> {
    return this.http.put<Loan>(`${this.base}/${id}`, payload);
  }

  /**
   * Récupère, pour tous les équipements, la liste des dates indisponibles (YYYY-MM-DD).
   * Renvoie un objet { [equipmentId: number]: string[] }.
   */
  getAllUnavailableDates(): Observable<{ [equipmentId: number]: string[] }> {
    return this.http.get<{ [equipmentId: number]: string[] }>(
      `${this.baseUrlEquipments}/unavailable-dates`
    );
  }

  /**
   * Récupère la liste des jours indisponibles “YYYY-MM-DD”
   * pour un équipement donné.
   */
  getUnavailableDatesForOne(equipmentId: number): Observable<string[]> {
    return this.http.get<string[]>(
      `${environment.apiUrl}/equipments/${equipmentId}/unavailable-dates`
    );
  }
}
