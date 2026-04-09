import {RankingModel} from '../ranking.model';

export interface CombatRandomResponseModel {
  totalFights: number;
  combats: any[];
  statisticsSpecies: { [key: string]: number };
  ranking: RankingModel[];
}
