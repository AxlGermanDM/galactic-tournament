package com.mornign.value.ms.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CombatModel {
    private Long id;
    private SpeciesModel speciesOne;
    private SpeciesModel speciesTwo;
    private SpeciesModel winner;
    private LocalDateTime date;
}
