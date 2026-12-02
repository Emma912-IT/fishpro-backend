package com.example.fishpro.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "simulations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Simulation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================
    // USER RELATIONSHIP
    // =========================
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // =========================
    // PRACTICAL RELATIONSHIP
    // =========================
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "practical_id", nullable = false)
    @JsonBackReference
    private Practical practical;

    // =========================
    // SIMULATION STATUS
    // =========================
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SimulationStatus status;

    private LocalDateTime startedAt;

    private LocalDateTime completedAt;

    // =========================
    // STATUS ENUM
    // =========================
    public enum SimulationStatus {
        NOT_STARTED,
        IN_PROGRESS,
        COMPLETED,
        ABANDONED
    }
}