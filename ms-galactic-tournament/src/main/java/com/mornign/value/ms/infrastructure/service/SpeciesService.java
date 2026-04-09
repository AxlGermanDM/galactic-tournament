package com.mornign.value.ms.infrastructure.service;

import com.mornign.value.ms.domain.model.RankingModel;
import com.mornign.value.ms.domain.model.SpeciesModel;

import java.util.List;

public interface SpeciesService {
    SpeciesModel registerSpecies(SpeciesModel model);
    List<SpeciesModel> getAllSpecies();
    List<RankingModel> getAllRankings();
    SpeciesModel getSpeciesById(Long id);
    void updateVictories(SpeciesModel model);
}
