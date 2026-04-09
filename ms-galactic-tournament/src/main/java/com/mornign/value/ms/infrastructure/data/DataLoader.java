package com.mornign.value.ms.infrastructure.data;

import com.mornign.value.ms.infrastructure.persistence.entity.Species;
import com.mornign.value.ms.infrastructure.persistence.repository.SpeciesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final SpeciesRepository speciesRepository;

    @Override
    public void run(String... args) throws Exception {
        if (speciesRepository.count() == 0) {
            speciesRepository.save(new Species("Charizard", 90, "Llamarada"));
            speciesRepository.save(new Species("Blastoise", 85, "Hidrobomba"));
            speciesRepository.save(new Species("Venusaur", 88, "Hoja Afilada"));
            speciesRepository.save(new Species("Pikachu", 75, "Impactrueno"));

            System.out.println("Datos de ejemplo cargados en H2");
        }
    }
}
