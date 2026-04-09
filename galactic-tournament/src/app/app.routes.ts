import { Routes } from '@angular/router';
import {CreateSpecies} from './components/create-species/create-species';
import {ListSpecies} from './components/list-species/list-species';
import {ListRanking} from './components/list-ranking/list-ranking';
import {ManualCombat} from './components/manual-combat/manual-combat';
import {RandomCombat} from './components/random-combat/random-combat';

export const routes: Routes = [
  { path: 'species', component: ListSpecies },
  { path: 'ranking', component: ListRanking },
  { path: 'create', component: CreateSpecies },

  { path: 'combat', component: ManualCombat},
  { path: 'random', component: RandomCombat},
  { path: '', redirectTo: '/species', pathMatch: 'full' }
];
