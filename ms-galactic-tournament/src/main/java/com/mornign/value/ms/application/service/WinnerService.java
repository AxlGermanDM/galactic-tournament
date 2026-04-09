package com.mornign.value.ms.application.service;

import com.mornign.value.ms.domain.model.CombatModel;
import com.mornign.value.ms.domain.model.SpeciesModel;
import com.mornign.value.ms.domain.model.combat.CombatResponseModel;

public interface WinnerService {
    SpeciesModel determineWinner(SpeciesModel modelOne, SpeciesModel modelTwo);
    CombatModel buildCombatModel(SpeciesModel modelOne, SpeciesModel modelTwo, SpeciesModel winner);
    CombatResponseModel buildCombatResponseModel(SpeciesModel modelOne, SpeciesModel modelTwo, SpeciesModel winner);
    String getReason(SpeciesModel modelOne, SpeciesModel modelTwo, SpeciesModel winner);
}
