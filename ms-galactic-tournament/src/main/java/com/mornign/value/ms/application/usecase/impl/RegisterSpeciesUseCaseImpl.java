package com.mornign.value.ms.application.usecase.impl;

import com.mornign.value.ms.application.usecase.RegisterSpeciesUseCase;
import com.mornign.value.ms.domain.model.SpeciesModel;
import com.mornign.value.ms.infrastructure.service.SpeciesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RegisterSpeciesUseCaseImpl implements RegisterSpeciesUseCase {

    private final SpeciesService speciesService;

    @Override
    public SpeciesModel execute(SpeciesModel model) {
        return speciesService.registerSpecies(model);
    }
}
