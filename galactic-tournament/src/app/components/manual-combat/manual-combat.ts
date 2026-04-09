import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {SpeciesModel} from '../../models/species/species.model';
import {Combat} from '../../services/combat';
import {Species} from '../../services/species';
import {CardModule} from 'primeng/card';
import {FormsModule, ReactiveFormsModule} from '@angular/forms';
import {ButtonModule} from 'primeng/button';
import {InputTextModule} from 'primeng/inputtext';
import {ToastModule} from 'primeng/toast';
import {TableModule} from 'primeng/table';
import {ProgressBarModule} from 'primeng/progressbar';
import {TagModule} from 'primeng/tag';
import {ProgressSpinnerModule} from 'primeng/progressspinner';
import {SelectModule} from 'primeng/select';
import {CombatResponseModel} from '../../models/combat/combat-response.model';

@Component({
  selector: 'app-manual-combat',
  imports: [
    CardModule,
    ReactiveFormsModule,
    ButtonModule,
    InputTextModule,
    ToastModule,
    FormsModule,
    TableModule,
    ProgressBarModule,
    TagModule,
    ProgressSpinnerModule,
    SelectModule
  ],
  templateUrl: './manual-combat.html',
  styleUrl: './manual-combat.css',
})
export class ManualCombat implements OnInit {

  species: SpeciesModel[] = [];
  speciesIdOne: number | null = null;
  speciesIdTwo: number | null = null;
  speciesSelectOne: SpeciesModel | null = null;
  speciesSelectTwo: SpeciesModel | null = null;
  result: CombatResponseModel | null = null;
  loading: boolean = false;

  constructor(
    private speciesService : Species,
    private combatService : Combat,
    private cd: ChangeDetectorRef
  ) {}

  ngOnInit() {
    this.loadSpecies();
  }

  loadSpecies() {
    this.speciesService.getAll().subscribe({
      next: (data) => {
        this.species = data;
      },
      error: (err) => {
        console.error('Error cargando especies:', err);
      }
    });
  }

  onSpeciesOneChange() {
    this.speciesSelectOne = this.species.find(e => e.id === this.speciesIdOne) || null;
  }

  onSpeciesTwoChange() {
    this.speciesSelectTwo = this.species.find(e => e.id === this.speciesIdTwo) || null;
  }

  start() {
    if (!this.speciesIdOne || !this.speciesIdTwo) {
      alert('Selecciona ambas especies');
      return;
    }

    this.loading = true;

    const request = {
      speciesOne: this.speciesIdOne,
      speciesTwo: this.speciesIdTwo
    };

    this.combatService.start(request).subscribe({
      next: (data) => {
        this.result = data;
        this.loading = false;
        this.loadSpecies();
        this.cd.detectChanges();
      },
      error: (err) => {
        console.error('Error en combate:', err);
        this.loading = false;
        alert('Error al iniciar combate');
      }
    });
  }

  clear() {
    this.speciesIdOne = null;
    this.speciesIdTwo = null;
    this.speciesSelectOne = null;
    this.speciesSelectTwo = null;
    this.result = null;
  }
}
