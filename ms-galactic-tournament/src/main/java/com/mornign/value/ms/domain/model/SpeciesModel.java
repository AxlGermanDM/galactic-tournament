package com.mornign.value.ms.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SpeciesModel {
    private Long id;
    private String name;
    private Integer powerLevel;
    private String specialAbility;
    private Integer victories;
}
