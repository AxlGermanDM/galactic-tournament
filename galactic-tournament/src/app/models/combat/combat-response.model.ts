import {SpeciesModel} from '../species/species.model';

export interface CombatResponseModel {
  winner: SpeciesModel;
  speciesOne: SpeciesModel;
  speciesTwo: SpeciesModel;
  reason: string;
}
