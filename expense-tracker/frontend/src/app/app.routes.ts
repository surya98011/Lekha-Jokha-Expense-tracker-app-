import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login';
import { AuthGuard } from './guards/auth.guard';
import { DashboardComponent } from './components/dashboard/dashboard';
import { IncomeListComponent } from './components/income-list/income-list';
import { ExpenseListComponent } from './components/expense-list/expense-list';
import { AddTransactionComponent } from './components/add-transaction/add-transaction';
import { ReportComponent } from './components/report/report';

export const routes: Routes = [
    { path: 'login', component: LoginComponent },
    { path: '', redirectTo: '/login', pathMatch: 'full' },
    { path: 'dashboard', component: DashboardComponent, canActivate: [AuthGuard] },
    { path: 'incomes', component: IncomeListComponent, canActivate: [AuthGuard] },
    { path: 'expenses', component: ExpenseListComponent, canActivate: [AuthGuard] },
    { path: 'add', component: AddTransactionComponent, canActivate: [AuthGuard] },
    { path: 'report', component: ReportComponent, canActivate: [AuthGuard] }
];
