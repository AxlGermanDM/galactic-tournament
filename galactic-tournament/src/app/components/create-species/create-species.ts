import { Component } from '@angular/core';
import {FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {Species} from '../../services/species';
import {CardModule} from 'primeng/card';
import {InputNumber} from 'primeng/inputnumber';
import {ButtonModule} from 'primeng/button';
import {InputTextModule} from 'primeng/inputtext';
import {ToastModule} from 'primeng/toast';
import {MessageService} from 'primeng/api';

@Component({
  selector: 'app-create-species',
  imports: [
    CardModule,
    InputNumber,
    ReactiveFormsModule,
    ButtonModule,
    InputTextModule,
    ToastModule
  ],
  templateUrl: './create-species.html',
  styleUrl: './create-species.css',
})
export class CreateSpecies {
  speciesForm: FormGroup;
  message: string = '';
  error: string = '';

  constructor(
    private fb: FormBuilder,
    private speciesService : Species,
    private messageService : MessageService,
  ) {
    this.speciesForm = this.fb.group({
      name: ['', [Validators.required, Validators.minLength(3)]],
      powerLevel: ['', [Validators.required, Validators.min(1), Validators.max(100)]],
      specialAbility: ['', [Validators.required, Validators.minLength(3)]]
    });
  }

  create() {
    if (this.speciesForm.valid) {
      this.speciesService.create(this.speciesForm.value).subscribe({
        next: (response) => {
          this.showSuccess('Datos guardados exitosamente');
          this.speciesForm.reset();
        },
        error: (err) => {
          this.showError(err.error);
        }
      });
    }
  }

  private showSuccess(message: string): void {
    this.messageService.add({
      severity: 'success',
      summary: 'Exito',
      detail: message,
      life: 3000
    });
  }

  private showError(message: string): void {
    this.messageService.add({
      severity: 'error',
      summary: 'Error',
      detail: message,
      life: 3000
    });
  }
}
