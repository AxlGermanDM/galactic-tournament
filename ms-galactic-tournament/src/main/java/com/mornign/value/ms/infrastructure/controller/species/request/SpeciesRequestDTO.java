package com.mornign.value.ms.infrastructure.controller.species.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SpeciesRequestDTO {
    @NotBlank(message = "{error.species.name.notBlank}")
    private String name;

    @NotNull(message = "{error.species.powerLevel.notNull}")
    @Min(value = 1, message = "{error.species.powerLevel.min}")
    private Integer powerLevel;

    @NotBlank(message = "{error.species.specialAbility.notBlank}")
    private String specialAbility;
}
