import { Routes } from '@angular/router';
import { authGuard } from './guards/auth.guards';


export const routes: Routes = [

  {
    path: 'login',
    loadComponent: () => import('./features/auth/login.component').then(m => m.LoginComponent)
  },

  {
    path: 'tasks',
    loadComponent: () => import('./features/task/task-list.component').then(m => m.TaskListComponent),
    canActivate: [authGuard]
  },

  { path: '', redirectTo: '/tasks', pathMatch: 'full' },

  { path: '**', redirectTo: '/tasks' }
];