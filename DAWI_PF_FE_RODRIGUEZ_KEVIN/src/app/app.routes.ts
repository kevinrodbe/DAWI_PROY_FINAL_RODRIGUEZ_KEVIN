import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', pathMatch: 'full', redirectTo: 'home' },
  { path: 'home', loadComponent: () => import('./features/home/home').then((m) => m.Home) },
  {
    path: 'members',
    loadComponent: () => import('./features/members/member-list').then((m) => m.MemberList),
  },
  {
    path: 'members/new',
    loadComponent: () => import('./features/members/member-form').then((m) => m.MemberForm),
  },
  {
    path: 'members/:id',
    loadComponent: () => import('./features/members/member-form').then((m) => m.MemberForm),
  },
  {
    path: 'stalls',
    loadComponent: () => import('./features/stalls/stall-list').then((m) => m.StallList),
  },
  {
    path: 'stalls/new',
    loadComponent: () => import('./features/stalls/stall-form').then((m) => m.StallForm),
  },
  {
    path: 'stalls/:id',
    loadComponent: () => import('./features/stalls/stall-form').then((m) => m.StallForm),
  },
  { path: '**', redirectTo: 'home' },
];
