package com.mornign.value.ms.infrastructure.controller.combat.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RankingResponseDTO {
    private Long id;
    private String name;
    private Integer victories;
    private Integer powerLevel;
}
