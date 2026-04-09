package com.mornign.value.ms.infrastructure.controller.combat;

import com.mornign.value.ms.application.usecase.GetAllRankingUseCase;
import com.mornign.value.ms.application.usecase.StartCombatRandomUseCase;
import com.mornign.value.ms.application.usecase.StartCombatUseCase;
import com.mornign.value.ms.domain.model.combat.CombatRandomRequestModel;
import com.mornign.value.ms.domain.model.combat.CombatRequestModel;
import com.mornign.value.ms.infrastructure.controller.combat.request.CombatRandomRequestDTO;
import com.mornign.value.ms.infrastructure.controller.combat.request.CombatRequestDTO;
import com.mornign.value.ms.infrastructure.controller.combat.response.CombatRandomResponseDTO;
import com.mornign.value.ms.infrastructure.controller.combat.response.CombatResponseDTO;
import com.mornign.value.ms.infrastructure.controller.combat.response.RankingResponseDTO;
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
@RequestMapping("/combats")
@RequiredArgsConstructor
public class CombatController {

    private final ModelMapper modelMapper;
    private final StartCombatUseCase startCombatUseCase;
    private final GetAllRankingUseCase getAllRankingUseCase;
    private final StartCombatRandomUseCase startCombatRandomUseCase;

    @PostMapping(value = "start")
    public CombatResponseDTO start (@Valid @RequestBody CombatRequestDTO request) {
        var response = startCombatUseCase.execute(modelMapper.map(request, CombatRequestModel.class));
        return modelMapper.map(response, CombatResponseDTO.class);
    }

    @GetMapping("/ranking")
    public List<RankingResponseDTO> getRanking() {
        return getAllRankingUseCase.execute()
                .stream()
                .map(ranking -> modelMapper.map(ranking, RankingResponseDTO.class))
                .toList();
    }

    @PostMapping(value = "random")
    public CombatRandomResponseDTO random (@Valid @RequestBody CombatRandomRequestDTO request) {
        var response = startCombatRandomUseCase.execute(modelMapper.map(request, CombatRandomRequestModel.class));
        return modelMapper.map(response, CombatRandomResponseDTO.class);
    }
}
