package com.example.fishpro.repository;

import com.example.fishpro.entity.SimulationResult;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SimulationResultRepository
        extends JpaRepository<SimulationResult, Long> {

    Optional<SimulationResult> findBySimulationId(Long simulationId);
}