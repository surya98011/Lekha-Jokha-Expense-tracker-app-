import { Component, OnInit, ChangeDetectorRef } from '@angular/core'; // Imports core Angular component utilities
import { CommonModule, CurrencyPipe, NgClass } from '@angular/common'; // Imports template helpers and conditional styling tool
import { FormsModule } from '@angular/forms'; // Imports FormsModule for two-way date binding
import { ApiService } from '../../services/api.service'; // Imports service for backend reporting routes

@Component({ // Metadata for the Report generation component
  selector: 'app-report', // Selector for embedding this component
  standalone: true, // Independent component flag
  imports: [CommonModule, CurrencyPipe, NgClass, FormsModule], // List of modules needed by the report view
  templateUrl: './report.html', // View layout path
  styleUrl: './report.css' // Style definitions path
})
export class ReportComponent implements OnInit { // Class for managing financial report generation and download
  stats: any = { // Placeholder for financial summary data
    totalIncome: 0,
    totalExpense: 0,
    balance: 0
  };

  startDate: string = ''; // Filter property for report start date (bound to input)
  endDate: string = ''; // Filter property for report end date (bound to input)

  constructor(private apiService: ApiService, private cdr: ChangeDetectorRef) { // Prepends dates and injects services
    const today = new Date(); // Gets current system date
    this.endDate = today.toISOString().split('T')[0]; // Default end date is today in YYYY-MM-DD
    const firstDay = new Date(today.getFullYear(), today.getMonth(), 1); // Calculates the first day of the current month
    this.startDate = firstDay.toISOString().split('T')[0]; // Default start date is the 1st of this month
  }

  ngOnInit(): void { // Lifecycle hook called on initialization
    this.loadStats(); // Loads the summary statistics
  }

  loadStats(): void { // Method to fetch summary data (currently month-locked in backend for summary table)
    // Note: Backend DashboardService currently returns fixed monthly stats. PDF handles any range.
    this.apiService.getDashboardStats().subscribe({ // Calls service to get summary data
      next: (data) => { // On successful response
        this.stats = data; // Populates local summary model
        this.cdr.detectChanges(); // Immediately triggers view refresh
      },
      error: (e) => console.error(e) // Logs errors if fetch fails
    });
  }

  downloadPdf(): void { // Method to request and download the PDF report file
    this.apiService.downloadReport(this.startDate, this.endDate).subscribe({ // Calls API with selected date range
      next: (blob: Blob) => { // Receives the binary PDF file as a Blob
        const url = window.URL.createObjectURL(blob); // Creates temporary URL for the binary data
        const a = document.createElement('a'); // Creates an invisible 'a' element for triggering download
        a.href = url; // Sets the URL to the blob
        a.download = `report-${this.startDate}-to-${this.endDate}.pdf`; // Sets the default saved filename
        document.body.appendChild(a); // Appends the link to the document body
        a.click(); // Programmatically clicks the link to start download
        document.body.removeChild(a); // Cleans up by removing the temporary link
      },
      error: (e: any) => console.error('Download failed', e) // Logs if the report generation or download fails
    });
  }
}
