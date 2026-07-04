import { Component, OnInit } from '@angular/core';
import { RouterLink, RouterLinkActive, Router } from '@angular/router';
import { AuthService } from '../../services/auth/auth.service';
import { NotificationService } from '../../services/notification/notification.service';
import { CurrentUser } from '../../models/currentUser';
import { NgOptimizedImage } from '@angular/common';

@Component({
  standalone: true,
  selector: 'app-header',
  imports: [RouterLink, RouterLinkActive, NgOptimizedImage],
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.scss']
})
export class HeaderComponent implements OnInit {
  isLoggedIn = false;
  fullName: string | null = null;
  firstName: string | null = null;
  roleLabel:  string | null = null;
  navItems = [
    { id: 1, label: 'Equipements', route: '/equipements' },
    { id: 2, label: 'Dashboard',  route: '/dashboard' }
  ];

  constructor(
    private readonly authService: AuthService,
    private readonly notificationService: NotificationService,
    private readonly router: Router
  ) {}

  ngOnInit(): void {
    // 1) On regarde d'abord currentUser$ (après /auth/me)
    this.authService.currentUser$.subscribe((user: CurrentUser | null) => {
      this.isLoggedIn = !!user;
      if (user) {
        this.fullName = user.fullName;
        this.firstName = user.firstName;
        this.roleLabel  = user.roleLabel;
      }
    });
  }

  logout(): void {
    this.authService.logout();
    this.notificationService.success('Déconnexion réussie !', 'Déconnexion');
    this.router.navigate(['/connexion']);
  }
}
