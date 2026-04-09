package com.mornign.value.ms.application.usecase.impl;

import com.mornign.value.ms.application.usecase.GetAllSpeciesUseCase;
import com.mornign.value.ms.domain.model.SpeciesModel;
import com.mornign.value.ms.infrastructure.service.SpeciesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GetAllSpeciesUseCaseImpl implements GetAllSpeciesUseCase {

    private final SpeciesService speciesService;

    @Override
    public List<SpeciesModel> execute() {
        return speciesService.getAllSpecies();
    }
}
