package com.example.fishpro.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "practical_steps")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PracticalStep {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer stepNumber;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String instruction;

    @Column(columnDefinition = "TEXT")
    private String expectedAction;

    private Integer durationMinutes;

    private boolean requiresInput;

    // =========================
    // PRACTICAL RELATIONSHIP
    // =========================
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "practical_id", nullable = false)
    @JsonBackReference
    private Practical practical;
}

