package com.mornign.value.ms.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "combates")
@Getter
@Setter
public class Combat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "especie_uno_id", nullable = false)
    private Species SpeciesOne;

    @ManyToOne
    @JoinColumn(name = "especie_dos_id", nullable = false)
    private Species SpeciesTwo;

    @ManyToOne
    @JoinColumn(name = "ganador_id", nullable = false)
    private Species winner;

    @Column(nullable = false)
    private LocalDateTime date;
}
