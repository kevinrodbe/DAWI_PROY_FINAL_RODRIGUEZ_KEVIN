import { InjectionToken, Injectable, Signal, inject, signal } from '@angular/core';

export interface Notification {
  type: 'success' | 'error';
  text: string;
}

export interface Notifier {
  readonly current: Signal<Notification | null>;
  success(text: string): void;
  error(text: string): void;
  clear(): void;
}

@Injectable({ providedIn: 'root' })
export class SignalNotifier implements Notifier {
  private readonly notification = signal<Notification | null>(null);

  readonly current = this.notification.asReadonly();

  success(text: string): void {
    this.notification.set({ type: 'success', text });
  }

  error(text: string): void {
    this.notification.set({ type: 'error', text });
  }

  clear(): void {
    this.notification.set(null);
  }
}

export const NOTIFIER = new InjectionToken<Notifier>('NOTIFIER', {
  providedIn: 'root',
  factory: () => inject(SignalNotifier),
});
