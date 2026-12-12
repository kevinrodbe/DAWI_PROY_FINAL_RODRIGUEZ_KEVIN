import { Component, OnInit, inject, input, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { MEMBERS_API } from '../../core/api/members-api';
import { NOTIFIER } from '../../core/notifications/notifier';

@Component({
  selector: 'app-member-form',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './member-form.html',
})
export class MemberForm implements OnInit {
  readonly id = input<string>();

  private readonly membersApi = inject(MEMBERS_API);
  private readonly notifier = inject(NOTIFIER);
  private readonly router = inject(Router);

  protected readonly saving = signal(false);
  protected readonly form = inject(FormBuilder).nonNullable.group({
    documentNumber: ['', [Validators.required, Validators.pattern(/^\d{8,11}$/)]],
    firstName: ['', [Validators.required, Validators.maxLength(100)]],
    lastName: ['', [Validators.required, Validators.maxLength(100)]],
    phone: ['', Validators.maxLength(15)],
    email: ['', [Validators.email, Validators.maxLength(150)]],
  });

  ngOnInit(): void {
    const id = this.id();
    if (id) {
      this.membersApi.get(Number(id)).subscribe({
        next: (member) =>
          this.form.patchValue({
            ...member,
            phone: member.phone ?? '',
            email: member.email ?? '',
          }),
        error: () => this.router.navigate(['/members']),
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
    const request = { ...value, phone: value.phone || null, email: value.email || null };
    const id = this.id();
    const operation = id
      ? this.membersApi.update(Number(id), request)
      : this.membersApi.create(request);
    operation.subscribe({
      next: () => {
        this.notifier.success('Socio guardado');
        this.router.navigate(['/members']);
      },
      error: () => this.saving.set(false),
    });
  }
}
