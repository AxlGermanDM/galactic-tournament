import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {CardModule} from 'primeng/card';
import {FormsModule, ReactiveFormsModule} from '@angular/forms';
import {ButtonModule} from 'primeng/button';
import {InputTextModule} from 'primeng/inputtext';
import {ToastModule} from 'primeng/toast';
import {TableModule} from 'primeng/table';
import {ProgressBarModule} from 'primeng/progressbar';
import {TagModule} from 'primeng/tag';
import {RankingModel} from '../../models/ranking.model';
import {Combat} from '../../services/combat';
import {ProgressSpinnerModule} from 'primeng/progressspinner';

@Component({
  selector: 'app-list-ranking',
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
    ProgressSpinnerModule
  ],
  templateUrl: './list-ranking.html',
  styleUrl: './list-ranking.css',
})
export class ListRanking implements OnInit {
  ranking: RankingModel[] = [];
  loading: boolean = true;

  constructor(
    private combatService : Combat,
    private cd: ChangeDetectorRef
  ) { }

  ngOnInit() {
    this.loadRanking();
  }

  loadRanking() {
    this.loading = true;
    this.combatService.getRanking().subscribe({
      next: (data) => {
        this.ranking = data;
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
