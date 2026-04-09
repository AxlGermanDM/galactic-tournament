package com.mornign.value.ms.domain.model.combat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CombatRequestModel {
    private Long speciesOne;
    private Long speciesTwo;
}
