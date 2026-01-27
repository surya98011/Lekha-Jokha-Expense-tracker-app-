import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-add-transaction',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './add-transaction.html',
  styleUrl: './add-transaction.css'
})
export class AddTransactionComponent implements OnInit {
  type: 'income' | 'expense' = 'expense';
  categories: any[] = [];

  transaction: any = {
    date: new Date().toISOString().split('T')[0],
    amount: null,
    description: '',
    source: '',
    category: null
  };

  constructor(private apiService: ApiService, private router: Router) { }

  ngOnInit(): void {
    this.loadCategories();
  }

  loadCategories(): void {
    this.apiService.getAllCategories().subscribe({
      next: (data) => this.categories = data,
      error: (e) => console.error(e)
    });
  }

  onSubmit(): void {
    console.log('Submitting transaction:', this.transaction, 'Type:', this.type);
    if (this.type === 'expense') {
      const expense = {
        amount: this.transaction.amount,
        description: this.transaction.description,
        date: this.transaction.date,
        category: this.transaction.category
      };
      this.apiService.createExpense(expense).subscribe({
        next: () => {
          console.log('Expense created successfully');
          this.router.navigate(['/expenses']);
        },
        error: (e) => console.error('Error creating expense:', e)
      });
    } else {
      const income = {
        amount: this.transaction.amount,
        source: this.transaction.source,
        date: this.transaction.date
      };
      this.apiService.createIncome(income).subscribe({
        next: () => {
          console.log('Income created successfully');
          this.router.navigate(['/incomes']);
        },
        error: (e) => console.error('Error creating income:', e)
      });
    }
  }
}
