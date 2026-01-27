import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule, NgFor, NgIf, DatePipe, CurrencyPipe } from '@angular/common';
import { ApiService } from '../../services/api.service';

@Component({
  selector: 'app-income-list',
  standalone: true,
  imports: [CommonModule, NgFor, NgIf, DatePipe, CurrencyPipe],
  templateUrl: './income-list.html',
  styleUrl: './income-list.css'
})
export class IncomeListComponent implements OnInit {
  incomes: any[] = [];

  constructor(private apiService: ApiService, private cdr: ChangeDetectorRef) { }

  ngOnInit(): void {
    this.loadIncomes();
  }

  loadIncomes(): void {
    console.log('Loading incomes...');
    this.apiService.getAllIncomes().subscribe({
      next: (data) => {
        console.log('Incomes loaded:', data);
        this.incomes = Array.isArray(data) ? data : [];
        this.cdr.detectChanges();
      },
      error: (e) => console.error('Error loading incomes:', e)
    });
  }

  deleteIncome(id: number): void {
    if (confirm('Are you sure you want to delete this income?')) {
      this.apiService.deleteIncome(id).subscribe({
        next: () => this.loadIncomes(),
        error: (e) => console.error(e)
      });
    }
  }
}
