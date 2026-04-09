package com.mornign.value.ms.infrastructure.controller.combat.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CombatRequestDTO {
    @NotNull(message = "{error.combat.speciesOne.notNull}")
    private Long speciesOne;

    @NotNull(message = "{error.combat.speciesTwo.notNull}")
    private Long speciesTwo;
}
