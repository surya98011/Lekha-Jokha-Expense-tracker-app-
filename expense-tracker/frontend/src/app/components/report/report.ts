import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule, CurrencyPipe, NgClass } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';

@Component({
  selector: 'app-report',
  standalone: true,
  imports: [CommonModule, CurrencyPipe, NgClass, FormsModule],
  templateUrl: './report.html',
  styleUrl: './report.css'
})
export class ReportComponent implements OnInit {
  stats: any = {
    totalIncome: 0,
    totalExpense: 0,
    balance: 0
  };

  startDate: string = '';
  endDate: string = '';

  constructor(private apiService: ApiService, private cdr: ChangeDetectorRef) {
    const today = new Date();
    this.endDate = today.toISOString().split('T')[0];
    const firstDay = new Date(today.getFullYear(), today.getMonth(), 1);
    this.startDate = firstDay.toISOString().split('T')[0];
  }

  ngOnInit(): void {
    this.loadStats();
  }

  loadStats(): void {
    // For now dashboard stats are strictly for current month in backend basic implementation
    // Ideally we update DashboardService to accept dates or create a new endpoint
    // For this demo, we'll keep using the dashboard stats for the summary, 
    // but the PDF will use the selected range.
    this.apiService.getDashboardStats().subscribe({
      next: (data) => {
        this.stats = data;
        this.cdr.detectChanges();
      },
      error: (e) => console.error(e)
    });
  }

  downloadPdf(): void {
    this.apiService.downloadReport(this.startDate, this.endDate).subscribe({
      next: (blob: Blob) => {
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = `report-${this.startDate}-to-${this.endDate}.pdf`;
        document.body.appendChild(a);
        a.click();
        document.body.removeChild(a);
      },
      error: (e: any) => console.error('Download failed', e)
    });
  }
}
