package com.mornign.value.ms.application.usecase.impl;

import com.mornign.value.ms.application.usecase.GetAllRankingUseCase;
import com.mornign.value.ms.domain.model.RankingModel;
import com.mornign.value.ms.infrastructure.service.SpeciesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GetAllRankingUseCaseImpl implements GetAllRankingUseCase {

    private final SpeciesService speciesService;

    @Override
    public List<RankingModel> execute() {
        return speciesService.getAllRankings();
    }
}
