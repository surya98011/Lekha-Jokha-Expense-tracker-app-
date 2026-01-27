import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule, NgFor, NgIf, DatePipe, CurrencyPipe } from '@angular/common';
import { ApiService } from '../../services/api.service';

@Component({
  selector: 'app-expense-list',
  standalone: true,
  imports: [CommonModule, NgFor, NgIf, DatePipe, CurrencyPipe],
  templateUrl: './expense-list.html',
  styleUrl: './expense-list.css'
})
export class ExpenseListComponent implements OnInit {
  expenses: any[] = [];

  constructor(private apiService: ApiService, private cdr: ChangeDetectorRef) { }

  ngOnInit(): void {
    this.loadExpenses();
  }

  loadExpenses(): void {
    this.apiService.getAllExpenses().subscribe({
      next: (data) => {
        this.expenses = Array.isArray(data) ? data : [];
        this.cdr.detectChanges();
      },
      error: (e) => console.error(e)
    });
  }

  deleteExpense(id: number): void {
    if (confirm('Are you sure you want to delete this expense?')) {
      this.apiService.deleteExpense(id).subscribe({
        next: () => this.loadExpenses(),
        error: (e) => console.error(e)
      });
    }
  }
}
