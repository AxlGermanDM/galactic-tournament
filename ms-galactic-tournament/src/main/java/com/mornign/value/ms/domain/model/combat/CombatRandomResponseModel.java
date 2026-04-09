package com.mornign.value.ms.domain.model.combat;

import com.mornign.value.ms.domain.model.RankingModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CombatRandomResponseModel {
    private Integer totalFights;
    private List<CombatResultRandomModel> combats;
    private Map<String, Integer> statisticsSpecies;
    private List<RankingModel> ranking;
}
