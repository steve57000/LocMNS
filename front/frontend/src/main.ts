import { registerLocaleData } from '@angular/common';
import localeFr from '@angular/common/locales/fr';
registerLocaleData(localeFr);

import { bootstrapApplication } from '@angular/platform-browser';
import { importProvidersFrom } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient, withInterceptorsFromDi } from '@angular/common/http';
import { provideAnimations } from '@angular/platform-browser/animations';
import { ToastrModule } from 'ngx-toastr';

import { MAT_DATE_LOCALE } from '@angular/material/core';



import { AppComponent } from './app/app.component';
import { routes } from './app/app.routes';
import { HTTP_INTERCEPTOR_PROVIDER as AUTH_INTERCEPTOR_PROVIDER } from './app/interceptors/auth.interceptor';
import { ERROR_INTERCEPTOR_PROVIDER } from './app/interceptors/error.interceptor';

bootstrapApplication(AppComponent, {
  providers: [
    provideRouter(routes),
    provideHttpClient(withInterceptorsFromDi()),
    provideAnimations(),
    importProvidersFrom(
      ToastrModule.forRoot({
        positionClass: 'toast-top-center',
        timeOut: 3000,
        closeButton: true,
        progressBar: true,
        newestOnTop: true,
        preventDuplicates: true,
      })
    ),
    // ** Pour forcer Angular Material à utiliser le français **
    { provide: MAT_DATE_LOCALE, useValue: 'fr-FR' },

    AUTH_INTERCEPTOR_PROVIDER,
    ERROR_INTERCEPTOR_PROVIDER
  ]
})
.catch(err => console.error(err));
