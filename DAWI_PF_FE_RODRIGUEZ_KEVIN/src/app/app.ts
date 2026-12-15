import { Component, inject } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { NOTIFIER } from './core/notifications/notifier';

@Component({
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  selector: 'app-root',
  templateUrl: './app.html',
})
export class App {
  protected readonly notifier = inject(NOTIFIER);
  protected readonly links = [
    { path: '/home', label: 'Inicio' },
    { path: '/members', label: 'Socios' },
    { path: '/stalls', label: 'Puestos' },
    { path: '/concepts', label: 'Motivos' },
    { path: '/debts', label: 'Deudas' },
    { path: '/payments', label: 'Pagos' },
    { path: '/reports/daily-cash', label: 'Reporte de caja' },
    { path: '/reports/debts', label: 'Reporte de deudas' },
  ];
}
