import { Component, OnInit } from '@angular/core';
import { NavigationEnd, Router, RouterOutlet } from '@angular/router';
import { HeaderComponent } from './core/header/header.component';
import { FooterComponent } from './core/footer/footer.component';
import { AuthService } from './services/auth/auth.service';
import { JwtService } from './services/jwt/jwt.service';
import { filter } from 'rxjs/operators';

@Component({
  standalone: true,
  selector: 'app-root',
  imports: [RouterOutlet, HeaderComponent, FooterComponent],
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss']
})
export class AppComponent implements OnInit {
  constructor(
    private readonly authService: AuthService,
    private readonly jwtService: JwtService,
    private readonly router: Router
  ) {}

  ngOnInit(): void {
    // Ne recharger le profil que si un token valide est présent
    const rawToken = localStorage.getItem('access_token');
    if (rawToken && !this.jwtService.isTokenExpired()) {
      this.authService.loadCurrentUser().subscribe();
    }

    // Ensuite, si vous voulez rafraîchir à chaque navigation (optionnel),
    // vérifiez de nouveau le token
    this.router.events
      .pipe(filter(event => event instanceof NavigationEnd))
      .subscribe(() => {
        const token = localStorage.getItem('access_token');
        if (token && !this.jwtService.isTokenExpired()) {
          this.authService.loadCurrentUser().subscribe();
        }
      });
  }
}
