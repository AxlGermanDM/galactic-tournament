package com.mornign.value.ms.infrastructure.persistence.repository;

import com.mornign.value.ms.infrastructure.persistence.entity.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SpeciesRepository extends JpaRepository<Species, Long> {
    Optional<Species> findByName(String name);

    boolean existsByName(String name);

    @Query("SELECT e FROM Species e ORDER BY e.victories DESC")
    List<Species> findAllOrderByVictoriesDesc();

    @Query("SELECT e FROM Species e WHERE e.powerLevel >= ?1")
    List<Species> findByPowerLevelGreaterThanEqual(Integer powerLevel);
}
