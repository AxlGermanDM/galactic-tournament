package com.mornign.value.ms.infrastructure.service.impl;

import com.mornign.value.ms.domain.model.RankingModel;
import com.mornign.value.ms.domain.model.SpeciesModel;
import com.mornign.value.ms.infrastructure.persistence.entity.Species;
import com.mornign.value.ms.infrastructure.persistence.repository.SpeciesRepository;
import com.mornign.value.ms.infrastructure.service.SpeciesService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SpeciesServiceImpl implements SpeciesService {

    private final SpeciesRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public SpeciesModel registerSpecies(SpeciesModel model) {
        if (repository.existsByName(model.getName())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Ya existe una especie con el nombre: " + model.getName()
            );
        }
        model.setVictories(0);
        var speciesRegistered = repository.save(modelMapper.map(model, Species.class));
        return modelMapper.map(speciesRegistered, SpeciesModel.class);
    }

    @Override
    public List<SpeciesModel> getAllSpecies() {
        return repository.findAll()
                .stream()
                .map(species -> modelMapper.map(species, SpeciesModel.class))
                .toList();
    }

    @Override
    public List<RankingModel> getAllRankings() {
        return repository.findAllOrderByVictoriesDesc()
                .stream()
                .map(species -> modelMapper.map(species, RankingModel.class))
                .toList();
    }

    @Override
    public SpeciesModel getSpeciesById(Long id) {
        return repository.findById(id)
                .map(species -> modelMapper.map(species, SpeciesModel.class))
                .orElseThrow(()->new RuntimeException("Especie no encontrada con id: " + id));
    }

    @Override
    public void updateVictories(SpeciesModel model) {
        model.setVictories(model.getVictories() + 1);
        repository.save(modelMapper.map(model, Species.class));
    }
}
