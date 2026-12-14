import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { CONCEPTS_API } from '../../core/api/concepts-api';
import { ChargeConcept } from '../../core/models/charge-concept';
import { NOTIFIER } from '../../core/notifications/notifier';

@Component({
  selector: 'app-concept-page',
  imports: [ReactiveFormsModule],
  templateUrl: './concept-page.html',
})
export class ConceptPage {
  private readonly conceptsApi = inject(CONCEPTS_API);
  private readonly notifier = inject(NOTIFIER);
  private readonly formBuilder = inject(FormBuilder);

  protected readonly concepts = signal<ChargeConcept[]>([]);
  protected readonly editingId = signal<number | null>(null);
  protected readonly saving = signal(false);
  protected readonly form = this.formBuilder.nonNullable.group({
    name: ['', [Validators.required, Validators.maxLength(80)]],
    description: ['', Validators.maxLength(200)],
  });

  constructor() {
    this.load();
  }

  protected edit(concept: ChargeConcept): void {
    this.editingId.set(concept.id);
    this.form.setValue({ name: concept.name, description: concept.description ?? '' });
  }

  protected cancel(): void {
    this.editingId.set(null);
    this.form.reset();
  }

  protected save(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.saving.set(true);
    const value = this.form.getRawValue();
    const request = { name: value.name, description: value.description || null };
    const id = this.editingId();
    const operation = id ? this.conceptsApi.update(id, request) : this.conceptsApi.create(request);
    operation.subscribe({
      next: () => {
        this.saving.set(false);
        this.notifier.success('Motivo de cobro guardado');
        this.cancel();
        this.load();
      },
      error: () => this.saving.set(false),
    });
  }

  private load(): void {
    this.conceptsApi.list().subscribe({
      next: (concepts) => this.concepts.set(concepts),
      error: () => this.concepts.set([]),
    });
  }
}
