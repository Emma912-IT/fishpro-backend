package com.example.fishpro.service;

import com.example.fishpro.entity.ExperimentMeasurement;
import com.example.fishpro.entity.Simulation;
import com.example.fishpro.repository.ExperimentMeasurementRepository;
import com.example.fishpro.repository.SimulationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExperimentMeasurementService {

    private final ExperimentMeasurementRepository measurementRepository;
    private final SimulationRepository simulationRepository;

    public ExperimentMeasurementService(
            ExperimentMeasurementRepository measurementRepository,
            SimulationRepository simulationRepository
    ) {
        this.measurementRepository = measurementRepository;
        this.simulationRepository = simulationRepository;
    }

    public ExperimentMeasurement addMeasurement(
            Long simulationId,
            ExperimentMeasurement measurement
    ) {

        Simulation simulation = simulationRepository
                .findById(simulationId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Simulation not found with id: " + simulationId
                        ));

        measurement.setSimulation(simulation);

        return measurementRepository.save(measurement);
    }

    public List<ExperimentMeasurement> getMeasurements(
            Long simulationId
    ) {

        return measurementRepository
                .findBySimulationId(simulationId);
    }
}