import { Component, EventEmitter, Output } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-equipment-filter',
  standalone: true,
  imports: [ FormsModule ],
  template: `
    <form (ngSubmit)="apply()">
      <label>
        Début :
        <input type="datetime-local"
               [(ngModel)]="start"
               name="start" />
      </label>
      <label>
        Fin :
        <input type="datetime-local"
               [(ngModel)]="end"
               name="end" />
      </label>
      <button type="submit">Filtrer</button>
      <button type="button" (click)="reset()">Réinitialiser</button>
    </form>
  `
})
export class EquipmentFilterComponent {
  @Output() filter = new EventEmitter<{ start?: string, end?: string }>();
  start?: string;
  end?: string;

  apply() {
    this.filter.emit({ start: this.start, end: this.end });
  }

  reset() {
    this.start = this.end = undefined;
    this.filter.emit({});
  }
}
