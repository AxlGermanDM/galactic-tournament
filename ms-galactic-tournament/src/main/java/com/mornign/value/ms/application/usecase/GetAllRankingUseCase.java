package com.mornign.value.ms.application.usecase;

import com.mornign.value.ms.domain.model.RankingModel;

import java.util.List;

public interface GetAllRankingUseCase {
    List<RankingModel> execute();
}
