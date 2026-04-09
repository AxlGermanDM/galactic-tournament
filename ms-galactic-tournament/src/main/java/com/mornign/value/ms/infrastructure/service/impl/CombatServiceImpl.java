package com.mornign.value.ms.infrastructure.service.impl;

import com.mornign.value.ms.domain.model.CombatModel;
import com.mornign.value.ms.infrastructure.persistence.entity.Combat;
import com.mornign.value.ms.infrastructure.persistence.repository.CombatRepository;
import com.mornign.value.ms.infrastructure.service.CombatService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CombatServiceImpl implements CombatService {

    private final CombatRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public void registerCombat(CombatModel model) {
        repository.save(modelMapper.map(model, Combat.class));
    }
}
