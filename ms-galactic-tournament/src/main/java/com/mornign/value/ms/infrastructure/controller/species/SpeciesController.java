package com.mornign.value.ms.infrastructure.controller.species;

import com.mornign.value.ms.application.usecase.GetAllSpeciesUseCase;
import com.mornign.value.ms.application.usecase.RegisterSpeciesUseCase;
import com.mornign.value.ms.domain.model.SpeciesModel;
import com.mornign.value.ms.infrastructure.controller.species.request.SpeciesRequestDTO;
import com.mornign.value.ms.infrastructure.controller.species.response.SpeciesResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/species")
@RequiredArgsConstructor
public class SpeciesController {

    private final ModelMapper modelMapper;
    private final RegisterSpeciesUseCase registerSpeciesUseCase;
    private final GetAllSpeciesUseCase getAllSpeciesUseCase;

    @PostMapping(value = "create")
    public SpeciesResponseDTO create (@Valid @RequestBody SpeciesRequestDTO request) {
        var response = registerSpeciesUseCase.execute(modelMapper.map(request, SpeciesModel.class));
        return modelMapper.map(response, SpeciesResponseDTO.class);
    }

    @GetMapping(value = "all")
    public List<SpeciesResponseDTO> getAllSpecies() {
        return getAllSpeciesUseCase.execute()
                .stream()
                .map(species -> modelMapper.map(species, SpeciesResponseDTO.class))
                .toList();
    }
}
