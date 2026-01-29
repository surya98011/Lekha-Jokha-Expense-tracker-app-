import { Component, OnInit, ChangeDetectorRef } from '@angular/core'; // Imports core Angular features for component and view updates
import { CommonModule, NgFor, NgIf, DatePipe, CurrencyPipe } from '@angular/common'; // Imports template directives and formatting pipes
import { ApiService } from '../../services/api.service'; // Imports the service for backend data retrieval

@Component({ // Metadata decorator for the Income List component
  selector: 'app-income-list', // Custom HTML tag identifier
  standalone: true, // Marks this as a self-managed component
  imports: [CommonModule, NgFor, NgIf, DatePipe, CurrencyPipe], // Declares dependencies for the component's HTML
  templateUrl: './income-list.html', // Path to the view template
  styleUrl: './income-list.css' // Path to the component styles
})
export class IncomeListComponent implements OnInit { // Class for managing the list of income records
  incomes: any[] = []; // Array to store the income data retrieved from the server

  constructor(private apiService: ApiService, private cdr: ChangeDetectorRef) { } // Injects required services

  ngOnInit(): void { // Lifecycle hook called once the component loads
    this.loadIncomes(); // Triggers the data loading process
  }

  loadIncomes(): void { // Method to fetch all income records for the current user
    console.log('Loading incomes...'); // Debug log
    this.apiService.getAllIncomes().subscribe({ // Calls the API service and subscribes to the response
      next: (data) => { // Successful response handling
        console.log('Incomes loaded:', data); // Logs the received data array
        this.incomes = Array.isArray(data) ? data : []; // Stores data in local array, ensuring it is a valid list
        this.cdr.detectChanges(); // Forces the UI to update with the new list data
      },
      error: (e) => console.error('Error loading incomes:', e) // Error handling and logging
    });
  }

  deleteIncome(id: number): void { // Method to remove a specific income record
    if (confirm('Are you sure you want to delete this income?')) { // Browsers confirmation dialog to prevent accidental deletion
      this.apiService.deleteIncome(id).subscribe({ // Calls the API to delete the record by unique ID
        next: () => this.loadIncomes(), // On success, reloads the list to reflect the change
        error: (e) => console.error(e) // Logs any errors during deletion
      });
    }
  }
}
