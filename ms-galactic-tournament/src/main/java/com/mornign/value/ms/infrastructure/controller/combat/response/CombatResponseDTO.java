package com.mornign.value.ms.infrastructure.controller.combat.response;

import com.mornign.value.ms.infrastructure.controller.species.response.SpeciesResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CombatResponseDTO {
    private SpeciesResponseDTO winner;
    private SpeciesResponseDTO speciesOne;
    private SpeciesResponseDTO speciesTwo;
    private String reason;
}
