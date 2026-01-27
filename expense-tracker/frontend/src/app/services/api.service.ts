import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
    providedIn: 'root'
})
export class ApiService {
    private apiUrl = 'http://localhost:8080/api';

    constructor(private http: HttpClient) { }

    // Categories
    getAllCategories(): Observable<any[]> {
        return this.http.get<any[]>(`${this.apiUrl}/categories`);
    }

    createCategory(category: any): Observable<any> {
        return this.http.post<any>(`${this.apiUrl}/categories`, category);
    }

    deleteCategory(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/categories/${id}`);
    }

    // Incomes
    getAllIncomes(): Observable<any[]> {
        return this.http.get<any[]>(`${this.apiUrl}/incomes`);
    }

    createIncome(income: any): Observable<any> {
        return this.http.post<any>(`${this.apiUrl}/incomes`, income);
    }

    deleteIncome(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/incomes/${id}`);
    }

    // Expenses
    getAllExpenses(): Observable<any[]> {
        return this.http.get<any[]>(`${this.apiUrl}/expenses`);
    }

    createExpense(expense: any): Observable<any> {
        return this.http.post<any>(`${this.apiUrl}/expenses`, expense);
    }

    deleteExpense(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/expenses/${id}`);
    }

    // Dashboard
    getDashboardStats(): Observable<any> {
        return this.http.get<any>(`${this.apiUrl}/dashboard/stats`);
    }

    downloadReport(startDate: string, endDate: string): Observable<Blob> {
        return this.http.get(`${this.apiUrl}/reports/pdf`, {
            params: { startDate, endDate },
            responseType: 'blob'
        });
    }
}
