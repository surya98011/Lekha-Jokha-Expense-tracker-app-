import { Routes } from '@angular/router'; // Imports the Routes type definition for defining the app's routing table
import { LoginComponent } from './components/login/login'; // Imports the login component
import { AuthGuard } from './guards/auth.guard'; // Imports the authentication guard for route protection
import { DashboardComponent } from './components/dashboard/dashboard'; // Imports the main dashboard component
import { IncomeListComponent } from './components/income-list/income-list'; // Imports the income list view component
import { ExpenseListComponent } from './components/expense-list/expense-list'; // Imports the expense list view component
import { AddTransactionComponent } from './components/add-transaction/add-transaction'; // Imports the entry form component
import { ReportComponent } from './components/report/report'; // Imports the report generation component

export const routes: Routes = [ // Defines the application's URL paths and their corresponding components
    { path: 'login', component: LoginComponent }, // Path for the authentication screen
    { path: '', redirectTo: '/login', pathMatch: 'full' }, // Redirects the root URL to the login page by default
    { path: 'dashboard', component: DashboardComponent, canActivate: [AuthGuard] }, // Secure path for the dashboard
    { path: 'incomes', component: IncomeListComponent, canActivate: [AuthGuard] }, // Secure path for viewing incomes
    { path: 'expenses', component: ExpenseListComponent, canActivate: [AuthGuard] }, // Secure path for viewing expenses
    { path: 'add', component: AddTransactionComponent, canActivate: [AuthGuard] }, // Secure path for adding records
    { path: 'report', component: ReportComponent, canActivate: [AuthGuard] } // Secure path for generating reports
];
