import { Component, OnInit, inject, input, signal } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { catchError, of } from 'rxjs';
import { MEMBERS_API } from '../../core/api/members-api';
import { STALLS_API } from '../../core/api/stalls-api';
import { NOTIFIER } from '../../core/notifications/notifier';

@Component({
  selector: 'app-stall-form',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './stall-form.html',
})
export class StallForm implements OnInit {
  readonly id = input<string>();

  private readonly stallsApi = inject(STALLS_API);
  private readonly notifier = inject(NOTIFIER);
  private readonly router = inject(Router);
  private readonly formBuilder = inject(FormBuilder);

  protected readonly members = toSignal(
    inject(MEMBERS_API)
      .list()
      .pipe(catchError(() => of([]))),
    { initialValue: [] },
  );
  protected readonly saving = signal(false);
  protected readonly form = this.formBuilder.group({
    code: this.formBuilder.nonNullable.control('', [Validators.required, Validators.maxLength(20)]),
    description: this.formBuilder.nonNullable.control('', Validators.maxLength(150)),
    memberId: this.formBuilder.control<number | null>(null),
  });

  ngOnInit(): void {
    const id = this.id();
    if (id) {
      this.stallsApi.get(Number(id)).subscribe({
        next: (stall) => this.form.patchValue({ ...stall, description: stall.description ?? '' }),
        error: () => this.router.navigate(['/stalls']),
      });
    }
  }

  protected save(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.saving.set(true);
    const value = this.form.getRawValue();
    const request = {
      code: value.code!,
      description: value.description || null,
      memberId: value.memberId,
    };
    const id = this.id();
    const operation = id
      ? this.stallsApi.update(Number(id), request)
      : this.stallsApi.create(request);
    operation.subscribe({
      next: () => {
        this.notifier.success('Puesto guardado');
        this.router.navigate(['/stalls']);
      },
      error: () => this.saving.set(false),
    });
  }
}
