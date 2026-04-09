import {ChangeDetectorRef, Component} from '@angular/core';
import {Combat} from '../../services/combat';
import {CardModule} from 'primeng/card';
import {FormsModule} from '@angular/forms';
import {ButtonModule} from 'primeng/button';
import {TableModule} from 'primeng/table';
import {ProgressSpinnerModule} from 'primeng/progressspinner';
import {InputNumberModule} from 'primeng/inputnumber';
import {CheckboxModule} from 'primeng/checkbox';

@Component({
  selector: 'app-random-combat',
  imports: [
    FormsModule,
    CardModule,
    ButtonModule,
    InputNumberModule,
    CheckboxModule,
    TableModule,
    ProgressSpinnerModule
  ],
  templateUrl: './random-combat.html',
  styleUrl: './random-combat.css',
})
export class RandomCombat {
  numberOfFights: number = 1;
  repetition: boolean = false;

  loading: boolean = false;
  result: any = null;

  constructor(
    private combatService: Combat,
    private cd: ChangeDetectorRef
  ) {}

  generate() {
    const request = {
      numberOfFights: this.numberOfFights,
      repetition: this.repetition
    };

    this.loading = true;

    this.combatService.random(request).subscribe({
      next: (data) => {
        this.result = data;
        this.loading = false;
        this.cd.detectChanges();
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
  }
}
