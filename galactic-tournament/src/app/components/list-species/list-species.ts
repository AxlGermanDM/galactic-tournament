import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {Button} from 'primeng/button';
import {Card} from 'primeng/card';
import {PrimeTemplate} from 'primeng/api';
import {ProgressBar} from 'primeng/progressbar';
import {TableModule} from 'primeng/table';
import {Tag} from 'primeng/tag';
import {SpeciesModel} from '../../models/species/species.model';
import {Species} from '../../services/species';

@Component({
  selector: 'app-list-species',
  imports: [
    Button,
    Card,
    PrimeTemplate,
    ProgressBar,
    TableModule,
    Tag
  ],
  templateUrl: './list-species.html',
  styleUrl: './list-species.css',
})
export class ListSpecies implements OnInit {
  species: SpeciesModel[] = [];
  loading: boolean = true;

  constructor(
    private speciesService : Species,
    private cd: ChangeDetectorRef
  ) { }

  ngOnInit() {
    this.loadSpecies();
  }

  loadSpecies() {
    this.loading = true;
    this.speciesService.getAll().subscribe({
      next: (data) => {
        this.species = data;
        this.loading = false;
        this.cd.detectChanges();

      },
      error: (err) => {
        console.error('Error:', err);
        this.loading = false;
      }
    });
  }
}

