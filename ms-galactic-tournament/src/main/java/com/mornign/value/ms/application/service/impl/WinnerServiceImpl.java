package com.mornign.value.ms.application.service.impl;

import com.mornign.value.ms.application.service.WinnerService;
import com.mornign.value.ms.domain.model.CombatModel;
import com.mornign.value.ms.domain.model.SpeciesModel;
import com.mornign.value.ms.domain.model.combat.CombatResponseModel;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class WinnerServiceImpl implements WinnerService {
    @Override
    public SpeciesModel determineWinner(SpeciesModel modelOne, SpeciesModel modelTwo) {
        if (!modelOne.getPowerLevel().equals(modelTwo.getPowerLevel())) {
            return modelOne.getPowerLevel() > modelTwo.getPowerLevel() ? modelOne : modelTwo;
        }
        return modelOne.getName().compareToIgnoreCase(modelTwo.getName()) < 0 ? modelOne : modelTwo;
    }

    @Override
    public CombatModel buildCombatModel(SpeciesModel modelOne, SpeciesModel modelTwo, SpeciesModel winner) {
        return CombatModel.builder()
                .winner(winner)
                .speciesOne(modelOne)
                .speciesTwo(modelTwo)
                .date(LocalDateTime.now())
                .build();
    }

    @Override
    public CombatResponseModel buildCombatResponseModel(SpeciesModel modelOne, SpeciesModel modelTwo, SpeciesModel winner) {
        return CombatResponseModel.builder()
                .speciesOne(modelOne)
                .speciesTwo(modelTwo)
                .winner(winner)
                .reason(getReason(modelOne, modelTwo, winner))
                .build();
    }

    @Override
    public String getReason(SpeciesModel modelOne, SpeciesModel modelTwo, SpeciesModel winner) {
        if (!modelOne.getPowerLevel().equals(modelTwo.getPowerLevel())) {
            return String.format("%s gano por mayor nivel de poder (%d vs %d)",
                    winner.getName(),
                    Math.max(modelOne.getPowerLevel(), modelTwo.getPowerLevel()),
                    Math.min(modelOne.getPowerLevel(), modelTwo.getPowerLevel()));
        }
        return String.format("%s gano por nombre alfabeticamente primero (empate en poder %d)",
                winner.getName(), modelOne.getPowerLevel());
    }
}

