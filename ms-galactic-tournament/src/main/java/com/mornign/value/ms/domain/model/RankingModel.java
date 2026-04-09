package com.mornign.value.ms.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RankingModel {
    private Long id;
    private String name;
    private Integer victories;
    private Integer powerLevel;
}
