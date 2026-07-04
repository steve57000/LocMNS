import { Injectable } from '@angular/core';
import { AuthService } from '../auth/auth.service';
import { CurrentUser } from '../../models/currentUser';

/**
 * Type de carte pour le dashboard
 */
export interface DashboardCard {
  icon: string;
  label: string;
  type: 'alerts' | 'history' | 'borrowed' | 'reservations' | 'users' | 'assets';
  defaultText?: string;
}

@Injectable({ providedIn: 'root' })
export class DashboardConfigService {
  private currentUser: CurrentUser | null = null;

  constructor(private readonly authService: AuthService) {
    // Écoute des changements d'utilisateur pour obtenir le roleLevel
    this.authService.currentUser$.subscribe(user => this.currentUser = user);
  }

  /**
   * Renvoie la configuration des cartes selon le niveau de rôle de l'utilisateur courant
   */
  getConfigForCurrentUser(): { cards: DashboardCard[] } {
    const level = this.currentUser?.roleLevel ?? 0;

    if (level >= 3) {
      // ADMIN ou MANAGER
      return {
        cards: [
          { icon: 'avertissement.svg', label: 'Alertes et notifications', type: 'alerts' },
          { icon: 'historique.svg',     label: 'Historique des emprunts',     type: 'history',      defaultText: 'À venir...' },
          { icon: 'emprunter.svg',      label: 'Équipements en cours',         type: 'borrowed',     defaultText: 'À venir...' },
          { icon: 'reservation.svg',    label: 'Prochaines réservations',      type: 'reservations', defaultText: 'À venir...' },
          { icon: 'gestion-user.svg',   label: 'Gestion des utilisateurs',     type: 'users',        defaultText: 'À venir...' },
          { icon: 'gestion-parc.svg',   label: 'Gestion du parc',              type: 'assets',       defaultText: 'À venir...' }
        ]
      };
    }

    // UTILISATEUR STANDARD
    return {
      cards: [
        { icon: 'avertissement.svg',  label: 'Mes alertes',             type: 'alerts' },
        { icon: 'historique.svg',     label: 'Mon historique',          type: 'history',      defaultText: 'À venir...' },
        { icon: 'emprunter.svg',      label: 'Mes emprunts en cours',   type: 'borrowed',     defaultText: 'À venir...' },
        { icon: 'reservation.svg',    label: 'Mes réservations',        type: 'reservations', defaultText: 'À venir...' }
      ]
    };
  }
}
