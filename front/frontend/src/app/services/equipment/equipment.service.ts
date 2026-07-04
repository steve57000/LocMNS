import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { EquipmentDto } from '../../models/equipment';
import { environment } from '../../../environments/environment.development';
import { ModelSpec } from '../../models/model-spec';

@Injectable({ providedIn: 'root' })
export class EquipmentService {
  private readonly baseUrl = `${environment.apiUrl}/equipements`;

  constructor(private readonly http: HttpClient) {}

  /** 1) GET /equipements → tous les équipements (sans filtre) */
  getAll(): Observable<EquipmentDto[]> {
    return this.http.get<EquipmentDto[]>(this.baseUrl);
  }

  /**
   * 2) GET /equipements/available-now
   *    → disponibilités à l'instant T (statusIssue==null + pas de prêt bloquant)
   */
  getAvailableNow(): Observable<EquipmentDto[]> {
    return this.http.get<EquipmentDto[]>(`${this.baseUrl}/available-now`);
  }

  /**
   * 3) GET /equipements/available-by-date?start=…&end=…
   *    → équipements dont statusIssue==null (on ignore les prêts futurs)
   */
  getAvailableByDate(start?: string, end?: string): Observable<EquipmentDto[]> {
    let params = new HttpParams();
    if (start) params = params.set('start', start);
    if (end)   params = params.set('end',   end);
    return this.http.get<EquipmentDto[]>(`${this.baseUrl}/available-by-date`, { params });
  }

  /** Récupère un équipement par son ID. (GET /equipements/{id}) */
  getById(id: number): Observable<EquipmentDto> {
    return this.http.get<EquipmentDto>(`${this.baseUrl}/${id}`);
  }

  /** Spécifications du modèle lié à l’équipement. */
  getModelSpecs(equipmentModelId: number): Observable<ModelSpec[]> {
    return this.http.get<ModelSpec[]>(`${environment.apiUrl}/models/${equipmentModelId}/specs`);
  }
}
