import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule, CurrencyPipe, NgIf } from '@angular/common';
import { ApiService } from '../../services/api.service';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink, CurrencyPipe, NgIf],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class DashboardComponent implements OnInit {
  stats: any = {
    totalIncome: 0,
    totalExpense: 0,
    balance: 0
  };

  constructor(private apiService: ApiService, private cdr: ChangeDetectorRef) { }

  ngOnInit(): void {
    this.loadStats();
  }

  loadStats(): void {
    console.log('Loading dashboard stats...');
    this.apiService.getDashboardStats().subscribe({
      next: (data) => {
        console.log('Dashboard stats loaded:', data);
        this.stats = data;
        this.cdr.detectChanges();
      },
      error: (e) => console.error('Error loading stats:', e)
    });
  }
}
