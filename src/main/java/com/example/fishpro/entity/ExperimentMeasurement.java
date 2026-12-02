package com.example.fishpro.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "experiment_measurements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExperimentMeasurement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "simulation_id", nullable = false)
    private Simulation simulation;

    @Column(nullable = false)
    private String parameterName;

    @Column(nullable = false)
    private Double parameterValue;

    private String unit;

    private String description;
}