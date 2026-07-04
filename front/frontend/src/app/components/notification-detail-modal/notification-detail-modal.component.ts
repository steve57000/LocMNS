import {
  Component,
  Input,
  Output,
  EventEmitter,
  OnInit,
  OnChanges,
  OnDestroy,
  SimpleChanges
} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import {
  DashboardNotificationService,
  NotificationDto
} from '../../services/dashboardNotification/dashboard-notification.service';

@Component({
  selector: 'app-notification-detail-modal',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './notification-detail-modal.component.html',
  styleUrls: ['./notification-detail-modal.component.scss']
})
export class NotificationDetailModalComponent implements OnInit, OnChanges, OnDestroy {
  @Input() title = 'Détails des alertes & notifications';
  @Input() showFilters = true;
  @Input() filter: { type?: string; statuses?: string[] } = {};
  @Input() global = false;
  @Output() close = new EventEmitter<void>();

  currentPage = 0;
  pageSize = 10;
  totalPages = 1;
  pageSizeOptions = [10, 20, 50];

  private rawNotifications: NotificationDto[] = [];
  displayedNotifications: NotificationDto[] = [];

  selectedNotification: NotificationDto | null = null;
  showDetail = false;

  filterBorrower = '';
  filterManagers = '';
  filterEquipment = '';
  filterText = '';
  filterType = '';
  filterStatus = '';

  sort: { field: keyof NotificationDto | 'borrower' | 'managers'; dir: 1 | -1 } = {
    field: 'notificationDate',
    dir: -1
  };

  notificationTypes = ['INFO', 'ALERTE', 'ACTION', 'RETARD', 'PROLONGATION', 'PANNE'];
  notificationStatuses = ['ENVOYÉ', 'NON LU', 'LU', 'NEW'];

  constructor(private notifSvc: DashboardNotificationService) {}

  ngOnInit(): void {
    document.body.style.overflow = 'hidden';
    this.loadAllNotifications();
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['filter'] || changes['global']) {
      this.currentPage = 0;
      this.loadAllNotifications();
    }
  }

  ngOnDestroy(): void {
    document.body.style.overflow = '';
  }

  onClose(): void {
    this.close.emit();
  }

  openDetail(n: NotificationDto): void {
    this.selectedNotification = n;
    this.showDetail = true;
    if (['NEW'].includes(n.status.toUpperCase())) {
      this.notifSvc.markAsRead(n.notificationId).subscribe(() => {
        n.status = 'LU';
        this.applyLocalFilterAndSort();
      });
    }
  }

  onMarkRead(n: NotificationDto): void {
    this.notifSvc.markAsRead(n.notificationId).subscribe(() => {
      n.status = 'LU';
      this.applyLocalFilterAndSort();
    });
  }

  onAccept(n: NotificationDto): void {
    this.notifSvc.acceptLoan(n.loanId).subscribe(() => {
      n.status = 'ACCEPTÉ';
      this.applyLocalFilterAndSort();
      this.showDetail = false;
    });
  }

  onReject(n: NotificationDto): void {
    this.notifSvc.rejectLoan(n.loanId).subscribe(() => {
      n.status = 'REFUSÉ';
      this.applyLocalFilterAndSort();
      this.showDetail = false;
    });
  }

  onPageSizeChange(size: number): void {
    this.pageSize = size;
    this.currentPage = 0;
    this.applyLocalFilterAndSort();
  }

  prevPage(): void {
    if (this.currentPage > 0) {
      this.currentPage--;
      this.applyLocalFilterAndSort();
    }
  }

  nextPage(): void {
    if (this.currentPage + 1 < this.totalPages) {
      this.currentPage++;
      this.applyLocalFilterAndSort();
    }
  }

  firstPage(): void {
    if (this.currentPage > 0) {
      this.currentPage = 0;
      this.applyLocalFilterAndSort();
    }
  }

  lastPage(): void {
    if (this.currentPage < this.totalPages - 1) {
      this.currentPage = this.totalPages - 1;
      this.applyLocalFilterAndSort();
    }
  }

  goToPage(page: number): void {
    if (page !== this.currentPage && page >= 0 && page < this.totalPages) {
      this.currentPage = page;
      this.applyLocalFilterAndSort();
    }
  }

  /** Retourne un tableau mixte de numéros de page et de '...' */
  pagesToShow(): (number | '...')[] {
    const total = this.totalPages;
    const current = this.currentPage;
    const pages: (number | '...')[] = [];

    if (total <= 7) {
      for (let i = 0; i < total; i++) pages.push(i);
      return pages;
    }

    pages.push(0);
    let start = Math.max(1, current - 1);
    let end = Math.min(total - 2, current + 1);

    if (start > 1) pages.push('...');
    for (let i = start; i <= end; i++) pages.push(i);
    if (end < total - 2) pages.push('...');
    pages.push(total - 1);

    return pages;
  }

  sortBy(field: keyof NotificationDto | 'borrower' | 'managers'): void {
    if (this.sort.field === field) {
      this.sort.dir = this.sort.dir === 1 ? -1 : 1;
    } else {
      this.sort.field = field;
      this.sort.dir = 1;
    }
    this.applyLocalFilterAndSort();
  }

  applyFilter(): void {
    this.applyLocalFilterAndSort();
  }

  /** Renvoie true si au moins un filtre est actif */
  hasFilters(): boolean {
    return !!(
      this.filterText ||
      this.filterType ||
      this.filterStatus ||
      this.filterBorrower ||
      this.filterManagers ||
      this.filterEquipment
    );
  }

  /** Charge toutes les notifications (sans pagination serveur) */
  private loadAllNotifications(): void {
    this.notifSvc.getAlertsAll(this.global).subscribe((all: NotificationDto[]) => {
      this.rawNotifications = all;
      this.applyLocalFilterAndSort();
    });
  }

  /** Applique filtres, tri et pagination côté client */
  private applyLocalFilterAndSort(): void {
    let list = [...this.rawNotifications];

    // filtres "globaux" passés en @Input()
    if (this.filter.type) {
      list = list.filter(n => n.type === this.filter.type);
    }
    if (this.filter.statuses) {
      list = list.filter(n => this.filter.statuses!.includes(n.status));
    }

    // filtres par colonne
    const text = this.filterText.trim().toLowerCase();
    if (text) {
      list = list.filter(n => this.matchesText(n, text));
    }
    if (this.filterType) {
      list = list.filter(n => n.type === this.filterType);
    }
    if (this.filterStatus) {
      list = list.filter(n => n.status === this.filterStatus);
    }
    if (this.filterBorrower) {
      list = list.filter(n =>
        this.getBorrower(n).toLowerCase().includes(this.filterBorrower.toLowerCase())
      );
    }
    if (this.filterManagers) {
      list = list.filter(n =>
        this.getManagers(n).toLowerCase().includes(this.filterManagers.toLowerCase())
      );
    }
    if (this.filterEquipment) {
      list = list.filter(n =>
        (n.equipmentLabel || '').toLowerCase().includes(this.filterEquipment.toLowerCase())
      );
    }

    // tri
    list.sort((a, b) => {
      let aVal: any, bVal: any;
      switch (this.sort.field) {
        case 'notificationDate':
          aVal = this.toDate(a.notificationDate).getTime();
          bVal = this.toDate(b.notificationDate).getTime();
          break;
        case 'borrower':
          aVal = this.getBorrower(a).toLowerCase();
          bVal = this.getBorrower(b).toLowerCase();
          break;
        case 'managers':
          aVal = this.getManagers(a).toLowerCase();
          bVal = this.getManagers(b).toLowerCase();
          break;
        default:
          aVal = (a[this.sort.field as keyof NotificationDto] || '').toString().toLowerCase();
          bVal = (b[this.sort.field as keyof NotificationDto] || '').toString().toLowerCase();
      }
      if (aVal > bVal) return this.sort.dir;
      if (aVal < bVal) return -this.sort.dir;
      return 0;
    });

    // pagination client-side
    this.totalPages = Math.max(1, Math.ceil(list.length / this.pageSize));
    if (this.currentPage >= this.totalPages) {
      this.currentPage = 0;
    }

    const start = this.currentPage * this.pageSize;
    const end = start + this.pageSize;
    this.displayedNotifications = list.slice(start, end);
  }

  private matchesText(n: NotificationDto, text: string): boolean {
    const dateStr = this.toDate(n.notificationDate).toString().toLowerCase();
    return [
      dateStr,
      n.message,
      n.type,
      n.status,
      this.getBorrower(n),
      this.getManagers(n),
      n.equipmentLabel || ''
    ].some(field => field?.toLowerCase().includes(text));
  }

  getBorrower(n: NotificationDto): string {
    return n.userName?.split(',')[0].trim() ?? '';
  }

  getManagers(n: NotificationDto): string {
    const parts = n.userName?.split(',').map(s => s.trim()) || [];
    return parts.length > 1 ? parts.slice(1).join(', ') : '';
  }

  public toDate(value: string | number[] | any): Date {
    // 1) Si c'est un tableau [année, moisIndex, jour, heure, minute, seconde, ms]
    if (Array.isArray(value)) {
      const [year, monthIndex, day, hour = 0, minute = 0, second = 0, ms = 0] = value;
      return new Date(year, monthIndex, day, hour, minute, second, ms);
    }

    // 2) Si c'est une chaîne de caractères, on retire le suffixe "[...]"
    if (typeof value === 'string') {
      const str = value.replace(/\[.*\]$/, '');
      return new Date(str);
    }

    // 3) Si c'est un nombre, on suppose un timestamp UNIX (secondes) si < 1e12
    if (typeof value === 'number') {
      // valeur en secondes → multiplier par 1000 pour millisecondes
      if (value < 1e12) {
        return new Date(value * 1000);
      }
      // sinon, c'est déjà des millisecondes
      return new Date(value);
    }

    // 4) Pour tout autre type (Date, etc.), new Date() directement
    return new Date(value);
  }
}
