import { Routes } from '@angular/router';

export const routes: Routes = [
    { path: '', redirectTo: '/dashboard', pathMatch: 'full' },
    {
        path: 'dashboard',
        loadComponent: () => import('./features/dashboard/dashboard.component').then(m => m.DashboardComponent)
    },
    {
        path: 'sensors',
        loadComponent: () => import('./features/sensors/sensors.component').then(m => m.SensorsComponent)
    },
    {
        path: 'plots',
        loadComponent: () => import('./features/plots/plots.component').then(m => m.PlotsComponent)
    },
    {
        path: 'history',
        loadComponent: () => import('./features/history/history.component').then(m => m.HistoryComponent)
    }
];
