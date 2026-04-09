package com.mornign.value.ms.application.usecase.impl;

import com.mornign.value.ms.application.service.WinnerService;
import com.mornign.value.ms.application.usecase.StartCombatRandomUseCase;
import com.mornign.value.ms.domain.model.RankingModel;
import com.mornign.value.ms.domain.model.SpeciesModel;
import com.mornign.value.ms.domain.model.combat.CombatRandomRequestModel;
import com.mornign.value.ms.domain.model.combat.CombatRandomResponseModel;
import com.mornign.value.ms.domain.model.combat.CombatResultRandomModel;
import com.mornign.value.ms.infrastructure.service.CombatService;
import com.mornign.value.ms.infrastructure.service.SpeciesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class StartCombatRandomUseCaseImpl implements StartCombatRandomUseCase {

    private final SpeciesService speciesService;
    private final WinnerService winnerService;
    private final CombatService combatService;
    private final Random random;

    @Override
    public CombatRandomResponseModel execute(CombatRandomRequestModel model) {
        var listSpecies = speciesService.getAllSpecies();

        if (listSpecies.size() < 2) {
            throw new RuntimeException("Se necesitan al menos 2 especies para generar combates. Actualmente hay: " + listSpecies.size());
        }

        List<CombatResultRandomModel> results = new ArrayList<>();

        Map<String, Integer> statistics = new HashMap<>();

        long fightId = 1;

        for (int i = 0; i < model.getNumberOfFights(); i++) {

            var speciesOne = selectSpeciesRandom(listSpecies);
            var speciesTwo = selectSpeciesRandom(listSpecies);


            if (!model.getRepetition() && listSpecies.size() == 2) {
                speciesTwo = speciesOne.getId().equals(speciesTwo.getId()) ?
                        obtainTheOtherSpecies(listSpecies, speciesOne) : speciesTwo;
            }


            if (!model.getRepetition() && speciesOne.getId().equals(speciesTwo.getId())) {
                speciesTwo = obtainDifferentSpecies(listSpecies, speciesOne);
            }

            var winner = winnerService.determineWinner(speciesOne, speciesTwo);
            speciesService.updateVictories(winner);

            combatService.registerCombat(winnerService.buildCombatModel(speciesOne, speciesTwo, winner));

            CombatResultRandomModel result = CombatResultRandomModel.builder()
                    .Id(fightId++)
                    .speciesOne(speciesOne)
                    .speciesTwo(speciesTwo)
                    .winner(winner)
                    .reason(winnerService.getReason(speciesOne, speciesTwo, winner))
                    .build();

            results.add(result);

            String nameWinner = winner.getName();
            statistics.put(nameWinner, statistics.getOrDefault(nameWinner, 0) + 1);
        }

        List<RankingModel> updateRanking = speciesService.getAllRankings();

        return CombatRandomResponseModel.builder()
                .totalFights(model.getNumberOfFights())
                .combats(results)
                .statisticsSpecies(statistics)
                .ranking(updateRanking)
                .build();
    }

    private SpeciesModel selectSpeciesRandom(List<SpeciesModel> listSpecies) {
        int index = random.nextInt(listSpecies.size());
        return listSpecies.get(index);
    }

    private SpeciesModel obtainTheOtherSpecies(List<SpeciesModel> listSpecies, SpeciesModel exclude) {
        return listSpecies.stream()
                .filter(e -> !e.getId().equals(exclude.getId()))
                .findFirst()
                .orElse(exclude);
    }

    private SpeciesModel obtainDifferentSpecies(List<SpeciesModel> listSpecies, SpeciesModel exclude) {
        List<SpeciesModel> different = listSpecies.stream()
                .filter(e -> !e.getId().equals(exclude.getId()))
                .toList();

        if (different.isEmpty()) {
            return exclude;
        }

        int index = random.nextInt(different.size());
        return different.get(index);
    }
}
