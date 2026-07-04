import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { environment } from '../../../environments/environment.development';

export interface AlertSummary {
  loanRequests: number;
  overdueReturns: number;
  extensionRequests: number;
  equipmentIssues: number;
  infoCount: number;
  alertCount: number;
}

export interface NotificationDto {
  loanId: number;
  loanStatus: string;
  notificationId: number;
  notificationDate: string | number[];
  message: string;
  status: string;
  type: string;
  userName: string;
  equipmentLabel: string;
}

export interface Page<T> {
  content: T[];
  totalPages: number;
  totalElements: number;
  number: number; // index de page (0-based)
  size: number;   // taille demandée
}

@Injectable({ providedIn: 'root' })
export class DashboardNotificationService {
  private readonly baseUrlNotifications = `${environment.apiUrl}/notifications`;
  private readonly baseUrlLoan = `${environment.apiUrl}/loans`;

  constructor(private readonly http: HttpClient) {}

  /** Synthèse des alertes pour le dashboard */
  getSummary(): Observable<AlertSummary> {
    return this.http.get<AlertSummary>(
      `${this.baseUrlNotifications}/summary`
    );
  }

  /**
   * Récupère une page d’alertes/notifications non filtrées,
   * uniquement par mode “global” ou non.
   * @param global true → toutes (admin/manager), false → que celles de l’utilisateur
   * @param page   index de page (0-based)
   * @param size   nombre d’éléments par page
   */
  getAlertsPage(
    global: boolean,
    page: number,
    size: number
  ): Observable<Page<NotificationDto>> {
    let params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());
    if (global) {
      params = params.set('global', 'true');
    }
    return this.http.get<Page<NotificationDto>>(
      `${this.baseUrlNotifications}/alerts`,
      { params }
    );
  }

  /**
   * Récupère une page d’alertes/notifications filtrées par type et statut,
   * et selon le mode global/user.
   *
   * @param params.global    true → toutes (admin/manager), false → que celles de l’utilisateur
   * @param params.type      (optionnel) filtre sur un seul type (ex. "ACTION")
   * @param params.statuses  (optionnel) liste de statuts ["NEW","LU", etc.]
   * @param params.page      index de page (0-based)
   * @param params.size      nombre d’éléments par page
   */
  getAlertsPageFiltered(params: {
    global: boolean;
    type?: string;
    statuses?: string[];
    page: number;
    size: number;
  }): Observable<Page<NotificationDto>> {
    let httpParams = new HttpParams()
      .set('global', params.global.toString())
      .set('page', params.page.toString())
      .set('size', params.size.toString());

    if (params.type) {
      httpParams = httpParams.set('type', params.type);
    }
    if (params.statuses && params.statuses.length) {
      httpParams = httpParams.set('statuses', params.statuses.join(','));
    }

    return this.http.get<Page<NotificationDto>>(
      `${this.baseUrlNotifications}/alerts`,
      { params: httpParams }
    );
  }

  /**
   * Récupère **toutes** les alertes (sans pagination) pour calculer les compteurs.
   * Internement on demande une page très grande (9999) et on extrait `content`.
   */
  getAlertsAll(global: boolean): Observable<NotificationDto[]> {
    return this.getAlertsPage(global, 0, 9999).pipe(
      map(page => page.content)
    );
  }

  /** Récupère les notifications de l’utilisateur courant (non paginé) */
  getMyNotifications(): Observable<NotificationDto[]> {
    return this.http.get<NotificationDto[]>(
      `${this.baseUrlNotifications}/me`
    );
  }

  /** Marquer une notification comme lue */
  markAsRead(notificationId: number): Observable<void> {
    return this.http.patch<void>(
      `${this.baseUrlNotifications}/${notificationId}/read`,
      {}
    );
  }

  /** Accepter une demande de prêt */
  acceptLoan(loanId: number): Observable<void> {
    return this.http.put<void>(
      `${this.baseUrlLoan}/${loanId}/approve`,
      {}
    );
  }

  /** Refuser une demande de prêt */
  rejectLoan(loanId: number, reason?: string): Observable<void> {
    let params = reason ? new HttpParams().set('reason', reason) : undefined;
    return this.http.put<void>(
      `${this.baseUrlLoan}/${loanId}/reject`,
      {},
      { params }
    );
  }
}
