import { Component, OnInit } from '@angular/core';
import { NgIf, NgForOf } from '@angular/common';
import { IconComponent } from '../../components/icon/icon.component';
import { DashboardConfigService, DashboardCard } from '../../services/dashboard-config/dashboard-config.service';
import { DashboardNotificationService, NotificationDto } from '../../services/dashboardNotification/dashboard-notification.service';
import { NotificationDetailModalComponent } from '../../components/notification-detail-modal/notification-detail-modal.component';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [
    NgIf,
    NgForOf,
    IconComponent,
    NotificationDetailModalComponent
  ],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent implements OnInit {
  cards: DashboardCard[] = [];
  /** Nombres new "ACTION", "RETARD", "PROLONGATION", "PANNE", "INFO", "ALERTE" */
  newLoanRequests = 0;
  newOverdueReturns = 0;
  newExtensionRequests = 0;
  newEquipmentIssues = 0;
  newInfoNotifications = 0;
  newAlertNotifications = 0;

  /** Pour la modale */
  showAlerts = false;
  modalTitle = '';
  modalShowFilters = true;
  modalFilter: { type?: string; statuses?: string[] } = {};
  modalGlobal = false;

  constructor(
    private configSvc: DashboardConfigService,
    private notifSvc: DashboardNotificationService,
  ) {}

  ngOnInit(): void {
    this.cards = this.configSvc.getConfigForCurrentUser().cards;

    // Charger toutes les alertes pour compter les NEW
    this.notifSvc.getAlertsAll(true).subscribe((all: NotificationDto[]) => {
      this.newLoanRequests      = all.filter(n => n.type === 'ACTION'       && n.status === 'NEW').length;
      this.newOverdueReturns    = all.filter(n => n.type === 'RETARD'       && n.status === 'NEW').length;
      this.newExtensionRequests = all.filter(n => n.type === 'PROLONGATION' && n.status === 'NEW').length;
      this.newEquipmentIssues   = all.filter(n => n.type === 'PANNE'        && n.status === 'NEW').length;
      this.newInfoNotifications = all.filter(n => n.type === 'INFO'         && n.status === 'NEW').length;
      this.newAlertNotifications= all.filter(n => n.type === 'ALERTE'       && n.status === 'NEW').length;
    });
  }

  /** Ouvre la modale avec filtres + mode global */
  openAlertsModal(
    filter: { type?: string; statuses?: string[] } = {},
    showFilters = true,
    title = 'Détails des alertes & notifications',
    global = false
  ): void {
    this.modalTitle       = title;
    this.modalShowFilters = showFilters;
    this.modalFilter      = filter;
    this.modalGlobal      = global;
    this.showAlerts       = true;
  }

  onLoanRequestsClick(e: MouseEvent): void {
    e.stopPropagation();
    this.openAlertsModal(
      { type: 'ACTION', statuses: ['NEW'] },
      false,
      'Nouvelles demandes d’emprunt',
      true
    );
  }

  onOverdueReturnsClick(e: MouseEvent): void {
    e.stopPropagation();
    this.openAlertsModal(
      { type: 'RETARD', statuses: ['NEW'] },
      false,
      'Retours en retard',
      true
    );
  }

  onExtensionRequestsClick(e: MouseEvent): void {
    e.stopPropagation();
    this.openAlertsModal(
      { type: 'PROLONGATION', statuses: ['NEW'] },
      false,
      'Demandes de prolongation',
      true
    );
  }

  onEquipmentIssuesClick(e: MouseEvent): void {
    e.stopPropagation();
    this.openAlertsModal(
      { type: 'PANNE', statuses: ['NEW'] },
      false,
      'Signalements de panne',
      true
    );
  }

  onInfoNotificationsClick(e: MouseEvent): void {
    e.stopPropagation();
    this.openAlertsModal(
      { type: 'INFO', statuses: ['NEW'] },
      false,
      'Notifications d’information',
      true
    );
  }

  onAlertNotificationsClick(e: MouseEvent): void {
    e.stopPropagation();
    this.openAlertsModal(
      { type: 'ALERTE', statuses: ['NEW'] },
      false,
      'Autres alertes',
      true
    );
  }

  onViewAllClick(e: MouseEvent): void {
    e.stopPropagation();
    this.openAlertsModal(
      {},
      true,
      'Détails des alertes & notifications',
      true
    );
  }

  closeModal(): void {
    this.showAlerts = false;
  }
}
