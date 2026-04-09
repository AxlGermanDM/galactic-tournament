package com.mornign.value.ms.domain.model.combat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CombatRandomRequestModel {
    private Integer numberOfFights;
    private Boolean repetition;
}
