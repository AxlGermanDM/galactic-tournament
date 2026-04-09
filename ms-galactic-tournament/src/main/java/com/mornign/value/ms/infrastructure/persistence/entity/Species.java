package com.mornign.value.ms.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "especies")
@Getter
@Setter
@NoArgsConstructor
public class Species {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(nullable = false)
    private Integer powerLevel;

    @Column(nullable = false, length = 255)
    private String specialAbility;

    @Column(nullable = false)
    private Integer victories;

    public Species(String name, Integer powerLevel, String specialAbility) {
        this.name = name;
        this.powerLevel = powerLevel;
        this.specialAbility = specialAbility;
        this.victories = 0;
    }
}
