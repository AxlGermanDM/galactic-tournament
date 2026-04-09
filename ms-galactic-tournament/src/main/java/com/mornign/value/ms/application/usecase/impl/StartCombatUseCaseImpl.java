package com.mornign.value.ms.application.usecase.impl;

import com.mornign.value.ms.application.service.WinnerService;
import com.mornign.value.ms.application.usecase.StartCombatUseCase;
import com.mornign.value.ms.domain.model.combat.CombatRequestModel;
import com.mornign.value.ms.domain.model.combat.CombatResponseModel;
import com.mornign.value.ms.infrastructure.service.CombatService;
import com.mornign.value.ms.infrastructure.service.SpeciesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StartCombatUseCaseImpl implements StartCombatUseCase {

    private final SpeciesService speciesService;
    private final CombatService combatService;
    private final WinnerService winnerService;

    @Override
    public CombatResponseModel execute(CombatRequestModel model) {
        var speciesOne = speciesService.getSpeciesById(model.getSpeciesOne());
        var speciesTwo = speciesService.getSpeciesById(model.getSpeciesTwo());

        var winner = winnerService.determineWinner(speciesOne, speciesTwo);
        speciesService.updateVictories(winner);

        combatService.registerCombat(winnerService.buildCombatModel(speciesOne, speciesTwo, winner));

        return winnerService.buildCombatResponseModel(speciesOne, speciesTwo, winner);
    }
}
