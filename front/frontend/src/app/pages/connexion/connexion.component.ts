import { Component, inject } from '@angular/core';
import { NgClass, NgIf, NgOptimizedImage } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink, Router } from '@angular/router';
import { AuthService } from '../../services/auth/auth.service';
import { NotificationService } from '../../services/notification/notification.service';

@Component({
  selector: 'app-connexion',
  standalone: true,
  imports: [
    NgOptimizedImage,
    NgClass,
    NgIf,
    FormsModule,
    RouterLink
  ],
  templateUrl: './connexion.component.html',
  styleUrls: ['./connexion.component.scss']
})

export class ConnexionComponent {
  modalMode: 'signup' | 'login' | null = null;
  email = '';
  password = '';
  authService = inject(AuthService);
  router = inject(Router);
  notificationService = inject(NotificationService);

  openModal(mode: 'signup' | 'login'): void {
    this.modalMode = mode;
  }

  closeModal(): void {
    this.modalMode = null;
  }

  onSignupSubmit(event: Event): void {
    event.preventDefault();
    const form = event.target as HTMLFormElement;
    const formData = new FormData(form);

    const firstName = formData.get('firstName') as string;
    const lastName = formData.get('lastName') as string;
    const email = formData.get('email') as string;
    const password = formData.get('password') as string;

    const userPayload = {
      firstName: firstName,
      lastName: lastName,
      email: email,
      password: password
    };

    // Appel POST pour l'inscription via AuthServiceComponent
    this.authService.signup(userPayload).subscribe({
      next: () => {
        this.notificationService.success('Inscription réussie !', 'Inscription');
        this.closeModal();
        // connexion automatique
        this.authService.login(email, password).subscribe({
          next: () => {
            this.notificationService.success('Connexion automatique réussie !', 'Bienvenue');
            void this.router.navigate(['/dashboard']);
          },
          error: (err: any) => {
            const msg = err.error?.error ?? err.error?.message ?? 'Erreur lors de la connexion automatique';
            this.notificationService.error(msg, 'Connexion');
          }
        });
      },
      error: (err: any) => {
        const msg = err.error?.error ?? err.error?.message ?? 'Erreur lors de l’inscription';
        this.notificationService.error(msg, 'Inscription');
      }
    });
  }

  onLoginSubmit(event: Event): void {
    event.preventDefault();
    const form = event.target as HTMLFormElement;
    const formData = new FormData(form);
    const rawEmail = formData.get('email');
    const rawPassword = formData.get('password');
    const email = typeof rawEmail === 'string' ? rawEmail : rawEmail?.toString() ?? '';
    const password = typeof rawPassword === 'string' ? rawPassword : rawPassword?.toString() ?? '';

    this.authService.login(email, password).subscribe({
      next: user => {
        this.closeModal();
        this.notificationService.success(
          `Bienvenue ${user.firstName} !`,
          'Connexion réussie'
        );
        void this.router.navigate(['/dashboard']);
      },
      error: (err: Error) => {
        this.notificationService.error(
          err.message,
          'Connexion refusée'
        );
      }
    });
  }


  onKeyDown(event: KeyboardEvent): void {
    if (event.key === 'Escape' || event.key === 'Esc') {
      this.closeModal();
    }
  }
}
