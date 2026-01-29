import { Component, OnInit } from '@angular/core'; // Imports core Angular component features and lifecycle hooks
import { CommonModule } from '@angular/common'; // Imports CommonModule for structural directives (*ngIf, *ngFor)
import { FormsModule } from '@angular/forms'; // Imports FormsModule for two-way data binding
import { ApiService } from '../../services/api.service'; // Imports the service for backend communication
import { Router } from '@angular/router'; // Imports Router for programmatic navigation

@Component({ // Metadata decorator for the Transaction entry component
  selector: 'app-add-transaction', // Custom HTML tag for this component
  standalone: true, // Marks the component as independent
  imports: [CommonModule, FormsModule], // Declares required directive modules
  templateUrl: './add-transaction.html', // Path to the HTML view
  styleUrl: './add-transaction.css' // Path to the component-specific styles
})
export class AddTransactionComponent implements OnInit { // Component class for adding new financial records
  type: 'income' | 'expense' = 'expense'; // Toggle property to switch between entry modes
  categories: any[] = []; // Array to store categories fetched from the backend

  transaction: any = { // Data model for the transaction being created
    date: new Date().toISOString().split('T')[0], // Defaults to today's date in YYYY-MM-DD format
    amount: null, // Initial empty amount
    description: '', // Initial empty description (for expenses)
    source: '', // Initial empty source (for income)
    category: null // Initial empty category selection
  };

  constructor(private apiService: ApiService, private router: Router) { } // Injects services into the component

  ngOnInit(): void { // Hook called after component initialization
    this.loadCategories(); // Populates the category dropdown on startup
  }

  loadCategories(): void { // Method to fetch all available transaction categories
    this.apiService.getAllCategories().subscribe({ // Calls the API and listens for response
      next: (data) => this.categories = data, // On success, stores categories in the local array
      error: (e) => console.error(e) // Logs any errors to the console
    });
  }

  onSubmit(): void { // Method triggered by form submission
    console.log('Submitting transaction:', this.transaction, 'Type:', this.type); // Debug log of the form data
    if (this.type === 'expense') { // Logic for saving an expense
      const expense = { // Maps local form state to the backend expense model
        amount: this.transaction.amount,
        description: this.transaction.description,
        date: this.transaction.date,
        category: this.transaction.category
      };
      this.apiService.createExpense(expense).subscribe({ // Call API to save the expense
        next: () => { // On success callback
          console.log('Expense created successfully'); // Success log
          this.router.navigate(['/expenses']); // Redirects user to the expense list view
        },
        error: (e) => console.error('Error creating expense:', e) // Error log
      });
    } else { // Logic for saving an income record
      const income = { // Maps local form state to the backend income model
        amount: this.transaction.amount,
        source: this.transaction.source,
        date: this.transaction.date
      };
      this.apiService.createIncome(income).subscribe({ // Call API to save the income
        next: () => { // On success callback
          console.log('Income created successfully'); // Success log
          this.router.navigate(['/incomes']); // Redirects user to the income list view
        },
        error: (e) => console.error('Error creating income:', e) // Error log
      });
    }
  }
}
