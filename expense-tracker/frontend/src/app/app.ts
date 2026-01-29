import { Component, inject } from '@angular/core'; // Imports core component decorator and dependency injection function
import { RouterOutlet, RouterLink, RouterLinkActive } from '@angular/router'; // Imports routing directives for the template
import { AuthService } from './services/auth.service'; // Imports the authentication service for session management

@Component({ // Metadata for the root Application component
  selector: 'app-root', // The root HTML element selector for the entire app
  imports: [RouterOutlet, RouterLink, RouterLinkActive], // Directives used in the main navigation template
  templateUrl: './app.html', // Path to the main navigation and layout HTML
  styleUrl: './app.css' // Path to global component styles
})
export class App { // The main class for the Angular application root
  public authService = inject(AuthService); // Injects the AuthService using the functional 'inject' method

  logout(): void { // Global logout method accessible from the main navigation
    this.authService.logout(); // Triggers the authentication service to clear the session and redirect
  }
}
