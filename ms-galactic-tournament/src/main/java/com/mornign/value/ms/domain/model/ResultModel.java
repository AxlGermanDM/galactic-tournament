package com.mornign.value.ms.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResultModel {
    private String winner;
    private SpeciesModel speciesOne;
    private SpeciesModel speciesTwo;
    private String motive;
}
