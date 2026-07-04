import { Component, OnInit } from '@angular/core';
import { environment } from '../../../environments/environment.development';
import { HttpClient } from '@angular/common/http';
import { AuthService } from '../../services/auth/auth.service';
import { Category } from '../../models/category';
import { NgOptimizedImage } from '@angular/common';

@Component({
  selector: 'app-accueil',
  standalone: true,
  imports: [NgOptimizedImage],
  templateUrl: './accueil.component.html',
  styleUrls: ['./accueil.component.scss']
})
export class AccueilComponent implements OnInit {
  isLoggedIn = false;
  categories: Category[] = [];

  constructor(
    private readonly authService: AuthService,
    private readonly http: HttpClient
  ) {}

  ngOnInit(): void {
    // Suivi de l'authentification
    this.authService.currentUser$.subscribe(user => {
      this.isLoggedIn = !!user;
      console.log(this.categories)
    });

    // Chargement des catégories avec leurs icônes déjà fournies par le backend
    this.http
      .get<Category[]>(`${environment.apiUrl}/categories`)
      .subscribe({
        next: cats => this.categories = cats,
        error: err => console.error('Échec chargement catégories', err)
      });
  }

  trackById(index: number, item: Category): number {
    return item.categoryId;
  }
}
