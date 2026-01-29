import { Component, OnInit, ChangeDetectorRef } from '@angular/core'; // Imports core life-cycle and change management tools
import { CommonModule, NgFor, NgIf, DatePipe, CurrencyPipe } from '@angular/common'; // Imports template helpers and formatters
import { ApiService } from '../../services/api.service'; // Imports the service for backend data communication

@Component({ // Metadata for the Expense List component
  selector: 'app-expense-list', // Target HTML selector
  standalone: true, // Self-contained component flag
  imports: [CommonModule, NgFor, NgIf, DatePipe, CurrencyPipe], // Required template assets
  templateUrl: './expense-list.html', // View template path
  styleUrl: './expense-list.css' // Style definitions path
})
export class ExpenseListComponent implements OnInit { // Class to manage user-specific expenses list
  expenses: any[] = []; // Storage for fetched expense records

  constructor(private apiService: ApiService, private cdr: ChangeDetectorRef) { } // Dependency injection

  ngOnInit(): void { // Hook called on component initialization
    this.loadExpenses(); // Triggers data fetch from the server
  }

  loadExpenses(): void { // Method to retrieve all expense records
    this.apiService.getAllExpenses().subscribe({ // Subscribes to API response
      next: (data) => { // Successful data retrieval
        this.expenses = Array.isArray(data) ? data : []; // Populates the expenses array safely
        this.cdr.detectChanges(); // Notifies Angular to refresh the view immediately
      },
      error: (e) => console.error(e) // Logs any errors encountered
    });
  }

  deleteExpense(id: number): void { // Method to delete an individual expense entry
    if (confirm('Are you sure you want to delete this expense?')) { // Prevents accidental deletion via user confirmation
      this.apiService.deleteExpense(id).subscribe({ // Call API to delete record by ID
        next: () => this.loadExpenses(), // On success, re-fetches the list to show update
        error: (e) => console.error(e) // Logs errors if deletion fails
      });
    }
  }
}
