package com.mornign.value.ms.application.usecase;

import com.mornign.value.ms.domain.model.SpeciesModel;

import java.util.List;

public interface GetAllSpeciesUseCase {
    List<SpeciesModel> execute();
}
