package com.mornign.value.ms.domain.model.combat;

import com.mornign.value.ms.domain.model.SpeciesModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CombatResultRandomModel {
    private Long Id;
    private SpeciesModel winner;
    private SpeciesModel speciesOne;
    private SpeciesModel speciesTwo;
    private String reason;
}
