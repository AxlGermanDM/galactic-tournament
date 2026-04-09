package com.mornign.value.ms.infrastructure.controller.combat.response;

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
public class CombatRandomResponseDTO {
    private Integer totalFights;
    private List<CombatResultRandomDTO> combats;
    private Map<String, Integer> statisticsSpecies;
    private List<RankingResponseDTO> ranking;
}
