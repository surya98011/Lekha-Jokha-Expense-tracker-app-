import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core'; // Imports core Angular application configuration and error tracking
import { provideRouter } from '@angular/router'; // Imports router provider for route-based navigation
import { provideHttpClient, withInterceptors } from '@angular/common/http'; // Imports HTTP client and interceptor wiring
import { authInterceptor } from './interceptors/auth.interceptor'; // Imports the custom authentication interceptor

import { routes } from './app.routes'; // Imports the application's routing definitions

export const appConfig: ApplicationConfig = { // Root configuration object for the Angular application
  providers: [ // List of global providers to be available throughout the app
    provideBrowserGlobalErrorListeners(), // Enables global browser-level error monitoring
    provideRouter(routes), // Registers the URL paths and their matching components
    provideHttpClient(withInterceptors([authInterceptor])) // Configures the HTTP client to use the auth interceptor for all requests
  ]
};
