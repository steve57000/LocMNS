import { Routes } from '@angular/router';
import { AccueilComponent } from './pages/accueil/accueil.component';
import { Page404Component } from './pages/page404/page404.component';
import { AuthGuard } from './guards/auth/authGuard.component';

export const routes: Routes = [
  { path: 'accueil', component: AccueilComponent },

  {
    path: 'equipements',
    loadComponent: () =>
      import('./pages/equipements/equipements.component').then(m => m.EquipementsComponent),
    canActivate: [AuthGuard]
  },
  {
    path: 'connexion',
    loadComponent: () =>
      import('./pages/connexion/connexion.component').then(m => m.ConnexionComponent)
  },
  {
    path: 'dashboard',
    loadComponent: () =>
      import('./pages/dashboard/dashboard.component').then(m => m.DashboardComponent),
    canActivate: [AuthGuard]
  },
  { path: '', redirectTo: 'accueil', pathMatch: 'full' },
  { path: '**', component: Page404Component }
];
