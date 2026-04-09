package com.mornign.value.ms.application.usecase;

import com.mornign.value.ms.domain.model.SpeciesModel;

public interface RegisterSpeciesUseCase {
    SpeciesModel execute(SpeciesModel model);
}
