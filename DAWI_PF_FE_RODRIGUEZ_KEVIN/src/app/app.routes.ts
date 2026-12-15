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
  {
    path: 'concepts',
    loadComponent: () => import('./features/concepts/concept-page').then((m) => m.ConceptPage),
  },
  {
    path: 'debts',
    loadComponent: () => import('./features/debts/debt-list').then((m) => m.DebtList),
  },
  {
    path: 'debts/new',
    loadComponent: () => import('./features/debts/debt-form').then((m) => m.DebtForm),
  },
  {
    path: 'debts/bulk',
    loadComponent: () => import('./features/debts/bulk-debt-form').then((m) => m.BulkDebtForm),
  },
  {
    path: 'payments',
    loadComponent: () => import('./features/payments/payment-page').then((m) => m.PaymentPage),
  },
  {
    path: 'reports/daily-cash',
    loadComponent: () =>
      import('./features/reports/daily-cash-report').then((m) => m.DailyCashReport),
  },
  {
    path: 'reports/debts',
    loadComponent: () => import('./features/reports/debt-report').then((m) => m.DebtReport),
  },
  { path: '**', redirectTo: 'home' },
];
