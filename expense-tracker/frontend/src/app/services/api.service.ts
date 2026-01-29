import { Injectable } from '@angular/core'; // Imports Injectable decorator for DI
import { HttpClient } from '@angular/common/http'; // Imports HttpClient for making HTTP requests
import { Observable } from 'rxjs'; // Imports Observable for handling asynchronous data streams

@Injectable({ // Marks this class as a service that can be injected globally
    providedIn: 'root' // Specified that this service should be provided in the root injector
})
export class ApiService { // Class for handling general API interactions with the backend
    private apiUrl = '/api'; // Base URL for the backend API endpoints

    constructor(private http: HttpClient) { } // Injects the HttpClient to perform requests

    // Categories Section
    getAllCategories(): Observable<any[]> { // Method to fetch all categories from the server
        return this.http.get<any[]>(`${this.apiUrl}/categories`); // Returns an observable of the categories array
    }

    createCategory(category: any): Observable<any> { // Method to save a new category
        return this.http.post<any>(`${this.apiUrl}/categories`, category); // Sends a POST request with the category data
    }

    deleteCategory(id: number): Observable<void> { // Method to remove a category by its ID
        return this.http.delete<void>(`${this.apiUrl}/categories/${id}`); // Sends a DELETE request to the specific category path
    }

    // Incomes Section
    getAllIncomes(): Observable<any[]> { // Method to fetch all income records for the logged-in user
        return this.http.get<any[]>(`${this.apiUrl}/incomes`); // Returns an observable of the user's incomes
    }

    createIncome(income: any): Observable<any> { // Method to record a new income transaction
        return this.http.post<any>(`${this.apiUrl}/incomes`, income); // Sends income data via POST
    }

    deleteIncome(id: number): Observable<void> { // Method to remove an income record
        return this.http.delete<void>(`${this.apiUrl}/incomes/${id}`); // Sends DELETE request for the income ID
    }

    // Expenses Section
    getAllExpenses(): Observable<any[]> { // Method to fetch all expense records for the logged-in user
        return this.http.get<any[]>(`${this.apiUrl}/expenses`); // Returns an observable of the user's expenses
    }

    createExpense(expense: any): Observable<any> { // Method to log a new expense transaction
        return this.http.post<any>(`${this.apiUrl}/expenses`, expense); // Sends expense data via POST
    }

    deleteExpense(id: number): Observable<void> { // Method to remove an expense record
        return this.http.delete<void>(`${this.apiUrl}/expenses/${id}`); // Sends DELETE request for the expense ID
    }

    // Dashboard & Statistics Section
    getDashboardStats(): Observable<any> { // Method to fetch current month's financial summary
        return this.http.get<any>(`${this.apiUrl}/dashboard/stats`); // Returns income, expense, and balance totals
    }

    downloadReport(startDate: string, endDate: string): Observable<Blob> { // Method to request a generated PDF report
        return this.http.get(`${this.apiUrl}/reports/pdf`, { // Calls the report generation endpoint
            params: { startDate, endDate }, // Passes the selected date range as query parameters
            responseType: 'blob' // Specifies that the response is binary data (a PDF file)
        });
    }
}
