package com.example.fishpro.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "practicals")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Practical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String objective;

    @Column(columnDefinition = "TEXT")
    private String principle;

    @Builder.Default
    private Boolean active = true;

    private LocalDateTime createdAt;

    @OneToMany(
            mappedBy = "practical",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonIgnore
    @Builder.Default
    private List<PracticalStep> steps = new ArrayList<>();

    @OneToMany(
            mappedBy = "practical",
            cascade = CascadeType.ALL
    )
    @JsonIgnore
    @Builder.Default
    private List<Simulation> simulations = new ArrayList<>();

    public Boolean isActive() {
            return null;
    }
}