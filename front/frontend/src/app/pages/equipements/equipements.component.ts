import {
  Component,
  ElementRef,
  inject,
  OnInit,
  ViewChild
} from '@angular/core';
import { FocusTrap, FocusTrapFactory } from '@angular/cdk/a11y';
import { EquipmentService } from '../../services/equipment/equipment.service';
import { LoanService } from '../../services/loan/loan.service';
import { NgForOf, NgIf, NgOptimizedImage } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatDatepickerModule, DateFilterFn } from '@angular/material/datepicker';
import { MatNativeDateModule, MAT_DATE_LOCALE, DateAdapter } from '@angular/material/core';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';

import { EquipmentDto } from '../../models/equipment';
import { CategoryGroup } from '../../models/categoryGroup';
import { ModelSpec } from '../../models/model-spec';
import { LoanRequestDto } from '../../models/loan-request.dto';
import { NotificationService } from '../../services/notification/notification.service';
import { EquipmentFilterComponent } from '../../components/equipment-filter/equipment-filter.component';

@Component({
  selector: 'app-equipements',
  standalone: true,
  imports: [
    FormsModule,
    NgIf,
    NgForOf,
    EquipmentFilterComponent,
    NgOptimizedImage,

    // Modules Material nécessaires à ce composant :
    MatDatepickerModule,
    MatFormFieldModule,
    MatInputModule,
    MatNativeDateModule,
    MatButtonModule,
    MatIconModule,
  ],
  templateUrl: './equipements.component.html',
  styleUrls: ['./equipements.component.scss'],
  providers: [
    // Pour afficher le datepicker en français :
    { provide: MAT_DATE_LOCALE, useValue: 'fr-FR' }
  ]
})
export class EquipementsComponent implements OnInit {
  @ViewChild('modalWrapper') modalWrapper!: ElementRef;
  private focusTrap!: FocusTrap;

  grouped: CategoryGroup[] = [];
  modalInfoOpen = false;
  modalOpen = false;
  selectedEquipment: EquipmentDto | null = null;
  selectedModelSpecs: ModelSpec[] = [];

  /**
   * On stocke date + heure séparément pour l’input Material
   */
  selectedRange = {
    dateStart: null as Date | null,
    timeStart: '',   // "HH:mm"
    dateEnd: null as Date | null,
    timeEnd: '',     // "HH:mm"
    reason: ''
  };

  notificationService = inject(NotificationService);

  /** Empêche toute date < aujourd’hui dans le datepicker */
  minDate: Date;

  /**
   * Pour chaque équipement, un Set des jours (YYYY-MM-DD) déjà réservés
   * → chargé une fois en ngOnInit via getAllUnavailableDates()
   */
  unavailableMap: Record<number, Set<string>> = {};

  /** Liste des jours déjà réservés pour l’équipement actif */
  dateUnavailable = new Set<string>();

  /** Contraintes pour l’input type="time" si date = aujourd’hui */
  minTimeStart = '';
  maxTimeStart = '23:59';
  minTimeEnd = '';
  maxTimeEnd = '23:59';

  constructor(
    private readonly equipmentService: EquipmentService,
    private readonly loanService: LoanService,
    private ftFactory: FocusTrapFactory,
    private dateAdapter: DateAdapter<Date>
  ) {
    // Interdit toute sélection antérieure au jour courant
    this.minDate = new Date();
    // On force le locale en français dans l’adapter Material
    this.dateAdapter.setLocale('fr-FR');
  }

  ngOnInit(): void {
    // 1) Charger la liste des équipements disponibles
    this.loadAvailableNow();

    // 2) Charger en une seule fois toutes les dates indisponibles
    this.loanService.getAllUnavailableDates().subscribe(mapping => {
      // mapping : { [equipmentId: number]: string[] }
      for (const [idStr, dateArray] of Object.entries(mapping)) {
        const id = Number(idStr);
        this.unavailableMap[id] = new Set(dateArray);
      }
    });

    // 3) Mettre à jour les min/max time
    this.updateTimeLimits();
  }

  private loadAvailableNow(): void {
    this.equipmentService
      .getAvailableNow()
      .subscribe(list => this.groupByCategory(list));
  }

  private updateTimeLimits(): void {
    const now = new Date();
    const hh = now.getHours().toString().padStart(2, '0');
    const mm = now.getMinutes().toString().padStart(2, '0');
    const hhmm = `${hh}:${mm}`;
    this.minTimeStart = hhmm;
    this.minTimeEnd = hhmm;
  }

  /**
   * Filtre pour interdire :
   * 1. les jours antérieurs à aujourd'hui
   * 2. les jours déjà bloqués (dateUnavailable)
   */
  dateFilter: DateFilterFn<Date | null> = (d: Date | null): boolean => {
    if (!d) return false;
    const today = new Date();
    // On compare YYYY-MM-DD (ignore l’heure)
    const dIso = d.toISOString().substring(0, 10);
    const todayIso = today.toISOString().substring(0, 10);
    if (dIso < todayIso) return false;
    if (this.dateUnavailable.has(dIso)) return false;
    return true;
  };

  /**
   * Pour surligner (ou griser) les jours indisponibles dans le calendrier.
   * Angular Material attend une fonction (date: Date) => string ; si on renvoie une classe CSS
   * pour les dates contenues dans dateUnavailable, le template appliquera cette classe.
   */
  dateClass = (d: Date): string => {
    const iso = d.toISOString().substring(0, 10);
    return this.dateUnavailable.has(iso) ? 'unavailable-day' : '';
  };

  private lockBodyScroll(): void {
    document.body.classList.add('modal-open');
  }

  private unlockBodyScroll(): void {
    document.body.classList.remove('modal-open');
  }

  private loadAvailableByDate(startIso?: string, endIso?: string): void {
    this.equipmentService
      .getAvailableByDate(startIso, endIso)
      .subscribe(list => this.groupByCategory(list));
  }

  private groupByCategory(list: EquipmentDto[]) {
    const map = new Map<number, CategoryGroup>();
    list.forEach(eq => {
      let grp = map.get(eq.categoryId);
      if (!grp) {
        grp = {
          categoryId: eq.categoryId,
          name: eq.categoryName,
          categoryIconUri: eq.categoryIconUri,
          equipments: []
        };
        map.set(eq.categoryId, grp);
      }
      grp.equipments.push(eq);
    });
    this.grouped = Array.from(map.values());
  }

  openInfo(eq: EquipmentDto): void {
    this.selectedEquipment = eq;
    this.equipmentService.getModelSpecs(eq.equipmentModelId)
      .subscribe(specs => {
        this.selectedModelSpecs = specs;
        this.modalInfoOpen = true;
        this.lockBodyScroll();
      });
  }

  closeInfo(): void {
    this.modalInfoOpen = false;
    this.selectedModelSpecs = [];
    this.selectedEquipment = null;
    this.unlockBodyScroll();
  }

  openModal(eq: EquipmentDto): void {
    this.selectedEquipment = eq;
    this.modalOpen = true;

    // Charger les dates déjà réservées pour cet équipement (par son id)
    // ATTENTION : ici, on appelle la nouvelle méthode du back qui renvoie directement
    // un tableau de chaînes “YYYY-MM-DD”. Exemple d’URL backend : GET /equipments/unavailable-dates
    this.loanService.getUnavailableDatesForOne(eq.equipmentId).subscribe((dates: string[]) => {
      this.dateUnavailable = new Set(dates);
    });

    this.updateTimeLimits();
    this.lockBodyScroll();
    setTimeout(() => {
      this.focusTrap = this.ftFactory.create(this.modalWrapper.nativeElement);
      this.focusTrap.focusInitialElement();
    });
  }

  closeModal(): void {
    this.modalOpen = false;
    this.selectedEquipment = null;
    this.selectedRange = {
      dateStart: null,
      timeStart: '',
      dateEnd: null,
      timeEnd: '',
      reason: ''
    };
    if (this.focusTrap) { this.focusTrap.destroy(); }
    this.unlockBodyScroll();
  }

  closeAll(): void {
    this.closeModal();
    this.closeInfo();
  }

  scrollLeft(list: HTMLElement): void {
    list.scrollBy({ left: -340, behavior: 'smooth' });
  }

  scrollRight(list: HTMLElement): void {
    list.scrollBy({ left: 340, behavior: 'smooth' });
  }

  /**
   * Transforme une chaîne "yyyy-MM-ddTHH:mm" (locale) en ISO UTC.
   */
  private toUtcIso(s: string): string {
    const tmp = new Date(s + ':00');
    return tmp.toISOString();
  }

  /**
   * Vérifie que la chaîne a le format "yyyy-MM-ddTHH:mm"
   */
  private isValidLocalDateTime(s: string): boolean {
    const pattern = /^\d{4}-\d{2}-\d{2}T\d{2}:\d{2}$/;
    return pattern.test(s);
  }

  /**
   * Reçoit l'événement de filtre (start/end)
   * → convertit local → UTC via toUtcIso.
   */
  onFilter(range: { start?: string; end?: string }) {
    if (range.start && !this.isValidLocalDateTime(range.start)) {
      window.alert('Format de date de début invalide. Utilisez "yyyy-MM-ddTHH:mm".');
      return;
    }
    if (range.end && !this.isValidLocalDateTime(range.end)) {
      window.alert('Format de date de fin invalide. Utilisez "yyyy-MM-ddTHH:mm".');
      return;
    }
    const startIso = range.start ? this.toUtcIso(range.start) : undefined;
    const endIso = range.end ? this.toUtcIso(range.end) : undefined;
    this.loadAvailableByDate(startIso, endIso);
  }

  /**
   * Concatène date + heure en ISO UTC, puis envoie la demande.
   * Vérifie aussi que chaque jour de la plage n’est ni passé, ni indisponible.
   */
  submitRequest(): void {
    if (
      !this.selectedEquipment ||
      !this.selectedRange.dateStart ||
      !this.selectedRange.timeStart ||
      !this.selectedRange.dateEnd ||
      !this.selectedRange.timeEnd
    ) {
      return;
    }

    // 1) Construire l’ISO complet pour le back : date + heure
    const dStartIso = this.selectedRange.dateStart.toISOString().substring(0, 10);
    const startCombined = new Date(`${dStartIso}T${this.selectedRange.timeStart}:00`);
    const plannedUtc = startCombined.toISOString();

    const dEndIso = this.selectedRange.dateEnd.toISOString().substring(0, 10);
    const endCombined = new Date(`${dEndIso}T${this.selectedRange.timeEnd}:00`);
    const dueUtc = endCombined.toISOString();

    // 2) Vérifier chaque jour de la plage
    const dayMs = 1000 * 60 * 60 * 24;
    for (
      let d = new Date(startCombined.getTime());
      d <= endCombined;
      d = new Date(d.getTime() + dayMs)
    ) {
      const isoDay = d.toISOString().substring(0, 10);
      // a) jour déjà réservé ?
      if (this.dateUnavailable.has(isoDay)) {
        window.alert(`Le jour ${isoDay} est déjà réservé.`);
        return;
      }
      // b) date passée ?
      const now = new Date();
      // On compare uniquement le jour + heure, pas le milli-seconde
      if (d.getTime() < now.getTime()) {
        window.alert("Impossible de réserver dans le passé.");
        return;
      }
    }

    const dto: LoanRequestDto = {
      equipmentId: this.selectedEquipment.equipmentId,
      plannedStart: plannedUtc,
      dueDate: dueUtc,
      reason: this.selectedRange.reason
    };

    this.loanService.requestLoan(dto).subscribe(() => {
      this.notificationService.success('Demande envoyée');
      this.loadAvailableNow();
      this.closeModal();
    });
  }

  trackByIndex(idx: number): number {
    return idx;
  }
}
