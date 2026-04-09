package com.mornign.value.ms.infrastructure.controller.combat.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CombatRandomRequestDTO {
    @NotNull(message = "{error.combat.numberOfFights.notNull}")
    @Min(value = 1, message = "{error.combat.numberOfFights.min}")
    private Integer numberOfFights;

    private Boolean repetition = true;
}
