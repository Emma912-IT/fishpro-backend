package com.example.fishpro.controller;

import com.example.fishpro.entity.ExperimentMeasurement;
import com.example.fishpro.service.ExperimentMeasurementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/simulations")
@CrossOrigin(origins = "http://localhost:5173")
public class ExperimentMeasurementController {

    private final ExperimentMeasurementService measurementService;

    public ExperimentMeasurementController(
            ExperimentMeasurementService measurementService
    ) {
        this.measurementService = measurementService;
    }

    @PostMapping("/{simulationId}/measurements")
    public ResponseEntity<ExperimentMeasurement> addMeasurement(
            @PathVariable Long simulationId,
            @RequestBody ExperimentMeasurement measurement
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        measurementService.addMeasurement(
                                simulationId,
                                measurement
                        )
                );
    }

    @GetMapping("/{simulationId}/measurements")
    public ResponseEntity<List<ExperimentMeasurement>> getMeasurements(
            @PathVariable Long simulationId
    ) {

        return ResponseEntity.ok(
                measurementService.getMeasurements(simulationId)
        );
    }
}