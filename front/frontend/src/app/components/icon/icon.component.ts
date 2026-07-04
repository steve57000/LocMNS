import { Component, Input } from '@angular/core';
import { NgOptimizedImage } from '@angular/common';
import {environment} from '../../../environments/environment.development';

@Component({
  selector: 'app-icon',
  standalone: true,
  imports: [NgOptimizedImage],
  template: `
    <img
      [ngSrc]="src"
      [alt]="alt || filename"
      [width]="size"
      [height]="size"
      style="display: inline-block;"
    />
  `
})
export class IconComponent {
  /** Nom du fichier avec extension, p.ex. "laptop.webp" */
  @Input() filename!: string;
  @Input() size = 40;
  @Input() alt?: string;

  /** Construit l’URL complète vers le backend */
  get src(): string {
    return `${environment.apiUrlImg}/icons/${this.filename}`;
  }
}
