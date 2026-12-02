package com.example.fishpro.repository;

import com.example.fishpro.entity.ExperimentMeasurement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperimentMeasurementRepository
        extends JpaRepository<ExperimentMeasurement, Long> {

    List<ExperimentMeasurement> findBySimulationId(Long simulationId);
}