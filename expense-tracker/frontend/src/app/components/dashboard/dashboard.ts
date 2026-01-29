import { Component, OnInit, ChangeDetectorRef } from '@angular/core'; // Imports core Angular component life-cycle and change detection
import { CommonModule, CurrencyPipe, NgIf } from '@angular/common'; // Imports formatting pipes and structural directives
import { ApiService } from '../../services/api.service'; // Imports the API service for backend communication
import { RouterLink } from '@angular/router'; // Imports RouterLink for navigation between views

@Component({ // Metadata decorator for the Dashboard component
  selector: 'app-dashboard', // Custom HTML selector for this component
  standalone: true, // Indicates this is a self-contained component
  imports: [CommonModule, RouterLink, CurrencyPipe, NgIf], // External modules/directives used in the template
  templateUrl: './dashboard.html', // Path to the HTML layout file
  styleUrl: './dashboard.css' // Path to the CSS styling file
})
export class DashboardComponent implements OnInit { // Declares the component class and implements OnInit for startup logic
  stats: any = { // Object to hold the financial summary data
    totalIncome: 0, // Current month's total income value
    totalExpense: 0, // Current month's total expense value
    balance: 0 // Remaining balance calculated from income and expenses
  };

  constructor(private apiService: ApiService, private cdr: ChangeDetectorRef) { } // Injects dependencies into the component

  ngOnInit(): void { // Lifecycle hook called once the component is initialized
    this.loadStats(); // Triggers the initial data fetch from the backend
  }

  loadStats(): void { // Method to retrieve monthly financial statistics
    console.log('Loading dashboard stats...'); // Logs the start of the data fetch
    this.apiService.getDashboardStats().subscribe({ // Subscribes to the observable returned by the API call
      next: (data) => { // Callback execute on successful data retrieval
        console.log('Dashboard stats loaded:', data); // Logs the received data
        this.stats = data; // Assigns the backend response to the local stats property
        this.cdr.detectChanges(); // Ensures the UI updates reflect the new data immediately
      },
      error: (e) => console.error('Error loading stats:', e) // Logs any errors encountered during the request
    });
  }
}
